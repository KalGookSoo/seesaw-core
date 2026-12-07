package kr.me.seesaw.core.domain.mapping.persistence;

import kr.me.seesaw.core.domain.mapping.RoleMapping;
import org.springframework.data.repository.Repository;

import java.util.Collection;

public interface JpaRoleMappingRepository extends Repository<RoleMapping, String> {

    Collection<RoleMapping> findAllBySiteIdAndRoleNameIn(String siteId, Collection<String> roleNames);

    Collection<RoleMapping> findAllByUserIdAndSiteId(String userId, String siteId);

    RoleMapping save(RoleMapping mapping);

    void deleteByUserIdAndSiteIdAndRoleName(String userId, String siteId, String roleName);

    void deleteByUserIdAndSiteId(String userId, String siteId);

}
