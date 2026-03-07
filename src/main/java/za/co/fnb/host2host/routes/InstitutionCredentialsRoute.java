package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.institutioncredentials.GenerateApiKeyRequest;
import za.co.fnb.host2host.dto.institutioncredentials.GenerateApiKeySingleApiResponse;
import za.co.fnb.host2host.dto.institutioncredentials.SendInstitutionCredentialsRequest;
import za.co.fnb.host2host.dto.institutioncredentials.SetApiKeyStatusRequest;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionCredentialsSingleApiResponse;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionLoginRequest;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionMessageApiResponse;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionPlainCredentialsSingleApiResponse;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionTokenSingleApiResponse;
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

                .post("/set-credentials/{institutionId}")
                    .id("setInstitutionCredentials")
                    .description("Create credentials for an institution (auto-generates password) or update the username if credentials already exist")
                    .param().name("institutionId").type(RestParamType.path).dataType("integer").required(true).description("Institution ID").endParam()
                    .type(SetInstitutionUserNameRequest.class)
                    .outType(InstitutionCredentialsSingleApiResponse.class)
                    .to("direct:setInstitutionCredentials")

                .post("/reset-password")
                    .id("resetInstitutionPassword")
                    .description("Reset the password for an institution's credentials")
                    .type(ResetInstitutionPasswordRequest.class)
                    .outType(InstitutionCredentialsSingleApiResponse.class)
                    .to("direct:resetInstitutionPassword")

                .post("/generate-api-key")
                    .id("generateInstitutionApiKey")
                    .description("Generate and store a new API key for an institution (encrypted with a separate key/IV). The plain-text key is returned only once.")
                    .type(GenerateApiKeyRequest.class)
                    .outType(GenerateApiKeySingleApiResponse.class)
                    .to("direct:generateInstitutionApiKey")

                .post("/api-key/status")
                    .id("setInstitutionApiKeyStatus")
                    .description("Enable or disable the API key for an institution")
                    .type(SetApiKeyStatusRequest.class)
                    .outType(GenerateApiKeySingleApiResponse.class)
                    .to("direct:setInstitutionApiKeyStatus")

                .get("/api-key/{institutionId}")
                    .id("getInstitutionApiKey")
                    .description("Retrieve the decrypted API key for an institution")
                    .param().name("institutionId").type(RestParamType.path).dataType("integer").required(true).description("Institution ID").endParam()
                    .outType(GenerateApiKeySingleApiResponse.class)
                    .to("direct:getInstitutionApiKey")

                .post("/generate-token")
                    .id("generateInstitutionToken")
                    .description("Authenticate an institution with username and password and return a JWT token")
                    .type(InstitutionLoginRequest.class)
                    .outType(InstitutionTokenSingleApiResponse.class)
                    .to("direct:generateInstitutionToken")

                .get("/{institutionId}")
                    .id("getInstitutionCredentials")
                    .description("Retrieve credentials (excluding password and API key) for an institution")
                    .param().name("institutionId").type(RestParamType.path).dataType("integer").required(true).description("Institution ID").endParam()
                    .outType(InstitutionCredentialsSingleApiResponse.class)
                    .to("direct:getInstitutionCredentials")

                .post("/send-credentials/{institutionId}")
                    .id("sendInstitutionCredentials")
                    .description("Send institution credentials by email")
                    .param().name("institutionId").type(RestParamType.path).dataType("integer").required(true).description("Institution ID").endParam()
                    .type(SendInstitutionCredentialsRequest.class)
                    .outType(InstitutionMessageApiResponse.class)
                    .to("direct:sendInstitutionCredentialsEmail");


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
                .bean(institutionCredentialsService, "resetPassword(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:generateInstitutionApiKey")
                .routeId("generateInstitutionApiKeyRoute")
                .setProperty("auditRequestBody", constant(false))
                .setProperty("auditResponseBody",constant(false))
                .process(exchange -> auditProcessor.startAudit(exchange, "Generate Institution API Key", page))
                .to("bean-validator://generateInstitutionApiKeyValidator")
                .bean(institutionCredentialsService, "generateApiKey(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:setInstitutionApiKeyStatus")
                .routeId("setInstitutionApiKeyStatusRoute")
                .setProperty("auditRequestBody", constant(false))
                .setProperty("auditResponseBody",constant(false))
                .process(exchange -> auditProcessor.startAudit(exchange, "Set Institution API Key Status", page))
                .to("bean-validator://setInstitutionApiKeyStatusValidator")
                .bean(institutionCredentialsService, "setApiKeyStatus(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getInstitutionApiKey")
                .routeId("getInstitutionApiKeyRoute")
                .setProperty("auditRequestBody", constant(false))
                .setProperty("auditResponseBody",constant(false))
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Institution API Key", page))
                .bean(institutionCredentialsService, "getApiKey(${header.institutionId})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:generateInstitutionToken")
                .routeId("generateInstitutionTokenRoute")
                .setProperty("auditRequestBody", constant(false))
                .process(exchange -> auditProcessor.startAudit(exchange, "Generate Institution Token", page))
                .to("bean-validator://generateInstitutionTokenValidator")
                .bean(institutionCredentialsService, "generateToken(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getInstitutionCredentials")
                .routeId("getInstitutionCredentialsRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Institution Credentials", page))
                .bean(institutionCredentialsService, "getCredentials(${header.institutionId})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:sendInstitutionCredentialsEmail")
                .routeId("sendInstitutionCredentialsEmailRoute")
                .setProperty("auditRequestBody", constant(false))
                .process(exchange -> auditProcessor.startAudit(exchange, "Send Institution Credentials Email", page))
                .bean(institutionCredentialsService, "sendCredentialsEmail(${header.institutionId}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
