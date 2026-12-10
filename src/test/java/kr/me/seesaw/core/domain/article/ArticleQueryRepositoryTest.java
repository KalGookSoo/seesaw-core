package kr.me.seesaw.core.domain.article;

import kr.me.seesaw.core.domain.article.persistence.ArticleQueryRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestConstructor;
import kr.me.seesaw.core.domain.category.Category;
import kr.me.seesaw.core.domain.category.CategoryType;
import kr.me.seesaw.core.domain.site.Site;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles({"test"})
@DataJpaTest
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
class ArticleQueryRepositoryTest {

    private final TestEntityManager entityManager;

    private ArticleQueryRepository articleQueryRepository;

    public ArticleQueryRepositoryTest(TestEntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @BeforeEach
    void setup() {
        articleQueryRepository = new ArticleQueryRepositoryImpl(entityManager.getEntityManager());
    }

    @Test
    void 본인_조회_범위는_페이지_건수와_이전글에_동일하게_적용된다() {
        Site site = new Site(); site.setName("테스트"); site.setDomainName("scope.test"); entityManager.persist(site);
        Category category = new Category(); category.setName("상담"); category.setType(CategoryType.BOARD); category.setSite(site); category.setSequence(0); entityManager.persist(category);
        Article mine = new Article(); mine.setCategory(category); mine.setTitle("내 글"); mine.setCreatedBy("author"); mine.setCreatedDate(LocalDateTime.of(2025, 1, 1, 0, 0)); entityManager.persist(mine);
        Article other = new Article(); other.setCategory(category); other.setTitle("다른 글"); other.setCreatedBy("other"); other.setCreatedDate(LocalDateTime.of(2025, 1, 2, 0, 0)); entityManager.persist(other);
        entityManager.flush(); entityManager.clear();

        var repo = articleQueryRepository;
        String id = category.getId();
        assertEquals(1, repo.countVisible(id, null, null, ArticleReadPolicy.Scope.OWN, "author"));
        assertEquals("내 글", repo.searchVisible(0, 10, "createdDate DESC", id, null, null, ArticleReadPolicy.Scope.OWN, "author").get(0).getTitle());
        assertEquals(2, repo.countVisible(id, null, null, ArticleReadPolicy.Scope.ALL, null));
        assertEquals(0, repo.countVisible(id, null, null, ArticleReadPolicy.Scope.NONE, null));
        assertEquals("내 글", repo.findFirstNextVisible(id, null, null, LocalDateTime.of(2025, 1, 3, 0, 0), "DESC", ArticleReadPolicy.Scope.OWN, "author").orElseThrow().getTitle());
        assertThrows(IllegalArgumentException.class, () -> repo.countVisible(id, null, null, ArticleReadPolicy.Scope.OWN, null));
    }

}
