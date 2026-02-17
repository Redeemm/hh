package za.co.fnb.host2host.processor;

import lombok.RequiredArgsConstructor;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.apache.camel.component.bean.validator.BeanValidationException;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

import static za.co.fnb.camp.core.utils.ApiResponseUtil.wrapInFailedResponse;

@Component
@RequiredArgsConstructor
public class BeanValidationErrorProcessor implements Processor {

    private final AuditProcessor auditProcessor;

    @Override
    public void process(Exchange exchange) throws Exception {

        BeanValidationException exception =
                exchange.getProperty(Exchange.EXCEPTION_CAUGHT, BeanValidationException.class);

        String validationMessage = exception.getConstraintViolations()
                .stream()
                .map(v -> v.getPropertyPath() + " " + v.getMessage())
                .collect(Collectors.joining(", "));

        var response = wrapInFailedResponse(validationMessage);

        exchange.getMessage().setHeader(Exchange.HTTP_RESPONSE_CODE, 400);
        exchange.getMessage().setBody(response);

    }
}

