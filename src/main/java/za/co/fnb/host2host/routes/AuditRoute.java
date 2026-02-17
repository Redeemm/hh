package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.audit.AuditApiResponse;
import za.co.fnb.host2host.dto.audit.AuditSingleApiResponse;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.AuditService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AuditRoute extends RoutesTemplate {

    private final AuditService auditService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "Audit";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("audits")
                .description("Audit Log Management Endpoint")
                .tag("Audits")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index")
                    .id("getAllAudits")
                    .description("Retrieve all audit logs with optional filtering")
                    .param().name("page").type(RestParamType.query).dataType("integer").required(false).description("Page number (0-indexed)").endParam()
                    .param().name("limit").type(RestParamType.query).dataType("integer").required(false).description("Number of items per page").endParam()
                    .param().name("search").type(RestParamType.query).dataType("string").required(false).description("Search keyword").endParam()
                    .param().name("routeId").type(RestParamType.query).dataType("string").required(false).description("Filter by route ID").endParam()
                    .param().name("httpMethod").type(RestParamType.query).dataType("string").required(false).description("Filter by HTTP method (GET, POST, PUT, DELETE)").endParam()
                    .param().name("action").type(RestParamType.query).dataType("string").required(false).description("Filter by action").endParam()
                    .param().name("pageName").type(RestParamType.query).dataType("string").required(false).description("Filter by page name").endParam()
                    .param().name("userId").type(RestParamType.query).dataType("string").required(false).description("Filter by user ID").endParam()
                    .param().name("status").type(RestParamType.query).dataType("string").required(false).description("Filter by status (SUCCESS, FAILED)").endParam()
                    .param().name("xRequestId").type(RestParamType.query).dataType("string").required(false).description("Filter by X-Request-ID").endParam()
                    .param().name("userIp").type(RestParamType.query).dataType("string").required(false).description("Filter by user IP address").endParam()
                    .param().name("startDate").type(RestParamType.query).dataType("string").required(false).description("Filter by start date (ISO format: 2026-01-01T00:00:00)").endParam()
                    .param().name("endDate").type(RestParamType.query).dataType("string").required(false).description("Filter by end date (ISO format: 2026-12-31T23:59:59)").endParam()
                    .outType(AuditApiResponse.class)
                    .to("direct:getAllAudits")

                .get("/view/{id}")
                    .id("getAuditById")
                    .description("Retrieve an audit log by ID")
                    .param().name("id").type(RestParamType.path).dataType("string").required(true).description("Audit ID (UUID)").endParam()
                    .outType(AuditSingleApiResponse.class)
                    .to("direct:getAuditById");


        from("direct:getAllAudits")
                .routeId("getAllAuditsRoute")
                .process(exchange -> {
                    auditProcessor.startAudit(exchange, "Get All Audits", page);
                    // Build params from query parameters
                    var params = new za.co.fnb.host2host.dto.audit.AuditListParams();
                    params.setPage(exchange.getIn().getHeader("page", Integer.class));
                    params.setLimit(exchange.getIn().getHeader("limit", Integer.class));
                    params.setSearch(exchange.getIn().getHeader("search", String.class));
                    params.setRouteId(exchange.getIn().getHeader("routeId", String.class));
                    params.setHttpMethod(exchange.getIn().getHeader("httpMethod", String.class));
                    params.setAction(exchange.getIn().getHeader("action", String.class));
                    params.setPageName(exchange.getIn().getHeader("pageName", String.class));
                    params.setUserId(exchange.getIn().getHeader("userId", String.class));
                    params.setStatus(exchange.getIn().getHeader("status", String.class));
                    params.setXRequestId(exchange.getIn().getHeader("xRequestId", String.class));
                    params.setUserIp(exchange.getIn().getHeader("userIp", String.class));

                    // Parse date parameters
                    String startDateStr = exchange.getIn().getHeader("startDate", String.class);
                    String endDateStr = exchange.getIn().getHeader("endDate", String.class);
                    if (startDateStr != null) {
                        params.setStartDate(LocalDateTime.parse(startDateStr, DateTimeFormatter.ISO_LOCAL_DATE_TIME));
                    }
                    if (endDateStr != null) {
                        params.setEndDate(LocalDateTime.parse(endDateStr, DateTimeFormatter.ISO_LOCAL_DATE_TIME));
                    }

                    exchange.getIn().setBody(params);
                })
                .bean(auditService, "findAll(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getAuditById")
                .routeId("getAuditByIdRoute")
                .process(exchange -> {
                    auditProcessor.startAudit(exchange, "Get Audit By ID", page);
                    // Parse UUID from path parameter
                    String idStr = exchange.getIn().getHeader("id", String.class);
                    UUID id = UUID.fromString(idStr);
                    exchange.getIn().setHeader("auditId", id);
                })
                .bean(auditService, "findById(${header.auditId})")
                .process(exchange -> {
                    // Extract Optional result
                    java.util.Optional<?> optional = exchange.getIn().getBody(java.util.Optional.class);
                    if (optional.isPresent()) {
                        exchange.getIn().setBody(optional.get());
                    } else {
                        throw new jakarta.persistence.EntityNotFoundException("Audit not found with id: " + exchange.getIn().getHeader("id"));
                    }
                })
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
