package si.result.project.eearly.test;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.web.client.RestTemplate;
import si.result.project.eearly.port.mobile.MobileKeycloakService;

/**
 * Hands out a fixed fake token for the mobile backend instead of asking its Keycloak.
 */
public class FakeMobileKeycloakService extends MobileKeycloakService {

    private final List<String> issuedTokens = new CopyOnWriteArrayList<>();

    public FakeMobileKeycloakService() {
        super(new RestTemplate());
    }

    @Override
    public String getAccessTokenForClient() {
        issuedTokens.add("test");
        return "test";
    }

    public List<String> issuedTokens() {
        return List.copyOf(issuedTokens);
    }

    /** Forgets all recorded calls. */
    public void reset() {
        issuedTokens.clear();
    }
}
