package za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.ErrorHeader;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.SystemQueryErrorResponseBody;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SystemQueryErrorResponse
 */

@Schema(name = "SystemQueryErrorResponse", description = "SystemQueryErrorResponse")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T11:17:45.197619Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class SystemQueryErrorResponse {

  private ErrorHeader header;

  private SystemQueryErrorResponseBody error;

  public SystemQueryErrorResponse header(ErrorHeader header) {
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

  public SystemQueryErrorResponse error(SystemQueryErrorResponseBody error) {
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
  public SystemQueryErrorResponseBody getError() {
    return error;
  }

  public void setError(SystemQueryErrorResponseBody error) {
    this.error = error;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SystemQueryErrorResponse systemQueryErrorResponse = (SystemQueryErrorResponse) o;
    return Objects.equals(this.header, systemQueryErrorResponse.header) &&
        Objects.equals(this.error, systemQueryErrorResponse.error);
  }

  @Override
  public int hashCode() {
    return Objects.hash(header, error);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SystemQueryErrorResponse {\n");
    sb.append("    header: ").append(toIndentedString(header)).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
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

