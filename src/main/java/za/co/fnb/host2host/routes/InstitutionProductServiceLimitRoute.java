package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.institutionproductservicelimit.AddInstitutionProductServiceLimitRequest;
import za.co.fnb.host2host.dto.institutionproductservicelimit.InstitutionProductServiceLimitApiResponse;
import za.co.fnb.host2host.dto.institutionproductservicelimit.InstitutionProductServiceLimitSingleApiResponse;
import za.co.fnb.host2host.dto.institutionproductservicelimit.UpdateInstitutionProductServiceLimitRequest;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.InstitutionProductServiceLimitService;

@Component
@RequiredArgsConstructor
public class InstitutionProductServiceLimitRoute extends RoutesTemplate {

    private final InstitutionProductServiceLimitService institutionProductServiceLimitService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "InstitutionProductServiceLimit";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("institution-product-service-limits")
                .description("Institution Product Service Limit Management Endpoint")
                .tag("Institution Product Service Limits")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index/{institutionProductServiceId}")
                    .id("getAllInstitutionProductServiceLimits")
                    .description("Retrieve all limits for a specific institution product service")
                    .param().name("institutionProductServiceId").type(RestParamType.path).dataType("integer").required(true).description("Institution Product Service ID").endParam()
                    .param().name("page").type(RestParamType.query).dataType("integer").description("Page number (0-indexed)").endParam()
                    .param().name("limit").type(RestParamType.query).dataType("integer").description("Number of items per page").endParam()
                    .param().name("search").type(RestParamType.query).dataType("string").description("Search keyword").endParam()
                    .param().name("type").type(RestParamType.query).dataType("string").description("Filter by type").endParam()
                    .outType(InstitutionProductServiceLimitApiResponse.class)
                    .to("direct:getAllInstitutionProductServiceLimits")

                .get("/view/{id}")
                    .id("getInstitutionProductServiceLimitById")
                    .description("Retrieve an institution product service limit by ID")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .outType(InstitutionProductServiceLimitSingleApiResponse.class)
                    .to("direct:getInstitutionProductServiceLimitById")

                .post("/add")
                    .id("createInstitutionProductServiceLimit")
                    .description("Create a new institution product service limit")
                    .type(AddInstitutionProductServiceLimitRequest.class)
                    .outType(InstitutionProductServiceLimitSingleApiResponse.class)
                    .to("direct:createInstitutionProductServiceLimit")

                .put("/update/{id}")
                    .id("updateInstitutionProductServiceLimit")
                    .description("Update an existing institution product service limit")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(UpdateInstitutionProductServiceLimitRequest.class)
                    .outType(InstitutionProductServiceLimitSingleApiResponse.class)
                    .to("direct:updateInstitutionProductServiceLimit");


        from("direct:getAllInstitutionProductServiceLimits")
                .routeId("getAllInstitutionProductServiceLimitsRoute")
                .process(exchange -> {
                    auditProcessor.startAudit(exchange, "Get All Institution Product Service Limits", page);
                    // Build params from query and path parameters
                    var params = new za.co.fnb.host2host.dto.institutionproductservicelimit.InstitutionProductServiceLimitListParams();
                    params.setPage(exchange.getIn().getHeader("page", Integer.class));
                    params.setLimit(exchange.getIn().getHeader("limit", Integer.class));
                    params.setSearch(exchange.getIn().getHeader("search", String.class));
                    params.setInstitutionProductServiceId(exchange.getIn().getHeader("institutionProductServiceId", Integer.class)); // From path
                    params.setType(exchange.getIn().getHeader("type", za.co.fnb.host2host.enums.InstitutionProductServiceLimitType.class));
                    exchange.getIn().setBody(params);
                })
                .bean(institutionProductServiceLimitService, "findAll(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getInstitutionProductServiceLimitById")
                .routeId("getInstitutionProductServiceLimitByIdRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Institution Product Service Limit By ID", page))
                .bean(institutionProductServiceLimitService, "getById(${header.id})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createInstitutionProductServiceLimit")
                .routeId("createInstitutionProductServiceLimitRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create Institution Product Service Limit", page))
                .to("bean-validator://addInstitutionProductServiceLimitValidator")
                .bean(institutionProductServiceLimitService, "save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:updateInstitutionProductServiceLimit")
                .routeId("updateInstitutionProductServiceLimitRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Update Institution Product Service Limit", page))
                .bean(institutionProductServiceLimitService, "update(${header.id}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
