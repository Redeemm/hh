package za.co.fnb.host2host.processor;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.camel.Exchange;
import org.apache.camel.Message;
import org.apache.camel.Processor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.model.Audit;
import za.co.fnb.host2host.service.AuditService;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.springframework.util.StringUtils.truncate;

@Slf4j
@Component
@RequiredArgsConstructor
public class AuditProcessor implements Processor {

    private final AuditService auditService;
    private final ObjectMapper objectMapper;

    @Value("${camel.audit.enabled:true}")
    private boolean auditEnabled;

    @Value("${camel.audit.include-request-body:true}")
    private boolean includeRequestBody;

    @Value("${camel.audit.include-response-body:true}")
    private boolean includeResponseBody;

    @Value("${camel.body-max-length:1000}")
    private int bodyMaxLength;

    @Override
    public void process(Exchange exchange) throws Exception {
//        if(!auditEnabled){
//            return;
//        }
//
//        String routeId = exchange.getFromRouteId();
//        log.info("Starting audit for route: {}",routeId);
//
//        exchange.setProperty("auditStartTime", System.currentTimeMillis());
//
//        // resolve page from exchange property
//        String page = exchange.getProperty("auditPage", String.class);
//
//        // create initial audit entry
//        Audit audit = Audit.builder()
//                .routeId(routeId)
//                .page(page)
//                .createdAt(LocalDateTime.now())
//                .status("PENDING")
//                .build();
//
//        log.debug("Audit initialized - Route: {}", routeId);
//
//        // get HTTP details
//        captureHttpDetails(exchange, audit);
//
//        // capture request body if enabled
//        if(includeRequestBody) captureRequestBody(exchange,audit);
//
//        log.debug("Audit HTTP details captured - Route: {}, IP: {}, Method: {}",routeId, audit.getUserIp(), audit.getHttpMethod());
//
//        // store audit in exchange for later completion
//        exchange.setProperty("auditEntry",audit);

    }

    public void startAudit(Exchange exchange,String action, String page){
        if(!auditEnabled){
            return;
        }

        String routeId = exchange.getFromRouteId();
        log.info("Starting audit for route: {}",routeId);

        exchange.setProperty("auditStartTime", System.currentTimeMillis());

        // create initial audit entry
        Audit audit = Audit.builder()
                .routeId(routeId)
                .action(action)
                .page(page)
                .createdAt(LocalDateTime.now())
                .status("PENDING")
                .build();

        log.debug("Audit initialized - Route: {}", routeId);

        // get HTTP details
        captureHttpDetails(exchange, audit);

        // capture request body if enabled
        if(includeRequestBody) captureRequestBody(exchange,audit);

        log.debug("Audit HTTP details captured - Route: {}, IP: {}, Method: {}",routeId, audit.getUserIp(), audit.getHttpMethod());

        // store audit in exchange for later completion
        exchange.setProperty("auditEntry",audit);
    }

    public void completeAudit(Exchange exchange){

        if(!auditEnabled){
            log.info("Audit is disabled, skipping audit completion for route: {}",exchange.getFromRouteId());
            return;
        }

        log.info("completing audit for route: {}",exchange.getFromRouteId());

        try{
            String routeId = exchange.getFromRouteId();

            Audit audit = exchange.getProperty("auditEntry", Audit.class);
            if(audit == null) {
                log.warn("No audit entry found in exchange properties for route: {}", routeId);
                return;
            }

            // Calculate execution time
            Long startTime = exchange.getProperty("auditStartTime", Long.class);
            if(startTime != null) {
                long executionTime = System.currentTimeMillis() - startTime;
                audit.setExecutionTimeMs(executionTime);
                log.info("Audit execution time calculated - Route: {}, Execution Time: {} ms", routeId, executionTime);
            }

            audit.setCompletedAt(LocalDateTime.now());
            Integer statusCode = exchange.getMessage().getHeader(Exchange.HTTP_RESPONSE_CODE, Integer.class);
            audit.setResponseStatusCode(statusCode != null ? statusCode : 200);

            log.debug("Audit completion - Route: {}, Status Code: {}, Execution Time: {} ms", routeId, statusCode, audit.getExecutionTimeMs());

            //capture response body if enabled
            if(includeResponseBody) captureResponseBody(exchange,audit);

            //check for exceptions
            Exception exception = exchange.getProperty(Exchange.EXCEPTION_CAUGHT, Exception.class);
            if(exception != null) {
                audit.setStatus("FAILED");
                audit.setExceptionMessage(truncate(exception.getMessage(), 1000));
                audit.setExceptionType(exception.getClass().getName());
            }else{
                audit.setStatus("SUCCESS");
            }

            log.info("Finalizing audit - Route: {}, Status: {}, Request ID: {} Exception: {}",
                    routeId, audit.getStatus(),audit.getXRequestId(), audit.getExceptionType());

            auditService.save(audit);

        }catch (Exception e){
            log.error("Failed to complete audit: {}", e.getMessage(), e);
        }
    }

    private void captureHttpDetails(Exchange exchange,Audit audit){

        //HTTP METHOD
        String httpMethod = exchange.getIn().getHeader(Exchange.HTTP_METHOD, String.class);
        audit.setHttpMethod(httpMethod);

        //HTTP URI
        String requestUri = exchange.getIn().getHeader(Exchange.HTTP_URI, String.class);
        audit.setRequestUrl(requestUri);

        //IP Address
        String userIp = exchange.getIn().getHeader(Exchange.HTTP_URI, String.class);
        audit.setUserIp(userIp);

        //User Agent
        String userAgent = exchange.getIn().getHeader("User-Agent", String.class);
        audit.setUserAgent(userAgent);

        //XRequestId
        String xRequestId = exchange.getIn().getHeader("X-Request-ID", String.class);
        audit.setXRequestId(xRequestId);

        //X-SrcApp
        String xSrcApp = exchange.getIn().getHeader("X-SrcApp", String.class);
        audit.setXSrcApp(xSrcApp);

    }

    private void captureRequestBody(Exchange exchange, Audit audit){

        Boolean auditBodies = exchange.getProperty("auditRequestBody",Boolean.class);
        if( auditBodies != null && !auditBodies)return;

        try{
            Object body = exchange.getIn().getBody();
            if(body != null){
                String bodyStr;
                if(body instanceof String){
                    bodyStr = (String) body;
                } else {
                    bodyStr = objectMapper.writeValueAsString(body);
                }
                audit.setRequestBody(truncate(bodyStr,bodyMaxLength));
            }
        }catch (Exception e){
            log.warn("Failed to capture request body for audit: {}", e.getMessage());
            audit.setRequestBody("Error capturing request body");
        }
    }

    private void captureResponseBody(Exchange exchange, Audit audit){

        Boolean auditBodies = exchange.getProperty("auditResponseBody",Boolean.class);
        if( auditBodies != null && !auditBodies)return;

        try{
            Object body = exchange.getMessage().getBody();
            if(body != null){
                String bodyStr;
                if(body instanceof String){
                    bodyStr = truncate((String)body,bodyMaxLength);
                } else {
                    bodyStr = objectMapper.writeValueAsString(body);
                }
                audit.setResponseBody(truncate(bodyStr,bodyMaxLength));
            }
        }catch (Exception e){
            log.warn("Failed to capture response body for audit: {}", e.getMessage());
            audit.setResponseBody("Error capturing response body");
        }
    }
}
