package si.result.project.eearly;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import si.result.project.eearly.port.algorithm.AlgorithmService;
import si.result.project.eearly.port.analysis.AnalysisService;
import si.result.project.eearly.port.caretaker.CaretakerService;
import si.result.project.eearly.port.department.DepartmentService;
import si.result.project.eearly.port.organization.OrganizationService;
import si.result.project.eearly.port.patient.PatientService;
import si.result.project.eearly.test.AlgorithmBuilder;
import si.result.project.eearly.test.AnalysisBuilder;
import si.result.project.eearly.test.CaretakerBuilder;
import si.result.project.eearly.test.CoreFakePortsConfiguration;
import si.result.project.eearly.test.CoreJwts;
import si.result.project.eearly.test.CoreTestEnvironment;
import si.result.project.eearly.test.DepartmentBuilder;
import si.result.project.eearly.test.FakeCaretakerClient;
import si.result.project.eearly.test.FakeOrganizationClient;
import si.result.project.eearly.test.OrganizationBuilder;
import si.result.project.eearly.test.PatientBuilder;

/** The test-support library used as an add-on module uses it, on the full application context. */
@SpringBootTest(classes = EEarlyAdminApplication.class)
@AutoConfigureMockMvc
@ContextConfiguration(initializers = CoreTestEnvironment.class)
@Import(CoreFakePortsConfiguration.class)
class TestSupportIntegrationTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private FakeOrganizationClient organizationClient;

    @Autowired
    private FakeCaretakerClient caretakerClient;

    @Autowired
    private OrganizationService organizations;

    @Autowired
    private DepartmentService departments;

    @Autowired
    private CaretakerService caretakers;

    @Autowired
    private PatientService patients;

    @Autowired
    private AlgorithmService algorithms;

    @Autowired
    private AnalysisService analyses;

    @BeforeEach
    void reset() {
        organizationClient.reset();
        caretakerClient.reset();
    }

    @Test
    void administratorCreatesAnOrganization() throws Exception {
        mvc.perform(post("/api/v1/organizations").with(CoreJwts.administrator())
                        .contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Test Organization\"}"))
                .andExpect(status().isCreated());

        assertThat(organizationClient.upsertedFacilities()).hasSize(1);
    }

    @Test
    void builderCommandsAreStoredByTheDomainServices() {
        final var organization = organizations.create(OrganizationBuilder.anOrganization().command());
        final var department = departments.create(
                DepartmentBuilder.aDepartment().organization(organization).command());
        final var caretaker = caretakers.create(CaretakerBuilder.aCaretaker().department(department).command());
        final var patient = patients.create(PatientBuilder.aPatient().command());
        final var algorithm = algorithms.create(AlgorithmBuilder.anAlgorithm().command());
        final var analysis = analyses.create(
                AnalysisBuilder.anAnalysis().patient(patient).algorithm(algorithm).command());

        assertThat(analysis.getId()).isNotNull();
        assertThat(caretakerClient.upsertedCaretakers()).containsExactly(caretaker);
    }
}
