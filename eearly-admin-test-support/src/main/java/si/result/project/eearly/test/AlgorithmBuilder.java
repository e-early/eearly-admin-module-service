package si.result.project.eearly.test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.List;
import si.result.project.eearly.model.algorithm.Algorithm;
import si.result.project.eearly.model.algorithm.AlgorithmCategoryType;
import si.result.project.eearly.model.algorithm.AlgorithmPricingModelType;
import si.result.project.eearly.model.algorithm.AlgorithmStatusType;
import si.result.project.eearly.model.algorithm.command.CreateAlgorithmCommand;
import si.result.project.eearly.model.healthcondition.HealthCondition;
import si.result.project.eearly.model.measurement.Measurement;
import si.result.project.eearly.model.patient.Patient;

/**
 * An active, free algorithm whose endpoints are on an unused local port.
 */
public final class AlgorithmBuilder {

    private String name = "Test Algorithm";
    private String description = "Test algorithm";
    private String algorithmVersion = "1.0.0";
    private AlgorithmCategoryType category = AlgorithmCategoryType.GENERAL;
    private AlgorithmStatusType status = AlgorithmStatusType.ACTIVE;
    private String containerName;
    private String containerVersion;
    private String serviceEndpoint = "http://localhost:1";
    private String runEndpoint = "/run";
    private String cancelEndpoint = "/cancel/{taskId}";
    private String healthCheckEndpoint = "/health";
    private String runnerConfig;
    private String inputSchema;
    private String outputSchema;
    private String author = "Test Author";
    private List<Patient> patients = new ArrayList<>();
    private List<Measurement> measurements = new ArrayList<>();
    private List<HealthCondition> healthConditions = new ArrayList<>();
    private AlgorithmPricingModelType pricingModel = AlgorithmPricingModelType.FREE;
    private BigDecimal costPerExecution = BigDecimal.ZERO;
    private Currency currency = Currency.getInstance("EUR");
    private String billingCode;
    private String licenseType;
    private String authUsername;
    private String authPassword;

    private AlgorithmBuilder() {
    }

    public static AlgorithmBuilder anAlgorithm() {
        return new AlgorithmBuilder();
    }

    public AlgorithmBuilder name(final String value) {
        this.name = value;
        return this;
    }

    public AlgorithmBuilder description(final String value) {
        this.description = value;
        return this;
    }

    public AlgorithmBuilder algorithmVersion(final String value) {
        this.algorithmVersion = value;
        return this;
    }

    public AlgorithmBuilder category(final AlgorithmCategoryType value) {
        this.category = value;
        return this;
    }

    public AlgorithmBuilder status(final AlgorithmStatusType value) {
        this.status = value;
        return this;
    }

    public AlgorithmBuilder containerName(final String value) {
        this.containerName = value;
        return this;
    }

    public AlgorithmBuilder containerVersion(final String value) {
        this.containerVersion = value;
        return this;
    }

    public AlgorithmBuilder serviceEndpoint(final String value) {
        this.serviceEndpoint = value;
        return this;
    }

    public AlgorithmBuilder runEndpoint(final String value) {
        this.runEndpoint = value;
        return this;
    }

    public AlgorithmBuilder cancelEndpoint(final String value) {
        this.cancelEndpoint = value;
        return this;
    }

    public AlgorithmBuilder healthCheckEndpoint(final String value) {
        this.healthCheckEndpoint = value;
        return this;
    }

    public AlgorithmBuilder runnerConfig(final String value) {
        this.runnerConfig = value;
        return this;
    }

    public AlgorithmBuilder inputSchema(final String value) {
        this.inputSchema = value;
        return this;
    }

    public AlgorithmBuilder outputSchema(final String value) {
        this.outputSchema = value;
        return this;
    }

    public AlgorithmBuilder author(final String value) {
        this.author = value;
        return this;
    }

    public AlgorithmBuilder patients(final List<Patient> value) {
        this.patients = value;
        return this;
    }

    public AlgorithmBuilder measurements(final List<Measurement> value) {
        this.measurements = value;
        return this;
    }

    public AlgorithmBuilder healthConditions(final List<HealthCondition> value) {
        this.healthConditions = value;
        return this;
    }

    public AlgorithmBuilder pricingModel(final AlgorithmPricingModelType value) {
        this.pricingModel = value;
        return this;
    }

    public AlgorithmBuilder costPerExecution(final BigDecimal value) {
        this.costPerExecution = value;
        return this;
    }

    public AlgorithmBuilder currency(final Currency value) {
        this.currency = value;
        return this;
    }

    public AlgorithmBuilder billingCode(final String value) {
        this.billingCode = value;
        return this;
    }

    public AlgorithmBuilder licenseType(final String value) {
        this.licenseType = value;
        return this;
    }

    public AlgorithmBuilder authUsername(final String value) {
        this.authUsername = value;
        return this;
    }

    public AlgorithmBuilder authPassword(final String value) {
        this.authPassword = value;
        return this;
    }

    /** The command for the domain service. */
    public CreateAlgorithmCommand command() {
        return new CreateAlgorithmCommand(name, description, algorithmVersion, category, status, containerName, containerVersion, serviceEndpoint, runEndpoint, cancelEndpoint, healthCheckEndpoint, runnerConfig, inputSchema, outputSchema, author, patients, measurements, healthConditions, pricingModel, costPerExecution, currency, billingCode, licenseType, authUsername, authPassword);
    }

    /** A new, unsaved entity, validated by the domain. */
    public Algorithm build() {
        return Algorithm.create(command());
    }
}
