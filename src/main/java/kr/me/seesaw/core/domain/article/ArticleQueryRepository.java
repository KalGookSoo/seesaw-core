package kr.me.seesaw.core.domain.article;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ArticleQueryRepository {

    List<Article> search(int offset, int limit, String sort, String categoryId, String keyField, String keyWord);

    long count(String categoryId, String keyField, String keyWord);

    List<Article> findAllByCategoryId(List<String> categoryIds, LocalDateTime createdDate);

    Optional<Article> findFirstNext(String categoryId, String keyField, String keyWord, LocalDateTime createdDate, String sortOrder);

    List<Article> searchVisible(int offset, int limit, String sort, String categoryId, String keyField, String keyWord, ArticleReadPolicy.Scope scope, String username);

    long countVisible(String categoryId, String keyField, String keyWord, ArticleReadPolicy.Scope scope, String username);

    Optional<Article> findFirstNextVisible(String categoryId, String keyField, String keyWord, LocalDateTime createdDate, String sortOrder, ArticleReadPolicy.Scope scope, String username);

}
