package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * CreatePaymentOrderBodyBeneficiaryAddressesInner
 */

@JsonTypeName("createPaymentOrderBody_beneficiaryAddresses_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyBeneficiaryAddressesInner {

  private String beneficiaryAddress;

  public CreatePaymentOrderBodyBeneficiaryAddressesInner beneficiaryAddress(String beneficiaryAddress) {
    this.beneficiaryAddress = beneficiaryAddress;
    return this;
  }

  /**
   * The address of the Beneficiary if the customer number of the Beneficiary is not known
   * @return beneficiaryAddress
  */
  @Size(min = 0, max = 100) 
  @Schema(name = "beneficiaryAddress", description = "The address of the Beneficiary if the customer number of the Beneficiary is not known", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryAddress")
  public String getBeneficiaryAddress() {
    return beneficiaryAddress;
  }

  public void setBeneficiaryAddress(String beneficiaryAddress) {
    this.beneficiaryAddress = beneficiaryAddress;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrderBodyBeneficiaryAddressesInner createPaymentOrderBodyBeneficiaryAddressesInner = (CreatePaymentOrderBodyBeneficiaryAddressesInner) o;
    return Objects.equals(this.beneficiaryAddress, createPaymentOrderBodyBeneficiaryAddressesInner.beneficiaryAddress);
  }

  @Override
  public int hashCode() {
    return Objects.hash(beneficiaryAddress);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyBeneficiaryAddressesInner {\n");
    sb.append("    beneficiaryAddress: ").append(toIndentedString(beneficiaryAddress)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

