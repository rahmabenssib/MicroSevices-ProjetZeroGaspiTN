package tn.zerogaspi.insight.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Documentation Swagger : http://localhost:8085/swagger-ui.html */
@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI insightOpenApi() {
        return new OpenAPI().info(new Info()
                .title("ZeroGaspi TN - insight-service")
                .version("v1")
                .description("Prevision des invendus, prix suggere, rappel de publication, bilan d'impact. "
                        + "Les en-tetes X-User-Id et X-User-Role seront poses par l'API Gateway."));
    }

    /** Pre-remplit les en-tetes d'identite pour pouvoir tester depuis Swagger UI. */
    @Bean
    OperationCustomizer identityHeaderExamples() {
        return (operation, handlerMethod) -> {
            if (operation.getParameters() != null) {
                operation.getParameters().forEach(parameter -> {
                    if ("X-User-Id".equals(parameter.getName())) {
                        parameter.setExample("11111111-1111-1111-1111-111111111111");
                    } else if ("X-User-Role".equals(parameter.getName())) {
                        parameter.setExample("MERCHANT");
                    }
                });
            }
            return operation;
        };
    }
}
