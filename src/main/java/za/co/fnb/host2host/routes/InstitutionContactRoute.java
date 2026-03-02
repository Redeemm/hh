package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.institutioncontact.AddInstitutionContactRequest;
import za.co.fnb.host2host.dto.institutioncontact.InstitutionContactApiResponse;
import za.co.fnb.host2host.dto.institutioncontact.InstitutionContactSingleApiResponse;
import za.co.fnb.host2host.dto.institutioncontact.UpdateInstitutionContactRequest;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.InstitutionContactService;

@Component
@RequiredArgsConstructor
public class InstitutionContactRoute extends RoutesTemplate {

    private final InstitutionContactService institutionContactService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "InstitutionContact";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("institution-contacts")
                .description("Institution Contact Management Endpoint")
                .tag("Institution Contacts")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index/{institutionId}")
                    .id("getAllInstitutionContacts")
                    .description("Retrieve all institution contacts for a specific institution")
                    .param().name("institutionId").type(RestParamType.path).dataType("integer").required(true).description("Institution ID").endParam()
                    .param().name("page").type(RestParamType.query).dataType("integer").description("Page number (0-indexed)").required(false).endParam()
                    .param().name("limit").type(RestParamType.query).dataType("integer").description("Number of items per page").required(false).endParam()
                    .param().name("search").type(RestParamType.query).dataType("string").description("Search keyword (value or label)").required(false).endParam()
                    .param().name("type").type(RestParamType.query).dataType("string").description("Filter by contact type").required(false).endParam()
                    .param().name("label").type(RestParamType.query).dataType("string").description("Filter by label (partial match)").required(false).endParam()
                    .outType(InstitutionContactApiResponse.class)
                    .to("direct:getAllInstitutionContacts")

                .get("/view/{id}")
                    .id("getInstitutionContactById")
                    .description("Retrieve an institution contact by ID")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .outType(InstitutionContactSingleApiResponse.class)
                    .to("direct:getInstitutionContactById")

                .post("/add")
                    .id("createInstitutionContact")
                    .description("Create a new institution contact")
                    .type(AddInstitutionContactRequest.class)
                    .outType(InstitutionContactSingleApiResponse.class)
                    .to("direct:createInstitutionContact")

                .put("/update/{id}")
                    .id("updateInstitutionContact")
                    .description("Update an existing institution contact")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(UpdateInstitutionContactRequest.class)
                    .outType(InstitutionContactSingleApiResponse.class)
                    .to("direct:updateInstitutionContact");


        from("direct:getAllInstitutionContacts")
                .routeId("getAllInstitutionContactsRoute")
                .process(exchange -> {
                    auditProcessor.startAudit(exchange, "Get All Institution Contacts", page);
                    // Build params from query and path parameters
                    var params = new za.co.fnb.host2host.dto.institutioncontact.InstitutionContactListParams();
                    params.setPage(exchange.getIn().getHeader("page", Integer.class));
                    params.setLimit(exchange.getIn().getHeader("limit", Integer.class));
                    params.setSearch(exchange.getIn().getHeader("search", String.class));
                    params.setInstitutionId(exchange.getIn().getHeader("institutionId", Integer.class)); // From path
                    params.setType(exchange.getIn().getHeader("type", za.co.fnb.host2host.enums.InstitutionContactType.class));
                    params.setLabel(exchange.getIn().getHeader("label", String.class));
                    exchange.getIn().setBody(params);
                })
                .bean(institutionContactService, "findAll(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getInstitutionContactById")
                .routeId("getInstitutionContactByIdRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Institution Contact By ID", page))
                .bean(institutionContactService, "getById(${header.id})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createInstitutionContact")
                .routeId("createInstitutionContactRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create Institution Contact", page))
                .to("bean-validator://addInstitutionContactValidator")
                .bean(institutionContactService, "save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:updateInstitutionContact")
                .routeId("updateInstitutionContactRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Update Institution Contact", page))
                .bean(institutionContactService, "update(${header.id}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

    }
}
