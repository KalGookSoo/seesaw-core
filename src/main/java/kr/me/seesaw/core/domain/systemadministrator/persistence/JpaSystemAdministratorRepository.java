package kr.me.seesaw.core.domain.systemadministrator.persistence;

import kr.me.seesaw.core.domain.systemadministrator.SystemAdministrator;
import org.springframework.data.repository.Repository;

interface JpaSystemAdministratorRepository extends Repository<SystemAdministrator, String> {

    boolean existsByUser_Id(String userId);
}
