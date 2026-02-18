package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionCredentialsSingleApiResponse;
import za.co.fnb.host2host.dto.institutioncredentials.ResetInstitutionPasswordRequest;
import za.co.fnb.host2host.dto.institutioncredentials.SetInstitutionUserNameRequest;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.InstitutionCredentialsService;

@Component
@RequiredArgsConstructor
public class InstitutionCredentialsRoute extends RoutesTemplate {

    private final InstitutionCredentialsService institutionCredentialsService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "InstitutionCredentials";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("institution-credentials")
                .description("Institution Credentials Management Endpoint")
                .tag("Institution Credentials")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .post("/set/{institutionId}")
                    .id("setInstitutionCredentials")
                    .description("Create credentials for an institution (auto-generates password) or update the username if credentials already exist")
                    .param().name("institutionId").type(RestParamType.path).dataType("integer").required(true).description("Institution ID").endParam()
                    .type(SetInstitutionUserNameRequest.class)
                    .outType(InstitutionCredentialsSingleApiResponse.class)
                    .to("direct:setInstitutionCredentials")

                .post("/reset/{institutionId}")
                    .id("resetInstitutionPassword")
                    .description("Reset the password for an institution's credentials")
                    .param().name("institutionId").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(ResetInstitutionPasswordRequest.class)
                    .outType(InstitutionCredentialsSingleApiResponse.class)
                    .to("direct:resetInstitutionPassword");


        from("direct:setInstitutionCredentials")
                .routeId("setInstitutionCredentialsRoute")
                .setProperty("auditRequestBody", constant(false))
                .process(exchange -> auditProcessor.startAudit(exchange, "Set Institution Credentials", page))
                .to("bean-validator://setInstitutionCredentialsValidator")
                .bean(institutionCredentialsService, "setUsername(${header.institutionId}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:resetInstitutionPassword")
                .routeId("resetInstitutionPasswordRoute")
                .setProperty("auditRequestBody", constant(false))
                .process(exchange -> auditProcessor.startAudit(exchange, "Reset Institution Password", page))
                .to("bean-validator://resetInstitutionPasswordValidator")
                .bean(institutionCredentialsService, "resetPassword(${header.institutionId}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
