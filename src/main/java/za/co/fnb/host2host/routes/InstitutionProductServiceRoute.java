package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.institutionproductservice.AddInstitutionProductServiceRequest;
import za.co.fnb.host2host.dto.institutionproductservice.InstitutionProductServiceApiResponse;
import za.co.fnb.host2host.dto.institutionproductservice.InstitutionProductServiceSingleApiResponse;
import za.co.fnb.host2host.dto.institutionproductservice.UpdateInstitutionProductServiceRequest;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.InstitutionProductServiceService;

@Component
@RequiredArgsConstructor
public class InstitutionProductServiceRoute extends RoutesTemplate {

    private final InstitutionProductServiceService institutionProductServiceService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "InstitutionProductService";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("institution-product-services")
                .description("Institution Product Service Management Endpoint")
                .tag("Institution Product Services")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index/{institutionId}")
                    .id("getAllInstitutionProductServices")
                    .description("Retrieve all institution product services for a specific institution")
                    .param().name("institutionId").type(RestParamType.path).dataType("integer").required(true).description("Institution ID").endParam()
                    .param().name("page").type(RestParamType.query).dataType("integer").description("Page number (0-indexed)").endParam()
                    .param().name("limit").type(RestParamType.query).dataType("integer").description("Number of items per page").endParam()
                    .param().name("search").type(RestParamType.query).dataType("string").description("Search keyword").endParam()
                    .param().name("serviceId").type(RestParamType.query).dataType("integer").description("Filter by service ID").endParam()
                    .param().name("productId").type(RestParamType.query).dataType("integer").description("Filter by product ID").endParam()
                    .param().name("status").type(RestParamType.query).dataType("string").description("Filter by status").endParam()
                    .outType(InstitutionProductServiceApiResponse.class)
                    .to("direct:getAllInstitutionProductServices")

                .get("/view/{id}")
                    .id("getInstitutionProductServiceById")
                    .description("Retrieve an institution product service by ID")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .outType(InstitutionProductServiceSingleApiResponse.class)
                    .to("direct:getInstitutionProductServiceById")

                .post("/add")
                    .id("createInstitutionProductService")
                    .description("Create a new institution product service")
                    .type(AddInstitutionProductServiceRequest.class)
                    .outType(InstitutionProductServiceSingleApiResponse.class)
                    .to("direct:createInstitutionProductService")

                .put("/update/{id}")
                    .id("updateInstitutionProductService")
                    .description("Update an existing institution product service")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(UpdateInstitutionProductServiceRequest.class)
                    .outType(InstitutionProductServiceSingleApiResponse.class)
                    .to("direct:updateInstitutionProductService");


        from("direct:getAllInstitutionProductServices")
                .routeId("getAllInstitutionProductServicesRoute")
                .process(exchange -> {
                    auditProcessor.startAudit(exchange, "Get All Institution Product Services", page);
                    // Build params from query and path parameters
                    var params = new za.co.fnb.host2host.dto.institutionproductservice.InstitutionProductServiceListParams();
                    params.setPage(exchange.getIn().getHeader("page", Integer.class));
                    params.setLimit(exchange.getIn().getHeader("limit", Integer.class));
                    params.setSearch(exchange.getIn().getHeader("search", String.class));
                    params.setInstitutionId(exchange.getIn().getHeader("institutionId", Integer.class)); // From path
                    params.setServiceId(exchange.getIn().getHeader("serviceId", Integer.class));
                    params.setProductId(exchange.getIn().getHeader("productId", Integer.class));
                    params.setStatus(exchange.getIn().getHeader("status", za.co.fnb.host2host.enums.InstitutionProductServiceStatus.class));
                    exchange.getIn().setBody(params);
                })
                .bean(institutionProductServiceService, "findAll(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getInstitutionProductServiceById")
                .routeId("getInstitutionProductServiceByIdRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Institution Product Service By ID", page))
                .bean(institutionProductServiceService, "getById(${header.id})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createInstitutionProductService")
                .routeId("createInstitutionProductServiceRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create Institution Product Service", page))
                .to("bean-validator://addInstitutionProductServiceValidator")
                .bean(institutionProductServiceService, "save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:updateInstitutionProductService")
                .routeId("updateInstitutionProductServiceRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Update Institution Product Service", page))
                .bean(institutionProductServiceService, "update(${header.id}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
