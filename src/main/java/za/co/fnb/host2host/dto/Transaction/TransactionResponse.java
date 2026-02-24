package za.co.fnb.host2host.dto.Transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import za.co.fnb.host2host.dto.TransactionBeneficiary.TransactionBeneficiaryResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Schema(description = "Response DTO for Transaction")
public class TransactionResponse {

    @Schema(description = "Unique identifier of the transaction")
    private UUID transactionId;

    @Schema(description = "External transaction reference")
    private String externalTransactionId;

    @Schema(description = "Internal transaction reference")
    private String reference;

    @Schema(description = "Total control sum of all beneficiaries")
    private BigDecimal controlSum;

    @Schema(description = "Number of beneficiary transactions")
    private long noOfTransactions;

    @Schema(description = "Funding institution account ID")
    private UUID institutionAccountId;

    @Schema(description = "Current transaction status")
    private String transactionStatus;

    @Schema(description = "Original transaction payload (XML/JSON)")
    private String payload;

    @Schema(description = "Additional transaction remarks")
    private String remarks;

    @Schema(description = "List of beneficiaries attached to the transaction")
    private List<TransactionBeneficiaryResponse> beneficiaries;

    @Schema(description = "Record creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Record last update timestamp")
    private LocalDateTime lastUpdated;
}
