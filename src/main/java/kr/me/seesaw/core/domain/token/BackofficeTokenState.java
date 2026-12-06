package kr.me.seesaw.core.domain.token;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import kr.me.seesaw.core.domain.BaseEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;

@Entity
@Table(name = "tb_backoffice_token_state")
@Getter
@NoArgsConstructor
@Comment("백오피스 토큰 상태")
public class BackofficeTokenState extends BaseEntity {
    @Column(name = "user_id", length = 36, nullable = false, unique = true, updatable = false)
    @Comment("계정 식별자")
    private String userId;

    @Column(name = "token_version", nullable = false)
    @Comment("토큰 무효화 버전")
    private long tokenVersion;

    public BackofficeTokenState(String userId) { this.userId = userId; }
    public void invalidate() { tokenVersion = Math.incrementExact(tokenVersion); }
}
