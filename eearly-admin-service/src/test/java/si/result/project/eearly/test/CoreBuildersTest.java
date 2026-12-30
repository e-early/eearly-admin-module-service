package si.result.project.eearly.test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import si.result.spring.boot.bricks.exception.DomainException;

/** The builders of the test-support library produce objects that pass the domain validation. */
class CoreBuildersTest {

    @Test
    void defaultsAreValid() {
        assertThat(OrganizationBuilder.anOrganization().build().getName()).isEqualTo("Test Organization");
        assertThat(DepartmentBuilder.aDepartment().build().getOrganization()).isNotNull();
        assertThat(CaretakerBuilder.aCaretaker().build().getOrganization()).isNotNull();
        assertThat(PatientBuilder.aPatient().build().getLastName()).isEqualTo("Patient");
        assertThat(AlgorithmBuilder.anAlgorithm().build().getExecutionUrl()).isEqualTo("http://localhost:1/run");
        assertThat(AnalysisBuilder.anAnalysis().build().getPatient()).isNotNull();
    }

    @Test
    void setValuesReachTheEntityAndTheDomainStillValidates() {
        final var department = DepartmentBuilder.aDepartment().name("Test Ward").build();

        final var caretaker = CaretakerBuilder.aCaretaker().department(department).build();

        assertThat(caretaker.getDepartment()).isSameAs(department);
        assertThat(caretaker.getOrganization()).isSameAs(department.getOrganization());
        assertThatThrownBy(() -> PatientBuilder.aPatient().firstName(null).build())
                .isInstanceOf(DomainException.class);
    }
}
