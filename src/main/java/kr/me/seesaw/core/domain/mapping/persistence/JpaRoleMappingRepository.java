package kr.me.seesaw.core.domain.mapping.persistence;

import kr.me.seesaw.core.domain.mapping.RoleMapping;
import org.springframework.data.repository.Repository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.Collection;

public interface JpaRoleMappingRepository extends Repository<RoleMapping, String> {

    @EntityGraph(attributePaths = {"site", "role"})
    Collection<RoleMapping> findAllByUserId(String userId);

    Collection<RoleMapping> findAllBySiteIdAndRoleNameIn(String siteId, Collection<String> roleNames);

    Collection<RoleMapping> findAllByUserIdAndSiteId(String userId, String siteId);

    @EntityGraph(attributePaths = "role")
    Collection<RoleMapping> findAllBySiteIdAndUserIdIn(String siteId, Collection<String> userIds);

    RoleMapping save(RoleMapping mapping);

    void deleteByUserIdAndSiteIdAndRoleName(String userId, String siteId, String roleName);

    void deleteByUserIdAndSiteId(String userId, String siteId);

    void deleteAllBySiteId(String siteId);

}
