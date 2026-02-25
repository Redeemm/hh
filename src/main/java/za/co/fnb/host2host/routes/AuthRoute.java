package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.stereotype.Component;
import za.co.fnb.camp.security.dto.auth.Authentication2FARequest;
import za.co.fnb.camp.security.dto.auth.Authentication2FAResponse;
import za.co.fnb.camp.security.dto.auth.AuthenticationRequest;
import za.co.fnb.camp.security.dto.auth.AuthenticationResponse;
import za.co.fnb.camp.security.proxy.dto.response.ProxyApiResponse;
import za.co.fnb.camp.security.service.AuthService;
import za.co.fnb.host2host.dto.auth.ProxyApiResponseWithToken;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.ProxyLdapAuthService;

@Component
@RequiredArgsConstructor
public class AuthRoute extends RoutesTemplate{

    private static final String page = "Auth";
    private final AuthService authService;
    private final ProxyLdapAuthService proxyLdapAuthService;
    private final AuditProcessor auditProcessor;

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
                    .to("direct:verify2faRoute")

                .get("/proxy/v2/status/{id}")
                    .id("proxyV2Status")
                    .description("Check the status of a V2 proxy request by ID")
                    .param().name("id").type(RestParamType.path)
                    .dataType("string").required(true).description("Proxy request ID (UUID)").endParam()
                    .outType(ProxyApiResponseWithToken.class)
                    .to("direct:proxyV2Status")

                .post("/proxy/v3/search-authenticate-2fa")
                    .id("proxyV3SearchAuthenticate2FA")
                    .description("Proxy V3 Search and Authenticate with 2FA")
                    .type(AuthenticationRequest.class)
                    .outType(ProxyApiResponse.class)
                    .to("direct:proxyV3SearchAuthenticate2FA")

                .get("/proxy/v3/validate/{id}/{otp}")
                    .id("proxyV3ValidateOtp")
                    .description("Proxy V3 Validate OTP")
                    .param().name("id").type(RestParamType.path).dataType("string").required(true).description("Proxy request ID (UUID)").endParam()
                    .param().name("otp").type(RestParamType.path).dataType("string").required(true).description("One-Time Password (OTP) for validation").endParam()
                    .outType(ProxyApiResponseWithToken.class)
                    .to("direct:proxyV3ValidateOtp");


        from("direct:loginRoute")
                .setProperty("auditRequestBody", constant(false))
                .process(exchange -> auditProcessor.startAudit(exchange, "User Authentication", page))
                .process(exchange -> {
                    AuthenticationRequest request = exchange.getIn().getBody(AuthenticationRequest.class);
                    AuthenticationResponse response = authService.generalSearchAndAuthenticate(request,"HOST2HOST API");
                    exchange.getMessage().setBody(response);
                })
                .process(auditProcessor::completeAudit);

        from("direct:verify2faRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "2FA Verification", page))
                .process(exchange -> {
                    Authentication2FARequest request = exchange.getIn().getBody(Authentication2FARequest.class);
                    Authentication2FAResponse response = authService.verify2FA(request);
                    exchange.getMessage().setBody(response);
                })
                .process(auditProcessor::completeAudit);

        from("direct:proxyV2Status")
                .process(exchange -> auditProcessor.startAudit(exchange, "Check Proxy V2 Status", page))
                .process(exchange -> {
                    String id = exchange.getIn().getHeader("id", String.class);
                    ProxyApiResponseWithToken response = proxyLdapAuthService.proxyV2Status(id);
                    exchange.getMessage().setBody(response);
                })
                .process(auditProcessor::completeAudit);

        from("direct:proxyV3SearchAuthenticate2FA")
                .process(exchange -> auditProcessor.startAudit(exchange, "Proxy V3 Search and Authenticate with 2FA", page))
                .process(exchange -> {
                    AuthenticationRequest request = exchange.getIn().getBody(AuthenticationRequest.class);
                    ProxyApiResponse response = proxyLdapAuthService.proxyV3SearchAuthenticate2FA(request);
                    exchange.getMessage().setBody(response);
                })
                .process(auditProcessor::completeAudit);

        from("direct:proxyV3ValidateOtp")
                .process(exchange -> auditProcessor.startAudit(exchange, "Proxy V3 Validate OTP", page))
                .process(exchange -> {
                    String id = exchange.getIn().getHeader("id", String.class);
                    String otp = exchange.getIn().getHeader("otp", String.class);
                    ProxyApiResponseWithToken response = proxyLdapAuthService.proxyV3ValidateOtp(id, otp);
                    exchange.getMessage().setBody(response);
                })
                .process(auditProcessor::completeAudit);

    }

}
