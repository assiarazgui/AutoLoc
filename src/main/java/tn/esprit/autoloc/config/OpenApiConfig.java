package tn.esprit.autoloc.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI autolocOpenApi() {
        return new OpenAPI().info(new Info()
                .title("AutoLoc API")
                .description("API REST de gestion de location de véhicules")
                .version("1.0.0"));
    }

    @Bean
    public GroupedOpenApi agencesGroup() {
        return GroupedOpenApi.builder()
                .group("Agences")
                .pathsToMatch("/agences/**", "/api/agences/**")
                .build();
    }

    @Bean
    public GroupedOpenApi clientsGroup() {
        return GroupedOpenApi.builder()
                .group("Clients")
                .pathsToMatch("/clients/**", "/api/clients/**")
                .build();
    }

    @Bean
    public GroupedOpenApi contratsGroup() {
        return GroupedOpenApi.builder()
                .group("Contrats")
                .pathsToMatch("/contrats/**", "/api/contrats/**")
                .build();
    }

    @Bean
    public GroupedOpenApi paiementsGroup() {
        return GroupedOpenApi.builder()
                .group("Paiements")
                .pathsToMatch("/paiements/**", "/api/paiements/**")
                .build();
    }

    @Bean
    public GroupedOpenApi employesGroup() {
        return GroupedOpenApi.builder()
                .group("Employes")
                .pathsToMatch("/employes/**", "/api/employes/**")
                .build();
    }

    @Bean
    public GroupedOpenApi vehiculesGroup() {
        return GroupedOpenApi.builder()
                .group("Vehicules")
                .pathsToMatch("/vehicules/**", "/api/vehicules/**")
                .build();
    }

    @Bean
    public GroupedOpenApi equipementsGroup() {
        return GroupedOpenApi.builder()
                .group("Equipements")
                .pathsToMatch("/equipements/**", "/api/equipements/**")
                .build();
    }

    @Bean
    public GroupedOpenApi reservationsGroup() {
        return GroupedOpenApi.builder()
                .group("Reservations")
                .pathsToMatch("/reservations/**", "/api/reservations/**")
                .build();
    }

    @Bean
    public GroupedOpenApi maintenancesGroup() {
        return GroupedOpenApi.builder()
                .group("Maintenances")
                .pathsToMatch("/maintenances/**", "/api/maintenances/**")
                .build();
    }
}
