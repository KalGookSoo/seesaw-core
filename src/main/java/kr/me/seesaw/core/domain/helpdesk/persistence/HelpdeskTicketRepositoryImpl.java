package kr.me.seesaw.core.domain.helpdesk.persistence;

import kr.me.seesaw.core.domain.helpdesk.HelpdeskTicket;
import kr.me.seesaw.core.domain.helpdesk.HelpdeskTicketRepository;
import kr.me.seesaw.core.domain.helpdesk.HelpdeskTicketType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class HelpdeskTicketRepositoryImpl implements HelpdeskTicketRepository {

    private final JpaHelpdeskTicketRepository jpaHelpdeskTicketRepository;

    @Override
    public HelpdeskTicket save(HelpdeskTicket ticket) {
        return jpaHelpdeskTicketRepository.save(ticket);
    }

    @Override
    public Optional<HelpdeskTicket> findById(String id) {
        return jpaHelpdeskTicketRepository.findById(id);
    }

    @Override
    public Page<HelpdeskTicket> findAllBySiteId(String siteId, Pageable pageable) {
        return jpaHelpdeskTicketRepository.findAllBySiteId(siteId, pageable);
    }

    @Override
    public Page<HelpdeskTicket> findAllBySiteIdAndType(String siteId, HelpdeskTicketType type, Pageable pageable) {
        return jpaHelpdeskTicketRepository.findAllBySiteIdAndType(siteId, type, pageable);
    }

    @Override
    public Page<HelpdeskTicket> findAllByType(HelpdeskTicketType type, Pageable pageable) {
        return jpaHelpdeskTicketRepository.findAllByType(type, pageable);
    }

    @Override
    public long countByTypeAndCreatedIpAndCreatedDateAfter(HelpdeskTicketType type, String createdIp, LocalDateTime after) {
        return jpaHelpdeskTicketRepository.countByTypeAndCreatedIpAndCreatedDateAfter(type, createdIp, after);
    }

}
