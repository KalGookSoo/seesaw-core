package kr.me.seesaw.core.domain.article;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static kr.me.seesaw.core.domain.article.ArticleReadPolicy.Scope.*;

class ArticleReadPolicyTest {
    @Test
    void 회원은_읽기_권한이_없거나_카테고리가_불용이면_본인_글만_조회한다() {
        assertEquals(OWN, ArticleReadPolicy.scope(false, true, true, false, false));
        assertEquals(OWN, ArticleReadPolicy.scope(false, true, false, true, true));
        assertTrue(ArticleReadPolicy.canRead(OWN, true));
        assertFalse(ArticleReadPolicy.canRead(OWN, false));
        assertEquals(ALL, ArticleReadPolicy.scope(false, true, true, true, false));
        assertEquals(ALL, ArticleReadPolicy.scope(false, true, true, false, true));
    }

    @Test
    void 비회원과_탈퇴자는_작성자여도_본인_예외가_없고_공개_권한만_적용된다() {
        assertEquals(NONE, ArticleReadPolicy.scope(false, false, false, true, true));
        assertEquals(NONE, ArticleReadPolicy.scope(false, false, true, true, false));
        assertFalse(ArticleReadPolicy.canRead(NONE, true));
        assertEquals(ALL, ArticleReadPolicy.scope(false, false, true, false, true));
    }

    @Test
    void 대상_사이트_운영자는_카테고리의_동적_권한과_관계없이_조회한다() {
        assertEquals(ALL, ArticleReadPolicy.scope(true, true, false, false, false));
        assertTrue(ArticleReadPolicy.canRead(ALL, false));
    }
}
