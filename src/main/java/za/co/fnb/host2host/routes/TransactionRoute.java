package za.co.fnb.host2host.routes;


import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.dto.Transaction.AddTransactionRequest;
import za.co.fnb.host2host.dto.Transaction.TransactionApiResponse;
import za.co.fnb.host2host.dto.Transaction.TransactionSingleApiResponse;
import za.co.fnb.host2host.dto.Transaction.UpdateTransactionRequest;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.TransactionService;

@Component
@RequiredArgsConstructor
public class TransactionRoute extends RoutesTemplate {

    private final TransactionService transactionService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "Transaction";

    @Override
    public void configure() throws Exception {
//        super.configure();

        rest("Transactions")
                .description("Transaction Management Endpoint")
                .tag("Transactions")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index")
                .id("getAllTransactions")
                .description("Retrieve all transactions")
                .outType(TransactionApiResponse.class)
                .to("direct:getAllTransactions")

                .get("/view/{id}")
                .id("getTransactionById")
                .description("Retrieve a transaction by ID")
                .param().name("id").type(RestParamType.path).dataType("string").required(true).endParam()
                .outType(TransactionSingleApiResponse.class)
                .to("direct:getTransactionById")

                .post("/add")
                .id("createTransaction")
                .description("Create a new transaction")
                .type(AddTransactionRequest.class)
                .outType(TransactionSingleApiResponse.class)
                .to("direct:createTransaction")

                .put("/update/{id}")
                .id("updateTransaction")
                .description("Update an existing transaction")
                .param().name("id").type(RestParamType.path).dataType("string").required(true).endParam()
                .type(UpdateTransactionRequest.class)
                .outType(TransactionSingleApiResponse.class)
                .to("direct:updateTransaction");


        from("direct:getAllTransactions")
                .routeId("getAllTransactionsRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get All Transactions", page))
                .bean(transactionService, "findAll")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:get-TransactionById")
                .routeId("getTransactionByIdRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Transaction By ID", page))
                .bean(transactionService, "getById(${header.id})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createTransaction")
                .routeId("createTransactionRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create Transaction", page))
                .to("bean-validator://addProductValidator")
                .bean(transactionService, "save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:updateTransaction")
                .routeId("updateTransactionRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Update Transaction", page))
                .bean(transactionService, "update(${header.id}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
