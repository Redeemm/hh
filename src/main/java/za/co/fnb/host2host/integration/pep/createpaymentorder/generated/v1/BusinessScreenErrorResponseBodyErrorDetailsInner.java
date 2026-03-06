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
 * BusinessScreenErrorResponseBodyErrorDetailsInner
 */

@JsonTypeName("BusinessScreenErrorResponseBody_errorDetails_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class BusinessScreenErrorResponseBodyErrorDetailsInner {

  private String fieldName;

  private String code;

  private String message;

  public BusinessScreenErrorResponseBodyErrorDetailsInner fieldName(String fieldName) {
    this.fieldName = fieldName;
    return this;
  }

  /**
   * The name of the field
   * @return fieldName
  */
  
  @Schema(name = "fieldName", description = "The name of the field", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("fieldName")
  public String getFieldName() {
    return fieldName;
  }

  public void setFieldName(String fieldName) {
    this.fieldName = fieldName;
  }

  public BusinessScreenErrorResponseBodyErrorDetailsInner code(String code) {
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

  public BusinessScreenErrorResponseBodyErrorDetailsInner message(String message) {
    this.message = message;
    return this;
  }

  /**
   * The actual t24 error message for bad requests
   * @return message
  */
  
  @Schema(name = "message", description = "The actual t24 error message for bad requests", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BusinessScreenErrorResponseBodyErrorDetailsInner businessScreenErrorResponseBodyErrorDetailsInner = (BusinessScreenErrorResponseBodyErrorDetailsInner) o;
    return Objects.equals(this.fieldName, businessScreenErrorResponseBodyErrorDetailsInner.fieldName) &&
        Objects.equals(this.code, businessScreenErrorResponseBodyErrorDetailsInner.code) &&
        Objects.equals(this.message, businessScreenErrorResponseBodyErrorDetailsInner.message);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fieldName, code, message);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BusinessScreenErrorResponseBodyErrorDetailsInner {\n");
    sb.append("    fieldName: ").append(toIndentedString(fieldName)).append("\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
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

