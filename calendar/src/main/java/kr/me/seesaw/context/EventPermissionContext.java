package kr.me.seesaw.context;

import kr.me.seesaw.core.support.authentication.PrincipalProvider;
import kr.me.seesaw.core.domain.event.VEvent;
import kr.me.seesaw.core.domain.event.EventRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional(readOnly = true)
@RequiredArgsConstructor
@Service("eventContext")
public class EventPermissionContext implements EventContext {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    private final PrincipalProvider principalProvider;

    private final EventRepository eventRepository;

    @Override
    public boolean isOwner(String eventId) {
        logger.info("이벤트 소유자 확인: eventId={}", eventId);
        Authentication authentication = principalProvider.getAuthentication();
        if (authentication == null) {
            return false;
        }
        String username = authentication.getName();
        VEvent event = eventRepository.getReferenceById(eventId);
        return event.getCreatedBy().equals(username);
    }

}
