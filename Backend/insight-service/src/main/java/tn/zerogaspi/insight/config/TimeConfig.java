package tn.zerogaspi.insight.config;

import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TimeConfig {

    /** Horloge dans le fuseau de la plateforme ; remplacable dans les tests. */
    @Bean
    Clock clock(InsightProperties properties) {
        return Clock.system(properties.zone());
    }
}
