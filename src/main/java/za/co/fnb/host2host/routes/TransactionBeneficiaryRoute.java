package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.TransactionBeneficiary.AddTransactionBeneficiaryRequest;
import za.co.fnb.host2host.dto.TransactionBeneficiary.TransactionBeneficiarySingleApiResponse;
import za.co.fnb.host2host.dto.TransactionBeneficiary.UpdateTransactionBeneficiaryRequest;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.dto.Transaction.AddTransactionRequest;
import za.co.fnb.host2host.dto.Transaction.TransactionApiResponse;
import za.co.fnb.host2host.dto.Transaction.TransactionSingleApiResponse;
import za.co.fnb.host2host.dto.Transaction.UpdateTransactionRequest;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.TransactionBeneficiaryService;

@Component
@RequiredArgsConstructor
public class TransactionBeneficiaryRoute extends RoutesTemplate {

    private final TransactionBeneficiaryService transactionBeneficiaryService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "TransactionBeneficiary";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("TransactionBeneficiary")
                .description("Transaction Beneficiary Management Endpoint")
                .tag("TransactionBeneficiary")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index")
                .id("getAllTransactionBeneficiaries")
                .description("Retrieve all transaction Beneficiaries")
                .outType(TransactionApiResponse.class)
                .to("direct:getAllTransactionBeneficiaries")

                .get("/view/{id}")
                .id("getTransactionBeneficiaryById")
                .description("Retrieve a transaction Beneficiary by ID")
                .param().name("id").type(RestParamType.path).dataType("string").required(true).endParam()
                .outType(TransactionBeneficiarySingleApiResponse.class)
                .to("direct:getTransactionById")

                .post("/add")
                .id("createTransactionBeneficiary")
                .description("Create a new transaction Beneficiary")
                .type(AddTransactionBeneficiaryRequest.class)
                .outType(TransactionBeneficiarySingleApiResponse.class)
                .to("direct:createTransactionBeneficiary")

                .put("/update/{id}")
                .id("updateTransactionBeneficiary")
                .description("Update an existing transaction Beneficiary")
                .param().name("id").type(RestParamType.path).dataType("string").required(true).endParam()
                .type(UpdateTransactionBeneficiaryRequest.class)
                .outType(TransactionBeneficiarySingleApiResponse.class)
                .to("direct:updateTransactionBeneficiary");


        from("direct:getAllTransactionBeneficiaries")
                .routeId("getAllTransactionBeneficiaryRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get All TransactionBeneficiaries", page))
                .bean(transactionBeneficiaryService, "findAll")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getTransactionBeneficiaryById")
                .routeId("getTransactionBeneficiaryByIdRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get TransactionBeneficiary By ID", page))
                .bean(transactionBeneficiaryService, "getById(${header.id})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createTransactionBeneficiary")
                .routeId("createTransactionBeneficiaryRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create TransactionBeneficiary", page))
                .to("bean-validator://addProductValidator")
                .bean(transactionBeneficiaryService, "save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:updateTransaction")
                .routeId("updateTransactionBeneficiaryRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Update TransactionBeneficiary", page))
                .bean(transactionBeneficiaryService, "update(${header.id}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
