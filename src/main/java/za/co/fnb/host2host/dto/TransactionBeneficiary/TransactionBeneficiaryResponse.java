package za.co.fnb.host2host.dto.TransactionBeneficiary;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Schema(description = "Response DTO for Transaction Beneficiary")
public class TransactionBeneficiaryResponse {

    @Schema(description = "Unique identifier of the beneficiary")
    private UUID beneficiaryId;

    @Schema(description = "Beneficiary account number")
    private String benAccountNo;

    @Schema(description = "Beneficiary full name")
    private String benName;

    @Schema(description = "Beneficiary bank name")
    private String benBankName;

    @Schema(description = "Beneficiary account country code (ISO)")
    private String benAccountCountry;

    @Schema(description = "Amount allocated to beneficiary")
    private BigDecimal amount;

    @Schema(description = "Bank name")
    private String bankName;

    @Schema(description = "Bank Identifier Code (BIC/SWIFT)")
    private String bic;

    @Schema(description = "Payment reference for the beneficiary")
    private String reference;

    @Schema(description = "Record creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Record last update timestamp")
    private LocalDateTime lastUpdated;
}
