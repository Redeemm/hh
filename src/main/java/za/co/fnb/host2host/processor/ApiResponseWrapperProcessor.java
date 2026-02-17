package za.co.fnb.host2host.processor;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;

import java.util.Collection;
import java.util.List;

import static za.co.fnb.camp.core.utils.ApiResponseUtil.wrapInSuccessResponse;

@Component
public class ApiResponseWrapperProcessor implements Processor {

    @Override
    public void process(Exchange exchange) {

        if (exchange.getProperty(Exchange.EXCEPTION_CAUGHT) != null) {
            return;
        }

        Object body = exchange.getMessage().getBody();
        ApiResponse<Object> wrapped = wrapInSuccessResponse("SUCCESS", body);
        exchange.getMessage().setBody(wrapped);
    }
}
