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
 * CreatePaymentOrderBodyAccountWithInstitutionAddressesInner
 */

@JsonTypeName("createPaymentOrderBody_accountWithInstitutionAddresses_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyAccountWithInstitutionAddressesInner {

  private String accountWithInstitutionAddress;

  public CreatePaymentOrderBodyAccountWithInstitutionAddressesInner accountWithInstitutionAddress(String accountWithInstitutionAddress) {
    this.accountWithInstitutionAddress = accountWithInstitutionAddress;
    return this;
  }

  /**
   * Contains the additional address lines of the account with institution.
   * @return accountWithInstitutionAddress
  */
  @Size(min = 0, max = 100) 
  @Schema(name = "accountWithInstitutionAddress", description = "Contains the additional address lines of the account with institution.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountWithInstitutionAddress")
  public String getAccountWithInstitutionAddress() {
    return accountWithInstitutionAddress;
  }

  public void setAccountWithInstitutionAddress(String accountWithInstitutionAddress) {
    this.accountWithInstitutionAddress = accountWithInstitutionAddress;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrderBodyAccountWithInstitutionAddressesInner createPaymentOrderBodyAccountWithInstitutionAddressesInner = (CreatePaymentOrderBodyAccountWithInstitutionAddressesInner) o;
    return Objects.equals(this.accountWithInstitutionAddress, createPaymentOrderBodyAccountWithInstitutionAddressesInner.accountWithInstitutionAddress);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accountWithInstitutionAddress);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyAccountWithInstitutionAddressesInner {\n");
    sb.append("    accountWithInstitutionAddress: ").append(toIndentedString(accountWithInstitutionAddress)).append("\n");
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

