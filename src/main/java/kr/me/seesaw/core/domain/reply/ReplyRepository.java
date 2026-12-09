package kr.me.seesaw.core.domain.reply;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ReplyRepository {

    Page<Reply> findActivity(String username, List<String> categoryIds, Pageable pageable);

    /** 모든 글을 읽을 수 있는 카테고리와 본인 글만 읽을 수 있는 카테고리를 구분해 내 댓글을 조회한다. */
    Page<Reply> findVisibleActivity(String username, List<String> readableCategoryIds, List<String> ownCategoryIds, Pageable pageable);

    Reply save(Reply reply);

    Optional<Reply> findById(String id);

    List<Reply> findAll();

    void deleteById(String id);

    void delete(Reply reply);

    List<Reply> findAllByArticleIdIn(List<String> articleIds);

    void deleteAllInBatch(Iterable<Reply> entities);

    Reply getReferenceById(String id);

}
