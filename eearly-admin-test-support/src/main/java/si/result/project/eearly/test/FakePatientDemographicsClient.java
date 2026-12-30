package si.result.project.eearly.test;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import si.result.project.eearly.model.gender.GenderType;
import si.result.project.eearly.port.patient.PatientDemographicsClient;

/**
 * Records the demographics that would be sent to the mobile backend.
 */
public class FakePatientDemographicsClient implements PatientDemographicsClient {

    private final List<Demographics> upsertedDemographics = new CopyOnWriteArrayList<>();

    /** One recorded call. */
    public record Demographics(UUID keycloakId, LocalDate dateOfBirth, GenderType gender, String language) {
    }

    @Override
    public void upsertDemographics(final UUID keycloakId, final LocalDate dateOfBirth, final GenderType gender,
                                   final String language) {
        upsertedDemographics.add(new Demographics(keycloakId, dateOfBirth, gender, language));
    }

    public List<Demographics> upsertedDemographics() {
        return List.copyOf(upsertedDemographics);
    }

    /** Forgets all recorded calls. */
    public void reset() {
        upsertedDemographics.clear();
    }
}
