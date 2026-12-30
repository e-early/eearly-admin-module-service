package si.result.project.eearly.test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import si.result.project.eearly.model.algorithm.Algorithm;
import si.result.project.eearly.model.caretaker.Caretaker;
import si.result.project.eearly.model.gender.GenderType;
import si.result.project.eearly.model.healthcondition.HealthCondition;
import si.result.project.eearly.model.measurement.Measurement;
import si.result.project.eearly.model.patient.Patient;
import si.result.project.eearly.model.patient.PatientLanguage;
import si.result.project.eearly.model.patient.command.CreatePatientCommand;

/**
 * A patient with fake demographics and no relations.
 */
public final class PatientBuilder {

    private String firstName = "Test";
    private String lastName = "Patient";
    private LocalDate dateOfBirth = LocalDate.of(2000, 1, 1);
    private GenderType gender = GenderType.OTHER;
    private String healthInsuranceId = "TEST-" + UUID.randomUUID().toString().substring(0, 8);
    private String street = "Test Street 1";
    private String city = "Test City";
    private String state = "Test State";
    private Integer zip = 1000;
    private String country = "Test Country";
    private String email = "patient-" + UUID.randomUUID().toString().substring(0, 8) + "@example.org";
    private String phoneNumber = "000000000";
    private String language = PatientLanguage.DEFAULT;
    private List<Caretaker> caretakers = new ArrayList<>();
    private List<Measurement> measurements = new ArrayList<>();
    private List<HealthCondition> healthConditions = new ArrayList<>();
    private List<Algorithm> algorithms = new ArrayList<>();

    private PatientBuilder() {
    }

    public static PatientBuilder aPatient() {
        return new PatientBuilder();
    }

    public PatientBuilder firstName(final String value) {
        this.firstName = value;
        return this;
    }

    public PatientBuilder lastName(final String value) {
        this.lastName = value;
        return this;
    }

    public PatientBuilder dateOfBirth(final LocalDate value) {
        this.dateOfBirth = value;
        return this;
    }

    public PatientBuilder gender(final GenderType value) {
        this.gender = value;
        return this;
    }

    public PatientBuilder healthInsuranceId(final String value) {
        this.healthInsuranceId = value;
        return this;
    }

    public PatientBuilder street(final String value) {
        this.street = value;
        return this;
    }

    public PatientBuilder city(final String value) {
        this.city = value;
        return this;
    }

    public PatientBuilder state(final String value) {
        this.state = value;
        return this;
    }

    public PatientBuilder zip(final Integer value) {
        this.zip = value;
        return this;
    }

    public PatientBuilder country(final String value) {
        this.country = value;
        return this;
    }

    public PatientBuilder email(final String value) {
        this.email = value;
        return this;
    }

    public PatientBuilder phoneNumber(final String value) {
        this.phoneNumber = value;
        return this;
    }

    public PatientBuilder language(final String value) {
        this.language = value;
        return this;
    }

    public PatientBuilder caretakers(final List<Caretaker> value) {
        this.caretakers = value;
        return this;
    }

    public PatientBuilder measurements(final List<Measurement> value) {
        this.measurements = value;
        return this;
    }

    public PatientBuilder healthConditions(final List<HealthCondition> value) {
        this.healthConditions = value;
        return this;
    }

    public PatientBuilder algorithms(final List<Algorithm> value) {
        this.algorithms = value;
        return this;
    }

    /** The command for the domain service. */
    public CreatePatientCommand command() {
        return new CreatePatientCommand(firstName, lastName, dateOfBirth, gender, healthInsuranceId, street, city, state, zip, country, email, phoneNumber, language, caretakers, measurements, healthConditions, algorithms);
    }

    /** A new, unsaved entity, validated by the domain. */
    public Patient build() {
        return Patient.create(command());
    }
}
