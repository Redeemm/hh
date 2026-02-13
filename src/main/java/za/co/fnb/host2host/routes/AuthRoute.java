package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import za.co.fnb.camp.security.dto.auth.Authentication2FARequest;
import za.co.fnb.camp.security.dto.auth.Authentication2FAResponse;
import za.co.fnb.camp.security.dto.auth.AuthenticationRequest;
import za.co.fnb.camp.security.dto.auth.AuthenticationResponse;
import za.co.fnb.camp.security.service.AuthService;

@Component
@RequiredArgsConstructor
public class AuthRoute extends RoutesTemplate{

    private final AuthService authService;

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("auth")
                .description("Authentication Endpoint")
                .tag("Authentication")
                .consumes("application/json")
                .produces("application/json")

                .post("/login")
                    .id("login")
                    .description("Authenticate user and return JWT token")
                    .type(AuthenticationRequest.class)
                    .outType(AuthenticationResponse.class)
                    .to("direct:loginRoute")

                .post("verify2fa")
                    .id("verify2fa")
                    .description("Verify 2FA code and return JWT token")
                    .type(Authentication2FARequest.class)
                    .outType(Authentication2FAResponse.class)
                    .to("direct:verify2faRoute");

        from("direct:loginRoute")
                .process(exchange -> {
                    AuthenticationRequest request = exchange.getIn().getBody(AuthenticationRequest.class);
                    AuthenticationResponse response = authService.generalSearchAndAuthenticate(request,"HOST2HOST API");
                    exchange.getMessage().setBody(response);
                });

        from("direct:verify2faRoute")
                .process(exchange -> {
                    Authentication2FARequest request = exchange.getIn().getBody(Authentication2FARequest.class);
                    Authentication2FAResponse response = authService.verify2FA(request);
                    exchange.getMessage().setBody(response);
                });
    }

}
