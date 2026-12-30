package si.result.project.eearly.test;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import si.result.project.eearly.model.biometric.enumeration.BiometricMeasurementType;
import si.result.project.eearly.model.patient.measurement.PatientMeasurementRow;
import si.result.project.eearly.port.biometric.BiometricMeasurementSource;

/**
 * Records biometric measurement queries and answers that there are no measurements.
 */
public class FakeBiometricMeasurementSource implements BiometricMeasurementSource {

    private final List<UUID> queriedPatients = new CopyOnWriteArrayList<>();

    @Override
    public List<PatientMeasurementRow> getMeasurements(final UUID patientKeycloakId,
                                                       final List<BiometricMeasurementType> measurementTypes,
                                                       final String startDate, final String endDate) {
        queriedPatients.add(patientKeycloakId);
        return List.of();
    }

    public List<UUID> queriedPatients() {
        return List.copyOf(queriedPatients);
    }

    /** Forgets all recorded calls. */
    public void reset() {
        queriedPatients.clear();
    }
}
