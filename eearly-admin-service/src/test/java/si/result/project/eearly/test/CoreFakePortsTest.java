package si.result.project.eearly.test;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.stereotype.Component;
import si.result.project.eearly.port.caretaker.CaretakerClient;
import si.result.project.eearly.port.mobile.MobileKeycloakService;
import si.result.project.eearly.port.mobile.MobileServiceService;
import si.result.project.eearly.port.organization.OrganizationClient;

/** The recording fakes of the test-support library and their configuration. */
class CoreFakePortsTest {

    @Test
    void fakesAreThePortBeansAndRecordCallsUntilReset() {
        try (var context = new AnnotationConfigApplicationContext(CoreFakePortsConfiguration.class)) {
            final var caretaker = CaretakerBuilder.aCaretaker().build();
            final var organization = OrganizationBuilder.anOrganization().build();
            final UUID keycloakId = UUID.randomUUID();

            context.getBean(CaretakerClient.class).upsertCaretaker(caretaker);
            context.getBean(OrganizationClient.class).upsertFacility(organization);
            final String token = context.getBean(MobileKeycloakService.class).getAccessTokenForClient();
            final String link = context.getBean(MobileServiceService.class).issueOnboardingLink(keycloakId);

            assertThat(token).isEqualTo("test");
            assertThat(link).startsWith("https://mobile.example.invalid/");
            final var caretakers = context.getBean(FakeCaretakerClient.class);
            assertThat(caretakers.upsertedCaretakers()).containsExactly(caretaker);
            assertThat(context.getBean(FakeOrganizationClient.class).upsertedFacilities())
                    .containsExactly(organization);
            assertThat(context.getBean(FakeMobileServiceService.class).onboardingLinkRequests())
                    .containsExactly(keycloakId);

            caretakers.reset();
            assertThat(caretakers.upsertedCaretakers()).isEmpty();
        }
    }

    @Test
    void componentScanningDoesNotPickTheConfigurationUp() {
        assertThat(AnnotatedElementUtils.hasAnnotation(CoreFakePortsConfiguration.class, Component.class)).isFalse();
    }
}
