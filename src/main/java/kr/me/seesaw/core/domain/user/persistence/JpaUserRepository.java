package kr.me.seesaw.core.domain.user.persistence;

import kr.me.seesaw.core.domain.user.User;
import org.springframework.data.repository.Repository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;

import java.util.Collection;
import java.util.Optional;
import java.time.LocalDateTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.Nullable;

public interface JpaUserRepository extends Repository<User, String> {

    User save(User user);

    User getReferenceById(String id);

    Optional<User> findByUsername(String username);

    Optional<User> findById(String id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select u from User u where u.id = :id")
    Optional<User> findByIdForUpdate(@Param("id") String id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select u from User u where u.username = :username")
    Optional<User> findByUsernameForUpdate(@Param("username") String username);

    Collection<User> findAllByIdIn(Collection<String> ids);

    @Query("""
            select u from User u where exists (
              select m.id from RoleMapping m where m.user = u and m.site.id = :siteId and m.role.name = 'ROLE_USER'
            ) and (:keyword = '' or lower(coalesce(u.name, '')) like lower(concat('%', :keyword, '%'))
              or lower(concat(coalesce(u.email.id, ''), '@', coalesce(u.email.domain, ''))) like lower(concat('%', :keyword, '%')))
            """)
    Page<User> findSiteMembers(@Param("siteId") String siteId, @Param("keyword") String keyword, Pageable pageable);

    @Query("""
            select u from User u
            where (:keyword = '' or
              (:field in ('all', 'username') and lower(u.username) like lower(concat('%', :keyword, '%'))) or
              (:field in ('all', 'name') and lower(u.name) like lower(concat('%', :keyword, '%'))) or
              (:field in ('all', 'email') and lower(concat(coalesce(u.email.id, ''), '@', coalesce(u.email.domain, ''))) like lower(concat('%', :keyword, '%'))))
              and (cast(:from as timestamp) is null or u.createdDate >= :from)
              and (cast(:until as timestamp) is null or u.createdDate < :until)
            """)
    Page<User> findAccounts(@Param("field") String field, @Param("keyword") String keyword,
                            @Nullable @Param("from") LocalDateTime from, @Nullable @Param("until") LocalDateTime until, Pageable pageable);

}
