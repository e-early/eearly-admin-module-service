package si.result.project.eearly.test;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import si.result.project.eearly.model.algorithmexecution.AlgorithmExecution;
import si.result.project.eearly.port.container.AlgorithmContainerService;

/**
 * Records algorithm calls; nothing is sent and no result ever arrives.
 */
public class FakeAlgorithmContainerService implements AlgorithmContainerService {

    private final List<AlgorithmExecution> runs = new CopyOnWriteArrayList<>();
    private final List<AlgorithmExecution> cancellations = new CopyOnWriteArrayList<>();
    private final List<AlgorithmExecution> healthChecks = new CopyOnWriteArrayList<>();

    @Override
    public void run(final AlgorithmExecution algorithmExecution) {
        runs.add(algorithmExecution);
    }

    @Override
    public void cancel(final AlgorithmExecution algorithmExecution) {
        cancellations.add(algorithmExecution);
    }

    @Override
    public void healthCheck(final AlgorithmExecution algorithmExecution) {
        healthChecks.add(algorithmExecution);
    }

    public List<AlgorithmExecution> runs() {
        return List.copyOf(runs);
    }

    public List<AlgorithmExecution> cancellations() {
        return List.copyOf(cancellations);
    }

    public List<AlgorithmExecution> healthChecks() {
        return List.copyOf(healthChecks);
    }

    /** Forgets all recorded calls. */
    public void reset() {
        runs.clear();
        cancellations.clear();
        healthChecks.clear();
    }
}
