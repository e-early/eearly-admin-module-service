package si.result.project.eearly;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.test.context.ContextConfiguration;
import si.result.project.eearly.config.async.AsyncConfig;
import si.result.project.eearly.config.scheduling.SchedulingConfig;
import si.result.project.eearly.test.CoreTestEnvironment;

/**
 * The full context starts from the application class, with the core defaults of the library and the application's
 * own application.yaml, against a migrated PostgreSQL database.
 */
@SpringBootTest(classes = EEarlyAdminApplication.class, webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@ContextConfiguration(initializers = CoreTestEnvironment.class)
class EEarlyAdminApplicationIntegrationTest {

    @Autowired
    private ApplicationContext context;

    @Autowired
    private Environment environment;

    @Test
    void contextStarts_withTheLibraryConfigurationAndCoreDefaults() {
        assertThat(context.getBeansOfType(AsyncConfig.class)).hasSize(1);
        assertThat(context.getBeansOfType(SchedulingConfig.class)).hasSize(1);
        // from the application's own application.yaml
        assertThat(environment.getProperty("spring.application.name")).isEqualTo("eearly-admin-service");
        // only in the core defaults
        assertThat(environment.getProperty("server.port")).isEqualTo("9000");
        assertThat(environment.getProperty("spring.jpa.open-in-view")).isEqualTo("false");
    }
}
