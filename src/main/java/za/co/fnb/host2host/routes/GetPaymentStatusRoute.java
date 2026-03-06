package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.integration.pep.getpaymentstatus.apiconnector.GetPaymentStatusApiConnector;
import za.co.fnb.host2host.integration.pep.getpaymentstatus.generated.v1.GetPaymentStatusDataRequestBody;
import za.co.fnb.host2host.integration.pep.getpaymentstatus.generated.v1.PaymentStatusResponse;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;

@Component
@RequiredArgsConstructor
public class GetPaymentStatusRoute extends RoutesTemplate {

    private final GetPaymentStatusApiConnector getPaymentStatusApiConnector;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "GetPaymentStatus";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("pep")
                .description("PEP Integration Endpoints")
                .tag("PEP")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .post("/payment-status")
                    .id("getPepPaymentStatus")
                    .description("Get payment status from PEP IRIS")
                    .type(GetPaymentStatusDataRequestBody.class)
                    .outType(PaymentStatusResponse.class)
                    .to("direct:getPepPaymentStatus");

        from("direct:getPepPaymentStatus")
                .routeId("getPepPaymentStatusRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get PEP Payment Status", page))
                .bean(getPaymentStatusApiConnector, "getPaymentStatus(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
