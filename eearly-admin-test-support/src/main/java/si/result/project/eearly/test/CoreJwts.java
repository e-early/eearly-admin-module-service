package si.result.project.eearly.test;

import com.nimbusds.jose.util.JSONObjectUtils;
import com.nimbusds.jwt.JWTClaimsSet;
import java.text.ParseException;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.request.RequestPostProcessor;
import si.result.spring.boot.bricks.auth.jwt.JwtConverter;

/**
 * Tokens as the core's security configuration reads them: client roles in
 * {@code resource_access.<admin.keycloak.ui-client-id>.roles}, the principal from {@code sub}, authorities with the
 * {@code ROLE_} prefix. Use one directly in MockMvc: {@code mvc.perform(get(url).with(CoreJwts.administrator()))}.
 */
public final class CoreJwts {

    /** The core's default {@code admin.keycloak.ui-client-id}. */
    public static final String DEFAULT_UI_CLIENT_ID = "eearly-admin-ui";

    /** Client role of administrators; same value as {@code AdminRoles.ADMINISTRATOR}. */
    public static final String ADMINISTRATOR = "Administrator";

    /** Client role of the mobile backend; same value as {@code AdminRoles.MOBILE_SERVICE}. */
    public static final String MOBILE_SERVICE = "MobileService";

    private CoreJwts() {
    }

    /** An administrator with a random subject. */
    public static CoreJwt administrator() {
        return withClientRoles(UUID.randomUUID().toString(), ADMINISTRATOR);
    }

    /** A caretaker: authenticated, identified by the Keycloak id, without any role. */
    public static CoreJwt caretaker(final UUID keycloakId) {
        return withClientRoles(keycloakId.toString());
    }

    /** The mobile backend's service account. */
    public static CoreJwt mobileService() {
        return withClientRoles("service-account-mobile", MOBILE_SERVICE);
    }

    /** A token with the given subject and client roles. */
    public static CoreJwt withClientRoles(final String subject, final String... roles) {
        return new CoreJwt(subject, List.of(roles), DEFAULT_UI_CLIENT_ID);
    }

    /** One test token; immutable. */
    public static final class CoreJwt implements RequestPostProcessor {

        private final String subject;
        private final List<String> roles;
        private final String uiClientId;

        private CoreJwt(final String subject, final List<String> roles, final String uiClientId) {
            this.subject = subject;
            this.roles = roles;
            this.uiClientId = uiClientId;
        }

        /** The same token for an application whose {@code admin.keycloak.ui-client-id} is not the default. */
        public CoreJwt forClient(final String clientId) {
            return new CoreJwt(subject, roles, clientId);
        }

        /** The decoded token, e.g. to return from a mocked {@code JwtDecoder}. */
        public Jwt jwt() {
            final String json = JSONObjectUtils.toJSONString(Map.of(
                    "sub", subject,
                    "resource_access", Map.of(uiClientId, Map.of("roles", roles))));
            try {
                // Parsed, not built from Java maps: JwtConverter only reads the map type that Nimbus produces.
                final Map<String, Object> claims = JWTClaimsSet.parse(json).getClaims();
                return Jwt.withTokenValue("test-token-" + subject)
                        .header("alg", "none")
                        .issuedAt(Instant.now())
                        .expiresAt(Instant.now().plusSeconds(3600))
                        .claims(all -> all.putAll(claims))
                        .build();
            } catch (ParseException e) {
                throw new IllegalStateException("Cannot build the test token", e);
            }
        }

        /** The authentication the core's converter makes of {@link #jwt()}. */
        public AbstractAuthenticationToken authentication() {
            return new JwtConverter("sub", "resource_access." + uiClientId + ".roles", "ROLE_").convert(jwt());
        }

        @Override
        public MockHttpServletRequest postProcessRequest(final MockHttpServletRequest request) {
            return SecurityMockMvcRequestPostProcessors.authentication(authentication()).postProcessRequest(request);
        }
    }
}
