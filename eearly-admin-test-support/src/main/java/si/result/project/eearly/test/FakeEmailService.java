package si.result.project.eearly.test;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import si.result.project.eearly.model.email.command.SendQRCodeEmailCommand;
import si.result.project.eearly.port.email.EmailService;

/**
 * Records the e-mails that would be sent.
 */
public class FakeEmailService extends EmailService {

    private final List<SendQRCodeEmailCommand> sentQrCodeEmails = new CopyOnWriteArrayList<>();

    public FakeEmailService() {
        super(null, null, null, null);
    }

    @Override
    public void sendQRCodeToPatient(final SendQRCodeEmailCommand command) {
        sentQrCodeEmails.add(command);
    }

    public List<SendQRCodeEmailCommand> sentQrCodeEmails() {
        return List.copyOf(sentQrCodeEmails);
    }

    /** Forgets all recorded calls. */
    public void reset() {
        sentQrCodeEmails.clear();
    }
}
