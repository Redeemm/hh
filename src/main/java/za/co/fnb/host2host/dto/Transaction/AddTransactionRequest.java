package za.co.fnb.host2host.dto.Transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import za.co.fnb.host2host.dto.TransactionBeneficiary.AddTransactionBeneficiaryRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
public class AddTransactionRequest {
    private String externalTransactionId;

    @NotBlank
    @Schema(description = "Transaction reference", example = "Salary Batch February")
    private String reference;

    @NotNull
    @Positive
    @Schema(description = "Total control sum of all beneficiaries", example = "150000.00")
    private BigDecimal controlSum;

    @NotNull
    @Positive
    @Schema(description = "Number of beneficiary transactions", example = "3")
    private Long noOfTransactions;

    @NotNull
    @Schema(description = "Institution account ID funding the transaction")
    private UUID institutionAccountId;

    @Schema(description = "Optional transaction remarks", example = "Monthly payroll processing")
    private String remarks;

    @NotEmpty
    @Schema(description = "List of beneficiaries")
    private List<AddTransactionBeneficiaryRequest> beneficiaries;
}
