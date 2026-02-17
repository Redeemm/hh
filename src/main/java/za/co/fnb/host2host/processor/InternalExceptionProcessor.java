package za.co.fnb.host2host.processor;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

import static za.co.fnb.camp.core.utils.ApiResponseUtil.wrapInFailedResponse;

@Slf4j
@Component
@RequiredArgsConstructor
public class InternalExceptionProcessor implements Processor {

    private final AuditProcessor auditProcessor;

    @Override
    public void process(Exchange exchange) {
        Exception cause = exchange.getProperty(Exchange.EXCEPTION_CAUGHT, Exception.class);
        String message = cause != null ? cause.getMessage() : "Unexpected error";
        log.error("Exception caught in route: {}", message, cause);

        var apiErrorResponse = wrapInFailedResponse(message);

        exchange.getMessage().setHeader(Exchange.HTTP_RESPONSE_CODE, HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        exchange.getMessage().setBody(apiErrorResponse);

    }
}