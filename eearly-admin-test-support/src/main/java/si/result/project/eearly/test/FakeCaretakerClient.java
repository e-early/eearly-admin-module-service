package si.result.project.eearly.test;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import si.result.project.eearly.model.caretaker.Caretaker;
import si.result.project.eearly.port.caretaker.CaretakerClient;

/**
 * Records the caretakers that would be synced to the mobile backend.
 */
public class FakeCaretakerClient implements CaretakerClient {

    private final List<Caretaker> upsertedCaretakers = new CopyOnWriteArrayList<>();

    @Override
    public void upsertCaretaker(final Caretaker caretaker) {
        upsertedCaretakers.add(caretaker);
    }

    public List<Caretaker> upsertedCaretakers() {
        return List.copyOf(upsertedCaretakers);
    }

    /** Forgets all recorded calls. */
    public void reset() {
        upsertedCaretakers.clear();
    }
}
