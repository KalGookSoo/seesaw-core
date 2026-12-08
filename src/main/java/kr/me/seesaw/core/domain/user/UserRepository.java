package kr.me.seesaw.core.domain.user;

import java.util.Collection;
import java.util.Optional;
import java.time.LocalDateTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.Nullable;

/**
 * 계정 저장소
 */
public interface UserRepository {

    User save(User user);

    User getReferenceById(String id);

    Optional<User> findByUsername(String username);

    Optional<User> findById(String id);

    Optional<User> findByIdForUpdate(String id);

    Optional<User> findByUsernameForUpdate(String username);

    Collection<User> findAllByIdIn(Collection<String> ids);

    Page<User> findSiteMembers(String siteId, String keyword, Pageable pageable);

    Page<User> findAccounts(String field, String keyword, @Nullable LocalDateTime from, @Nullable LocalDateTime until, Pageable pageable);

}
