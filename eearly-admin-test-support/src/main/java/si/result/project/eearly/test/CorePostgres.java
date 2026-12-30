package si.result.project.eearly.test;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * One PostgreSQL container per JVM for all tests, started on first use and removed by Testcontainers when the JVM
 * ends. Test classes share its database, so a test must not assume that it is empty: delete or create what you need.
 *
 * <p>Flyway applies the core migrations from the classpath when the context starts. With the core defaults the
 * location is {@code spring.flyway.locations}, {@code classpath:db/migration} unless {@code DB_FLYWAY_MIGRATION_PATHS}
 * says otherwise. Add-on modules will add their own locations (planned, P2.12).
 *
 * <p>The image is {@value #DEFAULT_IMAGE}; set the system property {@value #IMAGE_PROPERTY} to use another one.
 */
public final class CorePostgres {

    /** System property that overrides the container image. */
    public static final String IMAGE_PROPERTY = "eearly.test.postgres-image";

    /** The image used when {@value #IMAGE_PROPERTY} is not set. */
    public static final String DEFAULT_IMAGE = "postgres:16-alpine";

    private static PostgreSQLContainer<?> container;

    private CorePostgres() {
    }

    /** The shared, running container. Do not stop it. */
    public static synchronized PostgreSQLContainer<?> container() {
        if (container == null) {
            final PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>(DockerImageName
                    .parse(System.getProperty(IMAGE_PROPERTY, DEFAULT_IMAGE))
                    .asCompatibleSubstituteFor("postgres"));
            // Spring caches test contexts, each with its own connection pool, all on this one server.
            postgres.setCommand("postgres", "-c", "fsync=off", "-c", "max_connections=300");
            postgres.start();
            container = postgres;
        }
        return container;
    }

    /**
     * Registers the connection of the shared container ({@code DB_URL}, data source and Flyway), for use in a
     * {@code @DynamicPropertySource} method.
     */
    public static void registerProperties(final DynamicPropertyRegistry registry) {
        connectionProperties().forEach((name, value) -> registry.add(name, () -> value));
    }

    static Map<String, String> connectionProperties() {
        final PostgreSQLContainer<?> postgres = container();
        final Map<String, String> properties = new LinkedHashMap<>();
        properties.put("DB_URL", postgres.getJdbcUrl());
        properties.put("spring.datasource.url", postgres.getJdbcUrl());
        properties.put("spring.datasource.username", postgres.getUsername());
        properties.put("spring.datasource.password", postgres.getPassword());
        properties.put("spring.flyway.url", postgres.getJdbcUrl());
        properties.put("spring.flyway.user", postgres.getUsername());
        properties.put("spring.flyway.password", postgres.getPassword());
        return properties;
    }
}
