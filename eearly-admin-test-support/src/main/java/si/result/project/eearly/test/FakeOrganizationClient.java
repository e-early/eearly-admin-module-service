package si.result.project.eearly.test;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import si.result.project.eearly.model.organization.Organization;
import si.result.project.eearly.port.organization.OrganizationClient;

/**
 * Records the organizations that would be synced to the mobile backend.
 */
public class FakeOrganizationClient implements OrganizationClient {

    private final List<Organization> upsertedFacilities = new CopyOnWriteArrayList<>();

    @Override
    public void upsertFacility(final Organization organization) {
        upsertedFacilities.add(organization);
    }

    public List<Organization> upsertedFacilities() {
        return List.copyOf(upsertedFacilities);
    }

    /** Forgets all recorded calls. */
    public void reset() {
        upsertedFacilities.clear();
    }
}
