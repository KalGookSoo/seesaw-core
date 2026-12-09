package kr.me.seesaw.core.domain.category;

import jakarta.persistence.*;
import kr.me.seesaw.core.domain.BaseEntity;
import kr.me.seesaw.core.domain.role.RoleName;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Comment;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "tb_category_authority", uniqueConstraints = @UniqueConstraint(name = "uq_category_authority", columnNames = {"category_id", "role_name", "authority_name"}))
@Comment("카테고리별 이용 권한")
public class CategoryAuthority extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @Comment("카테고리")
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(name = "role_name", nullable = false, length = 32)
    @Comment("대상 역할")
    private RoleName role;

    @Enumerated(EnumType.STRING)
    @Column(name = "authority_name", nullable = false, length = 64)
    @Comment("허용 행위")
    private CategoryAuthorityName authority;

    public CategoryAuthority(Category category, RoleName role, CategoryAuthorityName authority) {
        this.category = category;
        this.role = role;
        this.authority = authority;
    }
}
