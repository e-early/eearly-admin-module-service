package si.result.project.eearly.test;

import java.util.ArrayList;
import java.util.List;
import si.result.project.eearly.model.algorithm.Algorithm;
import si.result.project.eearly.model.analysis.Analysis;
import si.result.project.eearly.model.analysis.AnalysisSelection;
import si.result.project.eearly.model.analysis.AnalysisState;
import si.result.project.eearly.model.analysis.AnalysisTriggerType;
import si.result.project.eearly.model.analysis.FeedbackState;
import si.result.project.eearly.model.analysis.command.CreateAnalysisCommand;
import si.result.project.eearly.model.patient.Patient;

/**
 * A manually ordered analysis. The default patient and algorithm are unsaved; pass saved ones before saving.
 */
public final class AnalysisBuilder {

    private String name = "Test Analysis";
    private AnalysisState state = AnalysisState.ORDERED;
    private FeedbackState feedback = FeedbackState.NONE;
    private Boolean detected = false;
    private Patient patient = PatientBuilder.aPatient().build();
    private Algorithm algorithm = AlgorithmBuilder.anAlgorithm().build();
    private List<AnalysisSelection> inputParameters = new ArrayList<>();
    private String chartDisplayOptions;
    private AnalysisTriggerType triggerType = AnalysisTriggerType.MANUAL;

    private AnalysisBuilder() {
    }

    public static AnalysisBuilder anAnalysis() {
        return new AnalysisBuilder();
    }

    public AnalysisBuilder name(final String value) {
        this.name = value;
        return this;
    }

    public AnalysisBuilder state(final AnalysisState value) {
        this.state = value;
        return this;
    }

    public AnalysisBuilder feedback(final FeedbackState value) {
        this.feedback = value;
        return this;
    }

    public AnalysisBuilder detected(final Boolean value) {
        this.detected = value;
        return this;
    }

    public AnalysisBuilder patient(final Patient value) {
        this.patient = value;
        return this;
    }

    public AnalysisBuilder algorithm(final Algorithm value) {
        this.algorithm = value;
        return this;
    }

    public AnalysisBuilder inputParameters(final List<AnalysisSelection> value) {
        this.inputParameters = value;
        return this;
    }

    public AnalysisBuilder chartDisplayOptions(final String value) {
        this.chartDisplayOptions = value;
        return this;
    }

    public AnalysisBuilder triggerType(final AnalysisTriggerType value) {
        this.triggerType = value;
        return this;
    }

    /** The command for the domain service. */
    public CreateAnalysisCommand command() {
        return new CreateAnalysisCommand(name, state, feedback, detected, patient, algorithm, inputParameters, chartDisplayOptions, triggerType);
    }

    /** A new, unsaved entity, validated by the domain. */
    public Analysis build() {
        return Analysis.create(command());
    }
}
