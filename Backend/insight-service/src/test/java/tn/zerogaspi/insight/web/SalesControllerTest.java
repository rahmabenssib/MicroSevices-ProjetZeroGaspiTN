package tn.zerogaspi.insight.web;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.zerogaspi.insight.service.SalesHistoryService;

@WebMvcTest(SalesController.class)
class SalesControllerTest {

    private static final String SELLER = "11111111-1111-1111-1111-111111111111";

    @Autowired
    MockMvc mvc;
    @MockitoBean
    SalesHistoryService sales;

    @Test
    void invalidQuantityIs400() throws Exception {
        mvc.perform(post("/api/v1/insights/sales")
                        .header("X-User-Id", SELLER).header("X-User-Role", "MERCHANT")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"time":"2026-11-29T10:00:00Z","eventType":"SOLD","offerId":"a","quantity":0}
                                """))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(sales);
    }

    @Test
    void deleteWithoutIdentityIs401() throws Exception {
        mvc.perform(delete("/api/v1/insights/sales/" + UUID.randomUUID()))
                .andExpect(status().isUnauthorized());
        verifyNoInteractions(sales);
    }

    @Test
    void deleteIs204() throws Exception {
        UUID id = UUID.randomUUID();

        mvc.perform(delete("/api/v1/insights/sales/" + id)
                        .header("X-User-Id", SELLER).header("X-User-Role", "COOK"))
                .andExpect(status().isNoContent());

        verify(sales).delete(UUID.fromString(SELLER), id);
    }
}
