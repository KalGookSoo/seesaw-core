package kr.me.seesaw.core.domain.user.persistence;

import kr.me.seesaw.core.domain.user.User;
import org.springframework.data.repository.Repository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;

import java.util.Collection;
import java.util.Optional;

public interface JpaUserRepository extends Repository<User, String> {

    User save(User user);

    User getReferenceById(String id);

    Optional<User> findByUsername(String username);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select u from User u where u.username = :username")
    Optional<User> findByUsernameForUpdate(@Param("username") String username);

    Collection<User> findAllByIdIn(Collection<String> ids);

}
