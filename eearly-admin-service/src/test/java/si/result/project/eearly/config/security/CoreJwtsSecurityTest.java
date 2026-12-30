package si.result.project.eearly.config.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import si.result.project.eearly.auth.AdminRoles;
import si.result.project.eearly.dto.organization.OrganizationUpsertDTO;
import si.result.project.eearly.facade.organization.OrganizationServiceFacade;
import si.result.project.eearly.resource.organization.OrganizationController;
import si.result.project.eearly.test.CoreJwts;

/** The {@link CoreJwts} tokens of the test-support library against the real security filter chain. */
@WebMvcTest(OrganizationController.class)
@ContextConfiguration(classes = {SecurityConfig.class, OrganizationController.class})
@Import({si.result.spring.boot.bricks.advice.ErrorResponseHandler.class, SpringDataWebAutoConfiguration.class})
@TestPropertySource(properties = {
        "spring.config.name=core-jwts-security-test",
        // The first test context of a JVM initialises logging for all later ones (the log format
        // characterization test reads service.name), so name the application as the service does.
        "spring.application.name=eearly-admin-service",
        "spring.security.cors.allowed-origins=*",
        "spring.security.cors.allowed-methods=GET,POST,PUT,DELETE,OPTIONS",
        "admin.keycloak.ui-client-id=eearly-admin-ui"
})
class CoreJwtsSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtDecoder jwtDecoder;

    @MockitoBean
    private OrganizationServiceFacade facade;

    private static MockHttpServletRequestBuilder create() {
        return post("/api/v1/organizations").contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Test Organization\"}");
    }

    private MockHttpServletRequestBuilder createWithBearer(final CoreJwts.CoreJwt token) {
        final Jwt jwt = token.jwt();
        when(jwtDecoder.decode(jwt.getTokenValue())).thenReturn(jwt);
        return create().header("Authorization", "Bearer " + jwt.getTokenValue());
    }

    @Test
    void administratorIsAllowed() throws Exception {
        when(facade.create(any()))
                .thenReturn(new OrganizationUpsertDTO(UUID.randomUUID(), "Test Organization", null, null));

        mockMvc.perform(create().with(CoreJwts.administrator())).andExpect(status().isCreated());
        mockMvc.perform(createWithBearer(CoreJwts.administrator())).andExpect(status().isCreated());
    }

    @Test
    void otherTokensAreForbidden() throws Exception {
        for (CoreJwts.CoreJwt token : List.of(CoreJwts.caretaker(UUID.randomUUID()), CoreJwts.mobileService())) {
            mockMvc.perform(create().with(token)).andExpect(status().isForbidden());
            mockMvc.perform(createWithBearer(token)).andExpect(status().isForbidden());
        }
        // an Administrator role of another client
        mockMvc.perform(createWithBearer(CoreJwts.administrator().forClient("other-client")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(facade);
    }

    @Test
    void authoritiesAreThoseOfTheServiceConverter() {
        final CoreJwts.CoreJwt token = CoreJwts.withClientRoles("subject-1", "First", "Second");
        final var expected = SecurityConfig.jwtConverter(CoreJwts.DEFAULT_UI_CLIENT_ID).convert(token.jwt());

        assertThat(token.authentication().getName()).isEqualTo(expected.getName()).isEqualTo("subject-1");
        assertThat(token.authentication().getAuthorities()).extracting(GrantedAuthority::getAuthority)
                .containsExactlyInAnyOrderElementsOf(
                        expected.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList())
                .containsExactlyInAnyOrder("ROLE_First", "ROLE_Second");
    }

    @Test
    void roleNamesAreTheCoreRoleNames() {
        assertThat(CoreJwts.ADMINISTRATOR).isEqualTo(AdminRoles.ADMINISTRATOR);
        assertThat(CoreJwts.MOBILE_SERVICE).isEqualTo(AdminRoles.MOBILE_SERVICE);
    }
}
