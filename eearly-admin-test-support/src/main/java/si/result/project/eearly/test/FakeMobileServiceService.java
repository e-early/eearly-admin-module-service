package si.result.project.eearly.test;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.web.client.RestTemplate;
import si.result.project.eearly.model.mobile.CreateMobileUserCommand;
import si.result.project.eearly.model.mobile.MobileUser;
import si.result.project.eearly.model.mobile.MobileUserResponse;
import si.result.project.eearly.port.mobile.MobileServiceService;

/**
 * Records user creation and onboarding link requests; the links point nowhere.
 */
public class FakeMobileServiceService extends MobileServiceService {

    private final List<CreateMobileUserCommand> createdUsers = new CopyOnWriteArrayList<>();
    private final List<UUID> onboardingLinkRequests = new CopyOnWriteArrayList<>();

    public FakeMobileServiceService() {
        super(new RestTemplate(), new FakeMobileKeycloakService());
    }

    @Override
    public MobileUserResponse createUser(final CreateMobileUserCommand command, final String authToken) {
        createdUsers.add(command);
        return new MobileUserResponse(new MobileUser(UUID.randomUUID().toString(), command.firstName(),
                command.lastName(), command.email(), command.email()), link());
    }

    @Override
    public String issueOnboardingLink(final UUID keycloakUserId) {
        onboardingLinkRequests.add(keycloakUserId);
        return link();
    }

    private static String link() {
        return "https://mobile.example.invalid/onboarding/" + UUID.randomUUID();
    }

    public List<CreateMobileUserCommand> createdUsers() {
        return List.copyOf(createdUsers);
    }

    public List<UUID> onboardingLinkRequests() {
        return List.copyOf(onboardingLinkRequests);
    }

    /** Forgets all recorded calls. */
    public void reset() {
        createdUsers.clear();
        onboardingLinkRequests.clear();
    }
}
