package kr.me.seesaw.core.domain.article.persistence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import kr.me.seesaw.core.domain.article.Article;
import kr.me.seesaw.core.domain.article.ArticleQueryRepository;
import kr.me.seesaw.core.domain.article.ArticleReadPolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class ArticleQueryRepositoryImpl implements ArticleQueryRepository {

    private final EntityManager em;

    @Override
    public List<Article> search(int offset, int limit, String sort, String categoryId, String keyField, String keyWord) {
        return searchInternal(offset, limit, sort, categoryId, keyField, keyWord, null, null);
    }

    @Override
    public List<Article> searchVisible(int offset, int limit, String sort, String categoryId, String keyField, String keyWord, ArticleReadPolicy.Scope scope, String username) {
        validateScope(categoryId, scope, username);
        return searchInternal(offset, limit, sort, categoryId, keyField, keyWord, scope, username);
    }

    private List<Article> searchInternal(int offset, int limit, String sort, String categoryId, String keyField, String keyWord, ArticleReadPolicy.Scope scope, String username) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> article = cq.from(Article.class);

        List<Predicate> predicates = getPredicates(cb, article, categoryId, keyField, keyWord);
        addScopePredicate(cb, article, predicates, scope, username);
        cq.where(predicates.toArray(new Predicate[0]));

        if (StringUtils.hasText(sort)) {
            String[] parts = sort.split(" ");
            String field = parts[0].contains(".") ? parts[0].substring(parts[0].lastIndexOf(".") + 1) : parts[0];
            if (parts.length > 1 && "DESC".equalsIgnoreCase(parts[1])) {
                cq.orderBy(cb.desc(article.get(field)));
            } else {
                cq.orderBy(cb.asc(article.get(field)));
            }
        }

        TypedQuery<Article> query = em.createQuery(cq);
        query.setFirstResult(offset);
        query.setMaxResults(limit);

        return query.getResultList();
    }

    @Override
    public long count(String categoryId, String keyField, String keyWord) {
        return countInternal(categoryId, keyField, keyWord, null, null);
    }

    @Override
    public long countVisible(String categoryId, String keyField, String keyWord, ArticleReadPolicy.Scope scope, String username) {
        validateScope(categoryId, scope, username);
        return countInternal(categoryId, keyField, keyWord, scope, username);
    }

    private long countInternal(String categoryId, String keyField, String keyWord, ArticleReadPolicy.Scope scope, String username) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Article> article = cq.from(Article.class);

        List<Predicate> predicates = getPredicates(cb, article, categoryId, keyField, keyWord);
        addScopePredicate(cb, article, predicates, scope, username);
        cq.select(cb.count(article)).where(predicates.toArray(new Predicate[0]));

        return em.createQuery(cq).getSingleResult();
    }

    @Override
    public List<Article> findAllByCategoryId(List<String> categoryIds, LocalDateTime createdDate) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> article = cq.from(Article.class);

        Predicate categoryPredicate = article.get("category").get("id").in(categoryIds);
        Predicate datePredicate = cb.greaterThanOrEqualTo(article.get("createdDate"), createdDate);

        cq.where(cb.and(categoryPredicate, datePredicate));

        return em.createQuery(cq).getResultList();
    }

    private List<Predicate> getPredicates(CriteriaBuilder cb, Root<Article> article, String categoryId, String keyField, String keyWord) {
        List<Predicate> predicates = new ArrayList<>();

        if (StringUtils.hasText(categoryId)) {
            predicates.add(cb.equal(article.get("category").get("id"), categoryId));
        }

        if (StringUtils.hasText(keyWord)) {
            String pattern = "%" + keyWord + "%";
            switch (keyField) {
                case "title" -> predicates.add(cb.like(article.get("title"), pattern));
                case "content" -> predicates.add(cb.like(article.get("content"), pattern));
                case "createdBy" -> predicates.add(cb.like(article.get("createdBy"), pattern));
            }
        }

        return predicates;
    }

    @Override
    public Optional<Article> findFirstNext(String categoryId, String keyField, String keyWord, LocalDateTime createdDate, String sortOrder) {
        return findFirstNextInternal(categoryId, keyField, keyWord, createdDate, sortOrder, null, null);
    }

    @Override
    public Optional<Article> findFirstNextVisible(String categoryId, String keyField, String keyWord, LocalDateTime createdDate, String sortOrder, ArticleReadPolicy.Scope scope, String username) {
        validateScope(categoryId, scope, username);
        return findFirstNextInternal(categoryId, keyField, keyWord, createdDate, sortOrder, scope, username);
    }

    private Optional<Article> findFirstNextInternal(String categoryId, String keyField, String keyWord, LocalDateTime createdDate, String sortOrder, ArticleReadPolicy.Scope scope, String username) {
        if (createdDate == null) {
            throw new IllegalArgumentException("createdDate가 null입니다.");
        }

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> article = cq.from(Article.class);

        List<Predicate> predicates = getPredicates(cb, article, categoryId, keyField, keyWord);
        addScopePredicate(cb, article, predicates, scope, username);
        if ("DESC".equalsIgnoreCase(sortOrder)) {
            predicates.add(cb.lessThan(article.get("createdDate"), createdDate));
            cq.orderBy(cb.desc(article.get("createdDate")));
        } else {
            predicates.add(cb.greaterThan(article.get("createdDate"), createdDate));
            cq.orderBy(cb.asc(article.get("createdDate")));
        }

        cq.where(predicates.toArray(new Predicate[0]));

        TypedQuery<Article> query = em.createQuery(cq);
        query.setMaxResults(1);

        return query.getResultList().stream().findFirst();
    }

    @Override
    public List<Article> searchSiteVisible(String siteId, String keyword, Collection<String> readableCategoryIds, Collection<String> ownCategoryIds, String username, int offset, int limit) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Article> cq = cb.createQuery(Article.class);
        Root<Article> article = cq.from(Article.class);
        Predicate visible = siteVisiblePredicate(cb, article, readableCategoryIds, ownCategoryIds, username);
        if (visible == null) return List.of();
        cq.where(cb.and(siteSearchPredicate(cb, article, siteId, keyword), visible)).orderBy(cb.desc(article.get("createdDate")));
        return em.createQuery(cq).setFirstResult(offset).setMaxResults(limit).getResultList();
    }

    @Override
    public long countSiteVisible(String siteId, String keyword, Collection<String> readableCategoryIds, Collection<String> ownCategoryIds, String username) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Article> article = cq.from(Article.class);
        Predicate visible = siteVisiblePredicate(cb, article, readableCategoryIds, ownCategoryIds, username);
        if (visible == null) return 0;
        cq.select(cb.count(article)).where(cb.and(siteSearchPredicate(cb, article, siteId, keyword), visible));
        return em.createQuery(cq).getSingleResult();
    }

    private Predicate siteSearchPredicate(CriteriaBuilder cb, Root<Article> article, String siteId, String keyword) {
        String pattern = "%" + keyword.toLowerCase() + "%";
        return cb.and(
                cb.equal(article.get("category").get("site").get("id"), siteId),
                cb.isTrue(article.get("exposed")),
                cb.or(cb.like(cb.lower(article.get("title")), pattern), cb.like(cb.lower(article.get("content")), pattern))
        );
    }

    /** 읽을 수 있는 카테고리가 하나도 없으면 null을 반환한다. */
    private Predicate siteVisiblePredicate(CriteriaBuilder cb, Root<Article> article, Collection<String> readableCategoryIds, Collection<String> ownCategoryIds, String username) {
        List<Predicate> visible = new ArrayList<>();
        if (!readableCategoryIds.isEmpty()) visible.add(article.get("category").get("id").in(readableCategoryIds));
        if (!ownCategoryIds.isEmpty() && StringUtils.hasText(username)) {
            visible.add(cb.and(article.get("category").get("id").in(ownCategoryIds), cb.equal(article.get("createdBy"), username)));
        }
        return visible.isEmpty() ? null : cb.or(visible.toArray(new Predicate[0]));
    }

    private void validateScope(String categoryId, ArticleReadPolicy.Scope scope, String username) {
        if (!StringUtils.hasText(categoryId) || scope == null || (scope == ArticleReadPolicy.Scope.OWN && !StringUtils.hasText(username))) {
            throw new IllegalArgumentException("카테고리와 조회 범위가 필요합니다.");
        }
    }

    private void addScopePredicate(CriteriaBuilder cb, Root<Article> article, List<Predicate> predicates, ArticleReadPolicy.Scope scope, String username) {
        if (scope == ArticleReadPolicy.Scope.NONE) predicates.add(cb.disjunction());
        else if (scope == ArticleReadPolicy.Scope.OWN) predicates.add(cb.equal(article.get("createdBy"), username));
    }

}
