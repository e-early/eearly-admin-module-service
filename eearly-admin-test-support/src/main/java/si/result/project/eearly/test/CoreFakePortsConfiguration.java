package si.result.project.eearly.test;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

/**
 * Replaces every core port that talks to another system with a recording fake, as the {@code @Primary} bean:
 * {@code @Import(CoreFakePortsConfiguration.class)}. Autowire a fake by its class to read its calls, and reset it
 * between tests, as cached contexts keep the recordings.
 *
 * <p>Deliberately without {@code @TestConfiguration} or any other stereotype: the core application scans
 * {@code si.result} with its own {@code @ComponentScan}, which would pick the class up and replace the ports in every
 * test without being asked. {@code @Import} is enough to register its beans.
 */
public class CoreFakePortsConfiguration {

    @Bean
    @Primary
    public FakeOrganizationClient fakeOrganizationClient() {
        return new FakeOrganizationClient();
    }

    @Bean
    @Primary
    public FakeCaretakerClient fakeCaretakerClient() {
        return new FakeCaretakerClient();
    }

    @Bean
    @Primary
    public FakePatientDemographicsClient fakePatientDemographicsClient() {
        return new FakePatientDemographicsClient();
    }

    @Bean
    @Primary
    public FakePatientMeasurementClient fakePatientMeasurementClient() {
        return new FakePatientMeasurementClient();
    }

    @Bean
    @Primary
    public FakeBiometricMeasurementSource fakeBiometricMeasurementSource() {
        return new FakeBiometricMeasurementSource();
    }

    @Bean
    @Primary
    public FakeAlgorithmContainerService fakeAlgorithmContainerService() {
        return new FakeAlgorithmContainerService();
    }

    @Bean
    @Primary
    public FakeSseNotificationPublisher fakeSseNotificationPublisher() {
        return new FakeSseNotificationPublisher();
    }

    @Bean
    @Primary
    public FakeMobileKeycloakService fakeMobileKeycloakService() {
        return new FakeMobileKeycloakService();
    }

    @Bean
    @Primary
    public FakeMobileServiceService fakeMobileServiceService() {
        return new FakeMobileServiceService();
    }

    @Bean
    @Primary
    public FakeEmailService fakeEmailService() {
        return new FakeEmailService();
    }
}
