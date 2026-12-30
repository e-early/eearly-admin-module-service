package si.result.project.eearly.test;

import si.result.project.eearly.model.organization.Organization;
import si.result.project.eearly.model.organization.command.CreateOrganizationCommand;

/**
 * An organization with a fake name.
 */
public final class OrganizationBuilder {

    private String name = "Test Organization";

    private OrganizationBuilder() {
    }

    public static OrganizationBuilder anOrganization() {
        return new OrganizationBuilder();
    }

    public OrganizationBuilder name(final String value) {
        this.name = value;
        return this;
    }

    /** The command for the domain service. */
    public CreateOrganizationCommand command() {
        return new CreateOrganizationCommand(name, null);
    }

    /** A new, unsaved entity, validated by the domain. */
    public Organization build() {
        return Organization.create(command());
    }
}
