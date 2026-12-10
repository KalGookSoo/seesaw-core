package kr.me.seesaw.core.domain.staticpage.persistence;

import kr.me.seesaw.core.domain.staticpage.StaticPage;
import kr.me.seesaw.core.domain.staticpage.StaticPageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class StaticPageRepositoryImpl implements StaticPageRepository {

    private final JpaStaticPageRepository jpaStaticPageRepository;

    @Override
    public StaticPage save(StaticPage staticPage) {
        return jpaStaticPageRepository.save(staticPage);
    }

    @Override
    public Optional<StaticPage> findById(String id) {
        return jpaStaticPageRepository.findById(id);
    }

    @Override
    public Optional<StaticPage> findBySiteIdAndSlug(String siteId, String slug) {
        return jpaStaticPageRepository.findBySiteIdAndSlug(siteId, slug);
    }

    @Override
    public List<StaticPage> findAllBySiteId(String siteId) {
        return jpaStaticPageRepository.findAllBySiteId(siteId, Sort.by(Sort.Direction.DESC, "lastModifiedDate"));
    }

    @Override
    public boolean existsBySiteIdAndSlug(String siteId, String slug) {
        return jpaStaticPageRepository.existsBySiteIdAndSlug(siteId, slug);
    }

    @Override
    public void delete(StaticPage staticPage) {
        jpaStaticPageRepository.delete(staticPage);
    }

    @Override
    public void deleteAllBySiteId(String siteId) {
        jpaStaticPageRepository.deleteAllBySiteId(siteId);
    }

    @Override
    public void flush() {
        jpaStaticPageRepository.flush();
    }

}
