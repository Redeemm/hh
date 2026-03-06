package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.ScreenHeaderAudit;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * ErrorHeader
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class ErrorHeader {

  private ScreenHeaderAudit audit;

  private String status;

  public ErrorHeader audit(ScreenHeaderAudit audit) {
    this.audit = audit;
    return this;
  }

  /**
   * Get audit
   * @return audit
  */
  @Valid 
  @Schema(name = "audit", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("audit")
  public ScreenHeaderAudit getAudit() {
    return audit;
  }

  public void setAudit(ScreenHeaderAudit audit) {
    this.audit = audit;
  }

  public ErrorHeader status(String status) {
    this.status = status;
    return this;
  }

  /**
   * Status of the API(success/failed)
   * @return status
  */
  
  @Schema(name = "status", description = "Status of the API(success/failed)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("status")
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorHeader errorHeader = (ErrorHeader) o;
    return Objects.equals(this.audit, errorHeader.audit) &&
        Objects.equals(this.status, errorHeader.status);
  }

  @Override
  public int hashCode() {
    return Objects.hash(audit, status);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorHeader {\n");
    sb.append("    audit: ").append(toIndentedString(audit)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

