package kr.me.seesaw.core.domain.systemadministrator.persistence;

import kr.me.seesaw.core.domain.systemadministrator.SystemAdministratorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class SystemAdministratorRepositoryImpl implements SystemAdministratorRepository {

    private final JpaSystemAdministratorRepository repository;

    @Override
    public boolean existsByUserId(String userId) {
        return repository.existsByUser_Id(userId);
    }
}
