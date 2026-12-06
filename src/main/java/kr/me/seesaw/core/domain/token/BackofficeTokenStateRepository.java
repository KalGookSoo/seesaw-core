package kr.me.seesaw.core.domain.token;

import java.util.Optional;

public interface BackofficeTokenStateRepository {
    Optional<BackofficeTokenState> findByUserId(String userId);
    BackofficeTokenState save(BackofficeTokenState state);
}
