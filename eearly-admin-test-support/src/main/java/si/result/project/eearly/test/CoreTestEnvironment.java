package si.result.project.eearly.test;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.MutablePropertySources;
import org.springframework.core.env.StandardEnvironment;

/**
 * Everything a full core context needs to start in a test, including the {@link CorePostgres} database:
 * {@code @ContextConfiguration(initializers = CoreTestEnvironment.class)}.
 *
 * <p>The settings have the lowest precedence, so test properties, configuration files and environment variables
 * override them. The database connection is the exception: it outranks environment variables and configuration
 * files, so that a developer's {@code DB_URL} can never point the tests at a real database. Test properties and
 * {@code @DynamicPropertySource} still override it. All endpoints are unused local ports.
 */
public class CoreTestEnvironment implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    @Override
    public void initialize(final ConfigurableApplicationContext context) {
        final MutablePropertySources sources = context.getEnvironment().getPropertySources();

        final Map<String, Object> database = new LinkedHashMap<>(CorePostgres.connectionProperties());
        database.put("DB_SERVICE_USER", CorePostgres.container().getUsername());
        database.put("DB_SERVICE_PASS", CorePostgres.container().getPassword());
        database.put("DB_FLYWAY_USER", CorePostgres.container().getUsername());
        database.put("DB_FLYWAY_PASS", CorePostgres.container().getPassword());
        final MapPropertySource connection = new MapPropertySource("eearly-test-database", database);
        if (sources.contains(StandardEnvironment.SYSTEM_ENVIRONMENT_PROPERTY_SOURCE_NAME)) {
            sources.addBefore(StandardEnvironment.SYSTEM_ENVIRONMENT_PROPERTY_SOURCE_NAME, connection);
        } else {
            sources.addLast(connection);
        }

        sources.addLast(new MapPropertySource("eearly-test-environment", settings()));
    }

    private static Map<String, Object> settings() {
        final Map<String, Object> settings = new LinkedHashMap<>();
        settings.put("LOGGING_FILE_PATH", TestLogPathEnvironmentPostProcessor.LOG_FILE);
        settings.put("DB_SCHEMA", "eearly_admin");
        settings.put("DB_AUDIT_SCHEMA", "eearly_admin_audit");
        settings.put("JWK_SET_URI", "http://localhost:1/jwks");
        settings.put("SERVICE_DOMAIN_URL", "http://localhost:9000");
        settings.put("MOBILE_SERVICE_BASE_URL", "http://localhost:1/api/v1");
        settings.put("MOBILE_KEYCLOAK_BASE_URL", "http://localhost:1");
        settings.put("MOBILE_KEYCLOAK_REALM", "test");
        settings.put("MOBILE_KEYCLOAK_ADMIN_CLIENT_SECRET", "test");
        settings.put("GRPC_ADDRESS", "static://localhost:1");
        settings.put("MAIL_HOST", "localhost");
        settings.put("MAIL_PORT", "1");
        settings.put("ALGORITHM_STUCK_SWEEP_ENABLED", "false");
        settings.put("PATIENT_DEMOGRAPHICS_SYNC_ON_STARTUP", "false");
        return settings;
    }
}
