package kr.me.seesaw.core.domain.token.persistence;

import kr.me.seesaw.core.domain.token.BackofficeTokenState;
import org.springframework.data.repository.Repository;
import java.util.Optional;

public interface JpaBackofficeTokenStateRepository extends Repository<BackofficeTokenState, String> {
    Optional<BackofficeTokenState> findByUserId(String userId);
    BackofficeTokenState save(BackofficeTokenState state);
}
