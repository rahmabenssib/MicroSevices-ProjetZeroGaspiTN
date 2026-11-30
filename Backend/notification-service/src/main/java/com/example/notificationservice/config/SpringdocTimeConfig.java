package com.example.notificationservice.config;

import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.media.StringSchema;
import org.springdoc.core.utils.SpringDocUtils;
import org.springframework.context.annotation.Configuration;

import java.time.LocalTime;

@Configuration
public class SpringdocTimeConfig {

    static {
        Schema<LocalTime> localTimeSchema = new StringSchema()
                .example("22:00:00")
                .format("HH:mm:ss");
        SpringDocUtils.getConfig().replaceWithSchema(LocalTime.class, localTimeSchema);
    }
}