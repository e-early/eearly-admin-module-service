package si.result.project.eearly.test;

import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

/**
 * Gives {@code LOGGING_FILE_PATH}, which the core defaults require, a lowest-precedence value under
 * {@code target/}. Registered in {@code spring.factories}, because logging starts before any
 * {@link CoreTestEnvironment initializer} runs.
 */
public class TestLogPathEnvironmentPostProcessor implements EnvironmentPostProcessor {

    static final String LOG_FILE = "target/test-logs/eearly-admin-test.log";

    @Override
    public void postProcessEnvironment(final ConfigurableEnvironment environment, final SpringApplication application) {
        environment.getPropertySources()
                .addLast(new MapPropertySource("eearly-test-log-path", Map.of("LOGGING_FILE_PATH", LOG_FILE)));
    }
}
