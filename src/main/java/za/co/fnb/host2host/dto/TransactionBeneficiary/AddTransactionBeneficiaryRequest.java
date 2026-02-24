package za.co.fnb.host2host.dto.TransactionBeneficiary;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Schema(description = "Request payload for creating a Transaction Beneficiary")
public class AddTransactionBeneficiaryRequest {

//    @NotBlank(message = "TransactionalId is required")
//    private UUID transactionId;
    @NotBlank
    private String benAccountNo;

    @NotBlank
    private String benName;

    @NotBlank
    private String benBankName;

    @NotBlank
    private String benAccountCountry;

    @NotNull
    @Positive
    private BigDecimal amount;

    private String bankName;

    private String bic;

    private String reference;
}
