package si.result.project.eearly.test;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.data.domain.Pageable;
import si.result.project.eearly.model.measurement.Measurement;
import si.result.project.eearly.model.patient.measurement.PatientMeasurementPage;
import si.result.project.eearly.model.patient.measurement.PatientMeasurementRow;
import si.result.project.eearly.port.patient.PatientMeasurementClient;

/**
 * Records measurement queries and answers that there are no measurements.
 */
public class FakePatientMeasurementClient implements PatientMeasurementClient {

    private final List<UUID> queriedPatients = new CopyOnWriteArrayList<>();

    @Override
    public List<PatientMeasurementRow> getMeasurements(final UUID patientKeycloakId,
                                                       final List<Measurement> measurements) {
        queriedPatients.add(patientKeycloakId);
        return List.of();
    }

    @Override
    public PatientMeasurementPage getMeasurements(final UUID patientKeycloakId, final List<Measurement> measurements,
                                                  final Pageable pageable) {
        queriedPatients.add(patientKeycloakId);
        return new PatientMeasurementPage(List.of(), pageable.isPaged() ? pageable.getPageNumber() : 0,
                pageable.isPaged() ? pageable.getPageSize() : 0, 0, 0);
    }

    @Override
    public PatientMeasurementPage getMeasurements(final UUID patientKeycloakId, final List<Measurement> measurements,
                                                  final Pageable pageable, final String startDate,
                                                  final String endDate) {
        return getMeasurements(patientKeycloakId, measurements, pageable);
    }

    public List<UUID> queriedPatients() {
        return List.copyOf(queriedPatients);
    }

    /** Forgets all recorded calls. */
    public void reset() {
        queriedPatients.clear();
    }
}
