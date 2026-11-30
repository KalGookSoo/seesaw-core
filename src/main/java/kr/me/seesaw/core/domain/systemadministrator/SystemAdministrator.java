package kr.me.seesaw.core.domain.systemadministrator;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import kr.me.seesaw.core.domain.BaseEntity;
import kr.me.seesaw.core.domain.user.User;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "tb_system_administrator", uniqueConstraints = @UniqueConstraint(name = "uq_tb_system_administrator_user_id", columnNames = "user_id"))
@Comment("시스템 전체를 관리하는 최고관리자")
@DynamicInsert
@DynamicUpdate
public class SystemAdministrator extends BaseEntity {

    @Comment("최고관리자 계정 식별자")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public SystemAdministrator(User user) {
        this.user = java.util.Objects.requireNonNull(user);
    }
}
