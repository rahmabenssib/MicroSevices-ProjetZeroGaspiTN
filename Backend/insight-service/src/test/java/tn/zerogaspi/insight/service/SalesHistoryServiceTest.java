package tn.zerogaspi.insight.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import tn.zerogaspi.insight.domain.SalesHistory;
import tn.zerogaspi.insight.repository.SalesHistoryRepository;

class SalesHistoryServiceTest {

    private final SalesHistoryRepository history = mock(SalesHistoryRepository.class);
    private final SalesHistoryService service = new SalesHistoryService(history, null, Clock.systemUTC());

    @Test
    void anotherSellersRecordCannotBeDeleted() {
        UUID seller = UUID.randomUUID();
        UUID id = UUID.randomUUID();
        when(history.findByIdAndSellerId(id, seller)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.delete(seller, id))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("404");

        verify(history, never()).delete(any(SalesHistory.class));
    }
}
