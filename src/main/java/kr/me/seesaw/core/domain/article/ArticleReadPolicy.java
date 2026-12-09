package kr.me.seesaw.core.domain.article;

/** 게시글 조회 시 목록·상세에서 공통으로 사용할 접근 범위. */
public final class ArticleReadPolicy {
    private ArticleReadPolicy() {}

    public enum Scope { ALL, OWN, NONE }

    /**
     * @param operator 해당 사이트의 운영자 또는 전역 최고관리자인지 여부
     * @param member 해당 사이트의 회원 자격이 있는지 여부
     * @param categoryExposed 카테고리의 이용 가능 여부
     * @param memberRead 회원의 타인 글 읽기 허용 여부
     * @param anonymousRead 비로그인 읽기 허용 여부
     * @return 사이트와 카테고리에 대한 목록 조회 범위
     */
    public static Scope scope(boolean operator, boolean member, boolean categoryExposed,
                              boolean memberRead, boolean anonymousRead) {
        if (operator) return Scope.ALL;
        if (!categoryExposed) return member ? Scope.OWN : Scope.NONE;
        if (member) return memberRead || anonymousRead ? Scope.ALL : Scope.OWN;
        return anonymousRead ? Scope.ALL : Scope.NONE;
    }

    public static boolean canRead(Scope scope, boolean owner) {
        return scope == Scope.ALL || (scope == Scope.OWN && owner);
    }
}
