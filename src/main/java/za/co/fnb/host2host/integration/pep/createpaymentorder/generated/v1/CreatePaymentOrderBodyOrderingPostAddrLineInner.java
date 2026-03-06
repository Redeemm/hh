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
 * CreatePaymentOrderBodyOrderingPostAddrLineInner
 */

@JsonTypeName("createPaymentOrderBody_orderingPostAddrLine_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyOrderingPostAddrLineInner {

  private String debtorAddress;

  public CreatePaymentOrderBodyOrderingPostAddrLineInner debtorAddress(String debtorAddress) {
    this.debtorAddress = debtorAddress;
    return this;
  }

  /**
   * Debtor address details
   * @return debtorAddress
  */
  @Size(min = 0, max = 70) 
  @Schema(name = "debtorAddress", description = "Debtor address details", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("debtorAddress")
  public String getDebtorAddress() {
    return debtorAddress;
  }

  public void setDebtorAddress(String debtorAddress) {
    this.debtorAddress = debtorAddress;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrderBodyOrderingPostAddrLineInner createPaymentOrderBodyOrderingPostAddrLineInner = (CreatePaymentOrderBodyOrderingPostAddrLineInner) o;
    return Objects.equals(this.debtorAddress, createPaymentOrderBodyOrderingPostAddrLineInner.debtorAddress);
  }

  @Override
  public int hashCode() {
    return Objects.hash(debtorAddress);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyOrderingPostAddrLineInner {\n");
    sb.append("    debtorAddress: ").append(toIndentedString(debtorAddress)).append("\n");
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

