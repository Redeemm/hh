package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.integration.pep.getaccountdetails.apiconnector.GetAccountDetailsApiConnector;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.AccountDetailsDataRequestBody;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.AccountDetailsResponse;
import za.co.fnb.host2host.integration.pep.getpaymentstatus.apiconnector.GetPaymentStatusApiConnector;
import za.co.fnb.host2host.integration.pep.getpaymentstatus.generated.v1.GetPaymentStatusDataRequestBody;
import za.co.fnb.host2host.integration.pep.getpaymentstatus.generated.v1.PaymentStatusResponse;
import za.co.fnb.host2host.integration.temenos.createpaymentorder.apiconnector.CreatePaymentOrderApiConnector;
import za.co.fnb.host2host.integration.temenos.createpaymentorder.generated.v1.CreatePaymentOrder;
import za.co.fnb.host2host.integration.temenos.createpaymentorder.generated.v1.PaymentOrderResponse;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;

@Component
@RequiredArgsConstructor
public class PaymentServicesRoute extends RoutesTemplate {

    private final GetPaymentStatusApiConnector getPaymentStatusApiConnector;
    private final GetAccountDetailsApiConnector getAccountDetailsApiConnector;
    private final CreatePaymentOrderApiConnector createPaymentOrderApiConnector;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "PaymentServices";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("payment-services")
                .description("Payment Services Integration Endpoints")
                .tag("Payment Services")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .post("/payment-status")
                    .id("getPepPaymentStatus")
                    .description("Get payment status from PEP IRIS")
                    .type(GetPaymentStatusDataRequestBody.class)
                    .outType(PaymentStatusResponse.class)
                    .to("direct:getPepPaymentStatus")

                .post("/account-details")
                    .id("getPepAccountDetails")
                    .description("Get account details from PEP IRIS")
                    .type(AccountDetailsDataRequestBody.class)
                    .outType(AccountDetailsResponse.class)
                    .to("direct:getPepAccountDetails")

                .post("/create-payment-order")
                    .id("createTemenosPaymentOrder")
                    .description("Create a payment order via Temenos")
                    .type(CreatePaymentOrder.class)
                    .outType(Object.class)
                    .to("direct:createTemenosPaymentOrder");


        from("direct:getPepPaymentStatus")
                .routeId("getPepPaymentStatusRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get PEP Payment Status", page))
                .bean(getPaymentStatusApiConnector, "getPaymentStatus(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getPepAccountDetails")
                .routeId("getPepAccountDetailsRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get PEP Account Details", page))
                .bean(getAccountDetailsApiConnector, "getAccountDetails(${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createTemenosPaymentOrder")
                .routeId("createTemenosPaymentOrderRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create Temenos Payment Order", page))
                .bean(createPaymentOrderApiConnector, "createPaymentOrder(${body})")
//                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
