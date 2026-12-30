package si.result.project.eearly.test;

import si.result.project.eearly.model.department.Department;
import si.result.project.eearly.model.department.command.CreateDepartmentCommand;
import si.result.project.eearly.model.organization.Organization;

/**
 * A department. The default organization is unsaved; pass a saved one before saving the department.
 */
public final class DepartmentBuilder {

    private String name = "Test Department";
    private Organization organization = OrganizationBuilder.anOrganization().build();

    private DepartmentBuilder() {
    }

    public static DepartmentBuilder aDepartment() {
        return new DepartmentBuilder();
    }

    public DepartmentBuilder name(final String value) {
        this.name = value;
        return this;
    }

    public DepartmentBuilder organization(final Organization value) {
        this.organization = value;
        return this;
    }

    /** The command for the domain service. */
    public CreateDepartmentCommand command() {
        return new CreateDepartmentCommand(name, organization);
    }

    /** A new, unsaved entity, validated by the domain. */
    public Department build() {
        return Department.create(command());
    }
}
