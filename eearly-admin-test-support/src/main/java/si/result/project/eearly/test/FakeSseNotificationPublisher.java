package si.result.project.eearly.test;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import si.result.project.eearly.model.notification.Notification;
import si.result.project.eearly.port.notification.SseNotificationPublisher;

/**
 * Records the notifications that would be pushed to connected clients.
 */
public class FakeSseNotificationPublisher implements SseNotificationPublisher {

    private final List<Notification> broadcasts = new CopyOnWriteArrayList<>();

    @Override
    public void broadcast(final Notification notification) {
        broadcasts.add(notification);
    }

    public List<Notification> broadcasts() {
        return List.copyOf(broadcasts);
    }

    /** Forgets all recorded calls. */
    public void reset() {
        broadcasts.clear();
    }
}
