package kr.me.seesaw.core.domain.vote;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface VoteRepository {

    Page<Vote> findActivity(String username, List<String> categoryIds, Pageable pageable);

    /** 모든 글을 읽을 수 있는 카테고리와 본인 글만 읽을 수 있는 카테고리를 구분해 내가 좋아요한 대상을 조회한다. */
    Page<Vote> findVisibleActivity(String username, List<String> readableCategoryIds, List<String> ownCategoryIds, Pageable pageable);

    Vote save(Vote vote);

    Optional<Vote> findByCreatedByAndReferenceId(String createdBy, String referenceId);

    long countByReferenceIdAndApproved(String referenceId, boolean approved);

    List<Vote> findAllByReferenceIdInAndApproved(List<String> referenceIds, boolean approved);

    void delete(Vote vote);

}
