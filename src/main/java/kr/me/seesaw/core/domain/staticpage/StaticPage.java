package kr.me.seesaw.core.domain.staticpage;

import jakarta.persistence.*;
import kr.me.seesaw.core.domain.BaseEntity;
import kr.me.seesaw.core.domain.site.Site;
import lombok.*;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.time.LocalDateTime;

/**
 * 운영자가 블록 편집기로 만드는 사이트별 정적 페이지.
 * 편집 중인 문서(draftJson)와 게시본(publishedJson, publishedHtml)을 분리해 보관한다.
 */
@Getter
@Setter(AccessLevel.PROTECTED)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(exclude = {"site"}, callSuper = true)
@ToString(exclude = {"site", "draftJson", "publishedJson", "publishedHtml"})
@Entity
@Table(name = "tb_static_page",
        uniqueConstraints = @UniqueConstraint(name = "uk_static_page_site_slug", columnNames = {"site_id", "slug"}),
        indexes = @Index(columnList = "site_id"))
@Comment("정적 페이지")
@DynamicInsert
@DynamicUpdate
public class StaticPage extends BaseEntity {

    @Comment("사이트")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "site_id", referencedColumnName = "id", nullable = false)
    private Site site;

    @Column(name = "site_id", insertable = false, updatable = false)
    @Comment("사이트 식별자")
    private String siteId;

    @Column(nullable = false, length = 100)
    @Comment("사이트 내 고유 주소 이름")
    private String slug;

    @Column(nullable = false)
    @Comment("제목")
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Comment("게시 상태")
    private StaticPageStatus status;

    @Column(columnDefinition = "TEXT")
    @Comment("임시저장 문서(tiptap JSON)")
    private String draftJson;

    @Column(columnDefinition = "TEXT")
    @Comment("게시 문서(tiptap JSON)")
    private String publishedJson;

    @Column(columnDefinition = "TEXT")
    @Comment("게시 HTML(서버 정제)")
    private String publishedHtml;

    @Comment("게시일시")
    private LocalDateTime publishedAt;

    @Comment("게시자")
    private String publishedBy;

    @Column(length = 300)
    @Comment("검색엔진 설명")
    private String metaDescription;

    @Column(length = 500)
    @Comment("공유 이미지 URL")
    private String ogImageUrl;

    public static StaticPage create(Site site, String slug, String title, String draftJson) {
        StaticPage page = new StaticPage();
        page.site = site;
        page.siteId = site.getId();
        page.slug = slug;
        page.title = title;
        page.status = StaticPageStatus.DRAFT;
        page.draftJson = draftJson;
        return page;
    }

    public void updateSettings(String slug, String title, String metaDescription, String ogImageUrl) {
        this.slug = slug;
        this.title = title;
        this.metaDescription = metaDescription;
        this.ogImageUrl = ogImageUrl;
    }

    /** 임시저장은 게시본에 영향을 주지 않는다. */
    public void saveDraft(String draftJson) {
        this.draftJson = draftJson;
    }

    public void publish(String json, String html, String publishedBy, LocalDateTime publishedAt) {
        this.draftJson = json;
        this.publishedJson = json;
        this.publishedHtml = html;
        this.publishedBy = publishedBy;
        this.publishedAt = publishedAt;
        this.status = StaticPageStatus.PUBLISHED;
    }

    /** 게시 취소. 게시본은 편집 초기화에 쓰도록 남겨 두고 공개 조회에서만 제외한다. */
    public void unpublish() {
        this.status = StaticPageStatus.DRAFT;
    }

    public boolean isPublished() {
        return status == StaticPageStatus.PUBLISHED;
    }

    public boolean belongsTo(String siteId) {
        return this.siteId != null && this.siteId.equals(siteId);
    }

}
