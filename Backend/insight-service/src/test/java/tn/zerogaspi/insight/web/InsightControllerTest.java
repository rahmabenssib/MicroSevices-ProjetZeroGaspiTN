package tn.zerogaspi.insight.web;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Clock;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.zerogaspi.insight.service.ForecastEngine;
import tn.zerogaspi.insight.service.ReminderService;

@WebMvcTest(InsightController.class)
@Import(InsightControllerTest.Config.class)
class InsightControllerTest {

    @TestConfiguration
    static class Config {
        @Bean
        Clock clock() {
            return Clock.systemUTC();
        }
    }

    private static final String SELLER = "11111111-1111-1111-1111-111111111111";

    @Autowired
    MockMvc mvc;
    @MockitoBean
    ForecastEngine engine;
    @MockitoBean
    ReminderService reminders;

    @Test
    void missingIdentityIs401() throws Exception {
        mvc.perform(get("/api/v1/insights/forecast")).andExpect(status().isUnauthorized());
    }

    @Test
    void consumerIs403() throws Exception {
        mvc.perform(get("/api/v1/insights/forecast")
                        .header("X-User-Id", SELLER).header("X-User-Role", "CONSUMER"))
                .andExpect(status().isForbidden());
    }

    @Test
    void invalidStockIs400() throws Exception {
        mvc.perform(get("/api/v1/insights/price-suggestion?basePrice=12&stock=0")
                        .header("X-User-Id", SELLER).header("X-User-Role", "MERCHANT"))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(engine);
    }
}
