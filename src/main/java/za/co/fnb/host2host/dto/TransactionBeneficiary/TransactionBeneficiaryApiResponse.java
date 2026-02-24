package za.co.fnb.host2host.dto.TransactionBeneficiary;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.model.TransactionBeneficiary;

import java.util.List;

@Schema(
        description = "API Response for single Transaction Beneficiary operation",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-17T11:00:00",
                  "data": {
                    "beneficiaryId": "c11d2e33-4567-4abc-8def-111111111111",
                    "benAccountNo": "0123456789",
                    "benName": "John Doe",
                    "benBankName": "ABC Bank",
                    "benAccountCountry": "GH",
                    "amount": 50000.00,
                    "bankName": "ABC Bank",
                    "bic": "ABCGHACX",
                    "reference": "Salary Payment",
                    "createdAt": "2026-02-17T10:25:00",
                    "lastUpdated": "2026-02-17T10:28:00"
                  }
                }
                """
)
public class TransactionBeneficiaryApiResponse extends ApiResponse<List<TransactionBeneficiary>> {

}
