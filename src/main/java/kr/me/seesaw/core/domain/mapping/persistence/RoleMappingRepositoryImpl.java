package kr.me.seesaw.core.domain.mapping.persistence;

import kr.me.seesaw.core.domain.mapping.RoleMapping;
import kr.me.seesaw.core.domain.mapping.RoleMappingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
@RequiredArgsConstructor
public class RoleMappingRepositoryImpl implements RoleMappingRepository {

    private final JpaRoleMappingRepository jpaRoleMappingRepository;

    public Collection<RoleMapping> findAllByUserId(String userId) {
        return jpaRoleMappingRepository.findAllByUserId(userId);
    }

    public Collection<RoleMapping> findAllBySiteIdAndRoleNameIn(String siteId, Collection<String> roleNames) {
        return jpaRoleMappingRepository.findAllBySiteIdAndRoleNameIn(siteId, roleNames);
    }

    public Collection<RoleMapping> findAllByUserIdAndSiteId(String userId, String siteId) {
        return jpaRoleMappingRepository.findAllByUserIdAndSiteId(userId, siteId);
    }

    public Collection<RoleMapping> findAllBySiteIdAndUserIdIn(String siteId, Collection<String> userIds) {
        return jpaRoleMappingRepository.findAllBySiteIdAndUserIdIn(siteId, userIds);
    }

    public RoleMapping save(RoleMapping mapping) {
        return jpaRoleMappingRepository.save(mapping);
    }

    public void deleteByUserIdAndSiteIdAndRoleName(String userId, String siteId, String roleName) {
        jpaRoleMappingRepository.deleteByUserIdAndSiteIdAndRoleName(userId, siteId, roleName);
    }

    public void deleteByUserIdAndSiteId(String userId, String siteId) {
        jpaRoleMappingRepository.deleteByUserIdAndSiteId(userId, siteId);
    }

    public void deleteAllBySiteId(String siteId) {
        jpaRoleMappingRepository.deleteAllBySiteId(siteId);
    }

}
