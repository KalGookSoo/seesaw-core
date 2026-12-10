package kr.me.seesaw.core.domain.staticpage.persistence;

import kr.me.seesaw.core.domain.staticpage.StaticPage;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface JpaStaticPageRepository extends Repository<StaticPage, String> {

    StaticPage save(StaticPage staticPage);

    Optional<StaticPage> findById(String id);

    Optional<StaticPage> findBySiteIdAndSlug(String siteId, String slug);

    List<StaticPage> findAllBySiteId(String siteId, Sort sort);

    boolean existsBySiteIdAndSlug(String siteId, String slug);

    void delete(StaticPage staticPage);

    @Modifying
    @Query("delete from StaticPage page where page.siteId = :siteId")
    void deleteAllBySiteId(@Param("siteId") String siteId);

    void flush();

}
