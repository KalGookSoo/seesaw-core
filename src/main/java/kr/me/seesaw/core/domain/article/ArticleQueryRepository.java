package kr.me.seesaw.core.domain.article;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ArticleQueryRepository {

    List<Article> search(int offset, int limit, String sort, String categoryId, String keyField, String keyWord);

    long count(String categoryId, String keyField, String keyWord);

    List<Article> findAllByCategoryId(List<String> categoryIds, LocalDateTime createdDate);

    Optional<Article> findFirstNext(String categoryId, String keyField, String keyWord, LocalDateTime createdDate, String sortOrder);

    List<Article> searchVisible(int offset, int limit, String sort, String categoryId, String keyField, String keyWord, ArticleReadPolicy.Scope scope, String username);

    long countVisible(String categoryId, String keyField, String keyWord, ArticleReadPolicy.Scope scope, String username);

    /**
     * 사이트 통합 검색에서 읽을 수 있는 글만 조회한다.
     *
     * @param readableCategoryIds 모든 글을 읽을 수 있는 카테고리
     * @param ownCategoryIds 본인 글만 읽을 수 있는 카테고리
     */
    List<Article> searchSiteVisible(String siteId, String keyword, Collection<String> readableCategoryIds, Collection<String> ownCategoryIds, String username, int offset, int limit);

    long countSiteVisible(String siteId, String keyword, Collection<String> readableCategoryIds, Collection<String> ownCategoryIds, String username);

    Optional<Article> findFirstNextVisible(String categoryId, String keyField, String keyWord, LocalDateTime createdDate, String sortOrder, ArticleReadPolicy.Scope scope, String username);

}
