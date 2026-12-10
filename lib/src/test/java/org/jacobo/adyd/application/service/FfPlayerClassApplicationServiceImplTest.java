package org.jacobo.adyd.application.service;

import org.jacobo.adyd.application.service.helpers.PlayerClassCharacteristicHelper;
import org.jacobo.adyd.application.service.helpers.RaceCharacteristicHelper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest(classes = FfPlayerClassApplicationServiceImplTest.TestConfiguration.class)
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:postgresql://localhost:5433/postgres",
        "spring.datasource.username=postgres",
        "spring.datasource.password=pass4postgres",
        "spring.datasource.driver-class-name=org.postgresql.Driver"
})
class FfPlayerClassApplicationServiceImplTest {

    @Autowired
    private FfPlayerClassApplicationServiceImpl ffPlayerClassApplicationService;

    @Test
    void test_1(){
        ffPlayerClassApplicationService.getPlayerClass(1L);
    }

    @SpringBootConfiguration
    @EnableAutoConfiguration
    @ComponentScan(basePackages = {
            "org.jacobo.adyd.infraestructure.adapter",
            "org.jacobo.adyd.infraestructure.mapper",
            "org.jacobo.adyd.infraestructure.persistence"
    })
    @Import({
            FfPlayerClassApplicationServiceImpl.class,
            PlayerClassServiceImpl.class,
            CharacteristicServiceImpl.class,
            RaceServiceImpl.class,
            RaceCharacteristicServiceImpl.class,
            RaceCharacteristicHelper.class,
            PlayerClassCharacteristicHelper.class
    })
    @EntityScan(basePackages = "org.jacobo.adyd.infraestructure.entities")
    @EnableJpaRepositories(basePackages = "org.jacobo.adyd.infraestructure.persistence")
    @EnableJpaAuditing
    static class TestConfiguration {
    }

}
