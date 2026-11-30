package kr.me.seesaw.core.domain.systemadministrator;

public interface SystemAdministratorRepository {

    boolean existsByUserId(String userId);
}
