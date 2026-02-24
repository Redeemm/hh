package za.co.fnb.host2host.dto.Transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import za.co.fnb.host2host.dto.TransactionBeneficiary.UpdateTransactionBeneficiaryRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@Schema(description = "Request payload for updating an existing Transaction")
public class UpdateTransactionRequest {

    @NotNull
    private UUID transactionId;

    private String reference;

    private BigDecimal controlSum;

    private Long noOfTransactions;

    private UUID institutionAccountId;

    private String remarks;

    private String transactionStatus;

    private List<UpdateTransactionBeneficiaryRequest> beneficiaries;
}
