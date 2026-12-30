package si.result.project.eearly.test;

import java.util.UUID;
import si.result.project.eearly.model.caretaker.Caretaker;
import si.result.project.eearly.model.caretaker.command.CreateCaretakerCommand;
import si.result.project.eearly.model.department.Department;
import si.result.project.eearly.model.organization.Organization;

/**
 * A caretaker with fake contact data. The default department is unsaved; pass a saved one before saving.
 */
public final class CaretakerBuilder {

    private UUID keycloakId = UUID.randomUUID();
    private String firstName = "Test";
    private String lastName = "Caretaker";
    private String email = "caretaker-" + UUID.randomUUID().toString().substring(0, 8) + "@example.org";
    private String language = "sl";
    private Organization organization;
    private Department department = DepartmentBuilder.aDepartment().build();

    private CaretakerBuilder() {
    }

    public static CaretakerBuilder aCaretaker() {
        return new CaretakerBuilder();
    }

    public CaretakerBuilder keycloakId(final UUID value) {
        this.keycloakId = value;
        return this;
    }

    public CaretakerBuilder firstName(final String value) {
        this.firstName = value;
        return this;
    }

    public CaretakerBuilder lastName(final String value) {
        this.lastName = value;
        return this;
    }

    public CaretakerBuilder email(final String value) {
        this.email = value;
        return this;
    }

    public CaretakerBuilder language(final String value) {
        this.language = value;
        return this;
    }

    public CaretakerBuilder department(final Department value) {
        this.department = value;
        return this;
    }

    /** Only needed to differ from the department's organization, which is the default. */
    public CaretakerBuilder organization(final Organization value) {
        this.organization = value;
        return this;
    }

    /** The command for the domain service. */
    public CreateCaretakerCommand command() {
        return new CreateCaretakerCommand(keycloakId, firstName, lastName, email, language,
                organization != null ? organization : department.getOrganization(), department);
    }

    /** A new, unsaved entity, validated by the domain. */
    public Caretaker build() {
        return Caretaker.create(command());
    }
}
