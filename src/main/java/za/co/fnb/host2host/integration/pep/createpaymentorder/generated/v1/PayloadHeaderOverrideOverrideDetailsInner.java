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
 * PayloadHeaderOverrideOverrideDetailsInner
 */

@JsonTypeName("PayloadHeader_override_overrideDetails_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class PayloadHeaderOverrideOverrideDetailsInner {

  private String id;

  private String description;

  private String code;

  private String responseCode;

  public PayloadHeaderOverrideOverrideDetailsInner id(String id) {
    this.id = id;
    return this;
  }

  /**
   * The identifier of the override.
   * @return id
  */
  
  @Schema(name = "id", description = "The identifier of the override.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public PayloadHeaderOverrideOverrideDetailsInner description(String description) {
    this.description = description;
    return this;
  }

  /**
   * The actual override message.
   * @return description
  */
  
  @Schema(name = "description", description = "The actual override message.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public PayloadHeaderOverrideOverrideDetailsInner code(String code) {
    this.code = code;
    return this;
  }

  /**
   * The code related to override message.
   * @return code
  */
  
  @Schema(name = "code", description = "The code related to override message.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public PayloadHeaderOverrideOverrideDetailsInner responseCode(String responseCode) {
    this.responseCode = responseCode;
    return this;
  }

  /**
   * The user input to accept/reject the override.
   * @return responseCode
  */
  
  @Schema(name = "responseCode", description = "The user input to accept/reject the override.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("responseCode")
  public String getResponseCode() {
    return responseCode;
  }

  public void setResponseCode(String responseCode) {
    this.responseCode = responseCode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PayloadHeaderOverrideOverrideDetailsInner payloadHeaderOverrideOverrideDetailsInner = (PayloadHeaderOverrideOverrideDetailsInner) o;
    return Objects.equals(this.id, payloadHeaderOverrideOverrideDetailsInner.id) &&
        Objects.equals(this.description, payloadHeaderOverrideOverrideDetailsInner.description) &&
        Objects.equals(this.code, payloadHeaderOverrideOverrideDetailsInner.code) &&
        Objects.equals(this.responseCode, payloadHeaderOverrideOverrideDetailsInner.responseCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, description, code, responseCode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PayloadHeaderOverrideOverrideDetailsInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    responseCode: ").append(toIndentedString(responseCode)).append("\n");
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

