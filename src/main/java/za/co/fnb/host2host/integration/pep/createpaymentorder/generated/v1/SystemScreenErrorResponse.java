package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.ErrorHeader;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.OverrideBody;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.SystemScreenErrorResponseBody;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SystemScreenErrorResponse
 */

@Schema(name = "SystemScreenErrorResponse", description = "SystemScreenErrorResponse")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class SystemScreenErrorResponse {

  private ErrorHeader header;

  private SystemScreenErrorResponseBody error;

  private OverrideBody override;

  public SystemScreenErrorResponse header(ErrorHeader header) {
    this.header = header;
    return this;
  }

  /**
   * Get header
   * @return header
  */
  @Valid 
  @Schema(name = "header", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("header")
  public ErrorHeader getHeader() {
    return header;
  }

  public void setHeader(ErrorHeader header) {
    this.header = header;
  }

  public SystemScreenErrorResponse error(SystemScreenErrorResponseBody error) {
    this.error = error;
    return this;
  }

  /**
   * Get error
   * @return error
  */
  @Valid 
  @Schema(name = "error", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("error")
  public SystemScreenErrorResponseBody getError() {
    return error;
  }

  public void setError(SystemScreenErrorResponseBody error) {
    this.error = error;
  }

  public SystemScreenErrorResponse override(OverrideBody override) {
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
  public OverrideBody getOverride() {
    return override;
  }

  public void setOverride(OverrideBody override) {
    this.override = override;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SystemScreenErrorResponse systemScreenErrorResponse = (SystemScreenErrorResponse) o;
    return Objects.equals(this.header, systemScreenErrorResponse.header) &&
        Objects.equals(this.error, systemScreenErrorResponse.error) &&
        Objects.equals(this.override, systemScreenErrorResponse.override);
  }

  @Override
  public int hashCode() {
    return Objects.hash(header, error, override);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SystemScreenErrorResponse {\n");
    sb.append("    header: ").append(toIndentedString(header)).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    override: ").append(toIndentedString(override)).append("\n");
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

