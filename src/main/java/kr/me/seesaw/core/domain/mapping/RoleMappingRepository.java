package kr.me.seesaw.core.domain.mapping;

import java.util.Collection;

public interface RoleMappingRepository {

    Collection<RoleMapping> findAllBySiteIdAndRoleNameIn(String siteId, Collection<String> roleNames);

    Collection<RoleMapping> findAllByUserIdAndSiteId(String userId, String siteId);

    RoleMapping save(RoleMapping mapping);

    void deleteByUserIdAndSiteIdAndRoleName(String userId, String siteId, String roleName);

    void deleteByUserIdAndSiteId(String userId, String siteId);

}
