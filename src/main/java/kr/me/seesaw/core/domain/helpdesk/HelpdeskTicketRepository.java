package kr.me.seesaw.core.domain.helpdesk;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.Optional;

public interface HelpdeskTicketRepository {

    HelpdeskTicket save(HelpdeskTicket ticket);

    Optional<HelpdeskTicket> findById(String id);

    Page<HelpdeskTicket> findAllBySiteId(String siteId, Pageable pageable);

    Page<HelpdeskTicket> findAllBySiteIdAndType(String siteId, HelpdeskTicketType type, Pageable pageable);

    Page<HelpdeskTicket> findAllByType(HelpdeskTicketType type, Pageable pageable);

    /** 같은 IP에서 기준 시각 이후 접수한 건수. 비로그인 접수 제한에 쓴다. */
    long countByTypeAndCreatedIpAndCreatedDateAfter(HelpdeskTicketType type, String createdIp, LocalDateTime after);

}
