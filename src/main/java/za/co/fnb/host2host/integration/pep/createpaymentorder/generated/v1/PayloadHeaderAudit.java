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
 * PayloadHeaderAudit
 */

@JsonTypeName("PayloadHeader_audit")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class PayloadHeaderAudit {

  private String versionNumber;

  public PayloadHeaderAudit versionNumber(String versionNumber) {
    this.versionNumber = versionNumber;
    return this;
  }

  /**
   * The CURR.NO. of the record
   * @return versionNumber
  */
  
  @Schema(name = "versionNumber", description = "The CURR.NO. of the record", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("versionNumber")
  public String getVersionNumber() {
    return versionNumber;
  }

  public void setVersionNumber(String versionNumber) {
    this.versionNumber = versionNumber;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PayloadHeaderAudit payloadHeaderAudit = (PayloadHeaderAudit) o;
    return Objects.equals(this.versionNumber, payloadHeaderAudit.versionNumber);
  }

  @Override
  public int hashCode() {
    return Objects.hash(versionNumber);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PayloadHeaderAudit {\n");
    sb.append("    versionNumber: ").append(toIndentedString(versionNumber)).append("\n");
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

