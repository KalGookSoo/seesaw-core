package kr.me.seesaw.core.domain.staticpage;

import java.util.List;
import java.util.Optional;

public interface StaticPageRepository {

    StaticPage save(StaticPage staticPage);

    Optional<StaticPage> findById(String id);

    Optional<StaticPage> findBySiteIdAndSlug(String siteId, String slug);

    List<StaticPage> findAllBySiteId(String siteId);

    boolean existsBySiteIdAndSlug(String siteId, String slug);

    void delete(StaticPage staticPage);

    void deleteAllBySiteId(String siteId);

    void flush();

}
