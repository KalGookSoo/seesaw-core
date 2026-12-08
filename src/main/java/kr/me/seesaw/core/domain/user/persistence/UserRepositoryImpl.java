package kr.me.seesaw.core.domain.user.persistence;

import kr.me.seesaw.core.domain.user.User;
import kr.me.seesaw.core.domain.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;
import java.time.LocalDateTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.Nullable;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final JpaUserRepository jpaUserRepository;

    @Override
    public User save(User user) {
        return jpaUserRepository.save(user);
    }

    @Override
    public User getReferenceById(String id) {
        return jpaUserRepository.getReferenceById(id);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jpaUserRepository.findByUsername(username);
    }

    @Override
    public Optional<User> findById(String id) {
        return jpaUserRepository.findById(id);
    }

    @Override
    public Optional<User> findByIdForUpdate(String id) {
        return jpaUserRepository.findByIdForUpdate(id);
    }

    @Override
    public Optional<User> findByUsernameForUpdate(String username) {
        return jpaUserRepository.findByUsernameForUpdate(username);
    }

    @Override
    public Collection<User> findAllByIdIn(Collection<String> ids) {
        return jpaUserRepository.findAllByIdIn(ids);
    }

    @Override
    public Page<User> findSiteMembers(String siteId, String keyword, Pageable pageable) {
        return jpaUserRepository.findSiteMembers(siteId, keyword, pageable);
    }

    @Override
    public Page<User> findAccounts(String field, String keyword, @Nullable LocalDateTime from, @Nullable LocalDateTime until, Pageable pageable) {
        return jpaUserRepository.findAccounts(field, keyword, from, until, pageable);
    }

}
