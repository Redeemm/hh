package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.institution.*;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.InstitutionService;

@Component
@RequiredArgsConstructor
public class InstitutionRoute extends RoutesTemplate {

    private final InstitutionService institutionService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "Institution";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("institutions")
                .description("Institution Management Endpoint")
                .tag("Institutions")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index")
                    .id("getAllInstitutions")
                    .description("Retrieve all institutions with optional filtering")
                    .param().name("page").type(RestParamType.query).dataType("integer").description("Page number (0-indexed)").required(false).endParam()
                    .param().name("limit").type(RestParamType.query).dataType("integer").description("Number of items per page").required(false).endParam()
                    .param().name("name").type(RestParamType.query).dataType("string").description("Filter by name (partial match)").required(false).endParam()
                    .param().name("location").type(RestParamType.query).dataType("string").description("Filter by location (partial match)").required(false).endParam()
                    .param().name("status").type(RestParamType.query).dataType("string").description("Filter by status (ENABLED/DISABLED)").required(false).endParam()
                    .outType(InstitutionPaginatedApiResponse.class)
                    .to("direct:getAllInstitutions")

                .get("/view/{id}")
                    .id("getInstitutionById")
                    .description("Retrieve an institution by ID")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .outType(InstitutionSingleApiResponse.class)
                    .to("direct:getInstitutionById")

                .post("/add")
                    .id("createInstitution")
                    .description("Create a new institution")
                    .type(AddInstitutionRequest.class)
                    .outType(InstitutionSingleApiResponse.class)
                    .to("direct:createInstitution")

                .put("/update/{id}")
                    .id("updateInstitution")
                    .description("Update an existing institution")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(UpdateInstitutionRequest.class)
                    .outType(InstitutionSingleApiResponse.class)
                    .to("direct:updateInstitution");


        from("direct:getAllInstitutions")
                .routeId("getAllInstitutionsRoute")
                .process(exchange -> {
                    auditProcessor.startAudit(exchange, "Get All Institutions", page);

                    var params = new InstitutionListParams();
                    params.setPage(exchange.getIn().getHeader("page", Integer.class));
                    params.setLimit(exchange.getIn().getHeader("limit", Integer.class));
                    params.setSearch(exchange.getIn().getHeader("search", String.class));
                    params.setName(exchange.getIn().getHeader("name", String.class));
                    params.setLocation(exchange.getIn().getHeader("location", String.class));
                    params.setStatus(exchange.getIn().getHeader("status", za.co.fnb.host2host.enums.InstitutionStatus.class));
                    exchange.getIn().setBody(params);
                })
                .bean(institutionService, "findAll(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getInstitutionById")
                .routeId("getInstitutionByIdRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Institution By ID", page))
                .bean(institutionService, "getById(${header.id})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createInstitution")
                .routeId("createInstitutionRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create Institution", page))
                .to("bean-validator://addInstitutionValidator")
                .bean(institutionService, "save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:updateInstitution")
                .routeId("updateInstitutionRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Update Institution", page))
                .bean(institutionService, "update(${header.id}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

    }
}
