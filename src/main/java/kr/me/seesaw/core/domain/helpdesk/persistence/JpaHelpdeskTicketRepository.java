package kr.me.seesaw.core.domain.helpdesk.persistence;

import kr.me.seesaw.core.domain.helpdesk.HelpdeskTicket;
import kr.me.seesaw.core.domain.helpdesk.HelpdeskTicketType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface JpaHelpdeskTicketRepository extends Repository<HelpdeskTicket, String> {

    HelpdeskTicket save(HelpdeskTicket ticket);

    Optional<HelpdeskTicket> findById(String id);

    Page<HelpdeskTicket> findAllBySiteId(String siteId, Pageable pageable);

    Page<HelpdeskTicket> findAllBySiteIdAndType(String siteId, HelpdeskTicketType type, Pageable pageable);

    Page<HelpdeskTicket> findAllByType(HelpdeskTicketType type, Pageable pageable);

    long countByTypeAndCreatedIpAndCreatedDateAfter(HelpdeskTicketType type, String createdIp, LocalDateTime after);

}
