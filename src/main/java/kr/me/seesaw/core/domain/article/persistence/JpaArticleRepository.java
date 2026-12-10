package kr.me.seesaw.core.domain.article.persistence;

import kr.me.seesaw.core.domain.article.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

public interface JpaArticleRepository extends Repository<Article, String> {

    @Query("""
            select a from Article a
            where a.createdBy = :username and a.category.id in :categoryIds
              and a.exposed = true
            """)
    Page<Article> findActivity(@Param("username") String username, @Param("categoryIds") List<String> categoryIds, Pageable pageable);

    Article save(Article article);

    Article saveAndFlush(Article article);

    void delete(Article article);

    Optional<Article> findById(String id);

    Article getReferenceById(String id);

    Page<Article> findAllByCategoryId(String categoryId, Pageable pageable);

    List<Article> findAllByCategoryIdInAndExposed(List<String> categoryIds, boolean exposed, Sort sort);

    List<Article> findAllByCategoryIdAndFixed(String categoryId, boolean fixed, Sort sort);

}
