package kr.me.seesaw.core.domain.helpdesk;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import kr.me.seesaw.core.domain.BaseEntity;
import kr.me.seesaw.core.domain.site.Site;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

/**
 * 1:1 문의·신고·비즈니스 문의 접수 내역. 답변과 처리 상태는 두지 않는다.
 * 첨부파일은 {@code Attachment.referenceId}로 연결한다.
 */
@Getter
@Setter(AccessLevel.PROTECTED)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode(exclude = {"site"}, callSuper = true)
@ToString(exclude = {"site", "content", "authorName", "replyEmail"})
@Entity
@Table(name = "tb_helpdesk_ticket", indexes = {
        @Index(name = "idx_helpdesk_ticket_site", columnList = "site_id, created_date"),
        @Index(name = "idx_helpdesk_ticket_type", columnList = "type, created_date")
})
@Comment("문의·신고")
@DynamicInsert
@DynamicUpdate
public class HelpdeskTicket extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "site_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @Comment("접수 사이트(비즈니스 문의는 없음)")
    private Site site;

    @Column(name = "site_id", insertable = false, updatable = false)
    private String siteId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Comment("유형")
    private HelpdeskTicketType type;

    @Column(nullable = false)
    @Comment("제목 또는 신고 사유")
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    @Comment("본문")
    private String content;

    @Column(nullable = false)
    @Comment("작성자 이름")
    private String authorName;

    @Column(nullable = false)
    @Comment("접수 시점 회신 이메일")
    private String replyEmail;

    /** 사이트 회원의 문의·신고를 만든다. */
    public static HelpdeskTicket ofSite(Site site, HelpdeskTicketType type, String title, String content, String authorName, String replyEmail) {
        if (type == HelpdeskTicketType.BUSINESS) {
            throw new IllegalArgumentException("비즈니스 문의는 사이트에 속하지 않습니다.");
        }
        HelpdeskTicket ticket = of(type, title, content, authorName, replyEmail);
        ticket.setSite(site);
        ticket.setSiteId(site.getId());
        return ticket;
    }

    /** 사이트에 속하지 않는 비즈니스 문의를 만든다. */
    public static HelpdeskTicket ofBusiness(String title, String content, String authorName, String replyEmail) {
        return of(HelpdeskTicketType.BUSINESS, title, content, authorName, replyEmail);
    }

    private static HelpdeskTicket of(HelpdeskTicketType type, String title, String content, String authorName, String replyEmail) {
        HelpdeskTicket ticket = new HelpdeskTicket();
        ticket.setType(type);
        ticket.setTitle(title);
        ticket.setContent(content);
        ticket.setAuthorName(authorName);
        ticket.setReplyEmail(replyEmail);
        return ticket;
    }

    /** 첨부파일 주소로 바꾸고 정제한 본문으로 교체한다. */
    public void changeContent(String content) {
        setContent(content);
    }

}
