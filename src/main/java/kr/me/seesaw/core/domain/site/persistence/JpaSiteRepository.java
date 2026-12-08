package kr.me.seesaw.core.domain.site.persistence;

import kr.me.seesaw.core.domain.site.Site;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JpaSiteRepository extends Repository<Site, String> {

    List<Site> findAll();

    Site getReferenceById(String id);

    Site save(Site site);

    Optional<Site> findById(String id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Site s where s.id = :id")
    Optional<Site> findByIdForUpdate(@Param("id") String id);

    Optional<Site> findByDomainName(String domainName);

    List<Site> findAllByIdIn(List<String> ids);

    void deleteById(String id);

    Site saveAndFlush(Site site);

}
