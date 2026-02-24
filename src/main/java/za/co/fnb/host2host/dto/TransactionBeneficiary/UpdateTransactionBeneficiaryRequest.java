package za.co.fnb.host2host.dto.TransactionBeneficiary;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Schema(description = "Request payload for updating a Transaction Beneficiary")
public class UpdateTransactionBeneficiaryRequest {

    private UUID beneficiaryId;

    private String benAccountNo;

    private String benName;

    private String benBankName;

    private String benAccountCountry;

    private BigDecimal amount;

    private String bankName;

    private String bic;

    private String reference;
}
