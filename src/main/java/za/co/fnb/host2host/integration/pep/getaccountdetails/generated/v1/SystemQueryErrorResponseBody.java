package za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SystemQueryErrorResponseBody
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T11:17:45.197619Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class SystemQueryErrorResponseBody {

  private String code;

  private String message;

  private String type;

  public SystemQueryErrorResponseBody code(String code) {
    this.code = code;
    return this;
  }

  /**
   * The identifier of the error message
   * @return code
  */
  
  @Schema(name = "code", description = "The identifier of the error message", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public SystemQueryErrorResponseBody message(String message) {
    this.message = message;
    return this;
  }

  /**
   * The actual Transact error message caused by server
   * @return message
  */
  
  @Schema(name = "message", description = "The actual Transact error message caused by server", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public SystemQueryErrorResponseBody type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The identifier of error type: System
   * @return type
  */
  
  @Schema(name = "type", description = "The identifier of error type: System", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SystemQueryErrorResponseBody systemQueryErrorResponseBody = (SystemQueryErrorResponseBody) o;
    return Objects.equals(this.code, systemQueryErrorResponseBody.code) &&
        Objects.equals(this.message, systemQueryErrorResponseBody.message) &&
        Objects.equals(this.type, systemQueryErrorResponseBody.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, message, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SystemQueryErrorResponseBody {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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

