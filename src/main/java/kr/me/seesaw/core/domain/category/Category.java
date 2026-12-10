package kr.me.seesaw.core.domain.category;

import jakarta.persistence.*;
import kr.me.seesaw.core.domain.AbstractHierarchical;
import kr.me.seesaw.core.domain.article.Article;
import kr.me.seesaw.core.domain.site.Site;
import lombok.*;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"site", "articles"}, callSuper = true)
@ToString(exclude = {"site", "articles"})

@Entity
@Table(name = "tb_category", indexes = {
        @Index(columnList = "site_id"),
        @Index(columnList = "parent_id")
})
@DynamicInsert
@DynamicUpdate
@Comment("카테고리")
public class Category extends AbstractHierarchical<Category> {

    @Comment("이름")
    private String name;

    @Comment("설명")
    private String description;

    @Enumerated(EnumType.STRING)
    @Comment("타입")
    private CategoryType type;

    @Comment("사이트 노출여부")
    private boolean siteExposed;

    @Comment("사이트 노출순서")
    private int siteExposedOrder;

    @Comment("노출여부")
    private boolean exposed;

    @Comment("순서")
    private Integer sequence;

    @Column(name = "site_id", insertable = false, updatable = false)
    private String siteId;

    @Comment("연결 정적 페이지 식별자(STATIC_CONTENT 카테고리 전용)")
    @Column(name = "static_page_id", length = 36)
    private String staticPageId;

    @Comment("사이트")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "site_id", referencedColumnName = "id")
    private Site site;

    @OneToMany(mappedBy = "category", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Article> articles = new ArrayList<>();

}
