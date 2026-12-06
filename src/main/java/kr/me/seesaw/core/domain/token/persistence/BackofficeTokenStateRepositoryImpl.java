package kr.me.seesaw.core.domain.token.persistence;

import kr.me.seesaw.core.domain.token.BackofficeTokenState;
import kr.me.seesaw.core.domain.token.BackofficeTokenStateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class BackofficeTokenStateRepositoryImpl implements BackofficeTokenStateRepository {
    private final JpaBackofficeTokenStateRepository repository;
    @Override public Optional<BackofficeTokenState> findByUserId(String userId) { return repository.findByUserId(userId); }
    @Override public BackofficeTokenState save(BackofficeTokenState state) { return repository.save(state); }
}
