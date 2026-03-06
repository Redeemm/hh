package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.PayloadHeaderAudit;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.PayloadHeaderOverride;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PayloadHeader
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class PayloadHeader {

  private PayloadHeaderOverride override;

  private PayloadHeaderAudit audit;

  public PayloadHeader override(PayloadHeaderOverride override) {
    this.override = override;
    return this;
  }

  /**
   * Get override
   * @return override
  */
  @Valid 
  @Schema(name = "override", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("override")
  public PayloadHeaderOverride getOverride() {
    return override;
  }

  public void setOverride(PayloadHeaderOverride override) {
    this.override = override;
  }

  public PayloadHeader audit(PayloadHeaderAudit audit) {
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
  public PayloadHeaderAudit getAudit() {
    return audit;
  }

  public void setAudit(PayloadHeaderAudit audit) {
    this.audit = audit;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PayloadHeader payloadHeader = (PayloadHeader) o;
    return Objects.equals(this.override, payloadHeader.override) &&
        Objects.equals(this.audit, payloadHeader.audit);
  }

  @Override
  public int hashCode() {
    return Objects.hash(override, audit);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PayloadHeader {\n");
    sb.append("    override: ").append(toIndentedString(override)).append("\n");
    sb.append("    audit: ").append(toIndentedString(audit)).append("\n");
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

