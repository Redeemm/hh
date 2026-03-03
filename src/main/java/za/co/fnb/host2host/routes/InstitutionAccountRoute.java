package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.institutionaccount.AddInstitutionAccountRequest;
import za.co.fnb.host2host.dto.institutionaccount.InstitutionAccountApiResponse;
import za.co.fnb.host2host.dto.institutionaccount.InstitutionAccountSingleApiResponse;
import za.co.fnb.host2host.dto.institutionaccount.UpdateInstitutionAccountRequest;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.InstitutionAccountService;

@Component
@RequiredArgsConstructor
public class InstitutionAccountRoute extends RoutesTemplate {

    private final InstitutionAccountService institutionAccountService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "InstitutionAccount";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("institution-accounts")
                .description("Institution Account Management Endpoint")
                .tag("Institution Accounts")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index/{institutionId}")
                    .id("getAllInstitutionAccounts")
                    .description("Retrieve all institution accounts for a specific institution")
                    .param().name("institutionId").type(RestParamType.path).dataType("integer").required(true).description("Institution ID").endParam()
                    .param().name("page").type(RestParamType.query).dataType("integer").description("Page number (0-indexed)").endParam()
                    .param().name("limit").type(RestParamType.query).dataType("integer").description("Number of items per page").endParam()
                    .param().name("search").type(RestParamType.query).dataType("string").description("Search keyword (account number or label)").endParam()
                    .param().name("currency").type(RestParamType.query).dataType("string").description("Filter by currency").endParam()
                    .param().name("label").type(RestParamType.query).dataType("string").description("Filter by label (partial match)").endParam()
                    .outType(InstitutionAccountApiResponse.class)
                    .to("direct:getAllInstitutionAccounts")

                .get("/view/{accountNumber}")
                    .id("getInstitutionAccountByAccountNumber")
                    .description("Retrieve an institution account by account number")
                    .param().name("accountNumber").type(RestParamType.path).dataType("string").required(true).endParam()
                    .outType(InstitutionAccountSingleApiResponse.class)
                    .to("direct:getInstitutionAccountByAccountNumber")

                .post("/add")
                    .id("createInstitutionAccount")
                    .description("Create a new institution account")
                    .type(AddInstitutionAccountRequest.class)
                    .outType(InstitutionAccountSingleApiResponse.class)
                    .to("direct:createInstitutionAccount")

                .put("/update/{id}")
                    .id("updateInstitutionAccount")
                    .description("Update an existing institution account")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(UpdateInstitutionAccountRequest.class)
                    .outType(InstitutionAccountSingleApiResponse.class)
                    .to("direct:updateInstitutionAccount");


        from("direct:getAllInstitutionAccounts")
                .routeId("getAllInstitutionAccountsRoute")
                .process(exchange -> {
                    auditProcessor.startAudit(exchange, "Get All Institution Accounts", page);
                    // Build params from query and path parameters
                    var params = new za.co.fnb.host2host.dto.institutionaccount.InstitutionAccountListParams();
                    params.setPage(exchange.getIn().getHeader("page", Integer.class));
                    params.setLimit(exchange.getIn().getHeader("limit", Integer.class));
                    params.setSearch(exchange.getIn().getHeader("search", String.class));
                    params.setInstitutionId(exchange.getIn().getHeader("institutionId", Integer.class)); // From path
                    params.setCurrency(exchange.getIn().getHeader("currency", za.co.fnb.host2host.enums.InstitutionCurrency.class));
                    params.setLabel(exchange.getIn().getHeader("label", String.class));
                    exchange.getIn().setBody(params);
                })
                .bean(institutionAccountService, "findAll(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getInstitutionAccountByAccountNumber")
                .routeId("getInstitutionAccountByAccountNumberRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Institution Account By Account Number", page))
                .bean(institutionAccountService, "getByAccountNumber(${header.accountNumber})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createInstitutionAccount")
                .routeId("createInstitutionAccountRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create Institution Account", page))
                .to("bean-validator://addInstitutionAccountValidator")
                .bean(institutionAccountService, "save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:updateInstitutionAccount")
                .routeId("updateInstitutionAccountRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Update Institution Account", page))
                .bean(institutionAccountService, "update(${header.id}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
