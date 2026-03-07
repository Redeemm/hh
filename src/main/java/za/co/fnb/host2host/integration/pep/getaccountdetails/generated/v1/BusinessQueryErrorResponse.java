package za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.BusinessQueryErrorResponseBody;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.ErrorHeader;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * BusinessQueryErrorResponse
 */

@Schema(name = "BusinessQueryErrorResponse", description = "BusinessQueryErrorResponse")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T11:17:45.197619Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class BusinessQueryErrorResponse {

  private ErrorHeader header;

  private BusinessQueryErrorResponseBody error;

  public BusinessQueryErrorResponse header(ErrorHeader header) {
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

  public BusinessQueryErrorResponse error(BusinessQueryErrorResponseBody error) {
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
  public BusinessQueryErrorResponseBody getError() {
    return error;
  }

  public void setError(BusinessQueryErrorResponseBody error) {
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
    BusinessQueryErrorResponse businessQueryErrorResponse = (BusinessQueryErrorResponse) o;
    return Objects.equals(this.header, businessQueryErrorResponse.header) &&
        Objects.equals(this.error, businessQueryErrorResponse.error);
  }

  @Override
  public int hashCode() {
    return Objects.hash(header, error);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BusinessQueryErrorResponse {\n");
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

