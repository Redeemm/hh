package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OverrideBodyOverrideDetailsInner
 */

@JsonTypeName("overrideBody_overrideDetails_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OverrideBodyOverrideDetailsInner {

  private String id;

  private String description;

  private String code;

  @Valid
  private List<String> options = new ArrayList<>();

  private String type;

  public OverrideBodyOverrideDetailsInner id(String id) {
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

  public OverrideBodyOverrideDetailsInner description(String description) {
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

  public OverrideBodyOverrideDetailsInner code(String code) {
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

  public OverrideBodyOverrideDetailsInner options(List<String> options) {
    this.options = options;
    return this;
  }

  public OverrideBodyOverrideDetailsInner addOptionsItem(String optionsItem) {
    if (this.options == null) {
      this.options = new ArrayList<>();
    }
    this.options.add(optionsItem);
    return this;
  }

  /**
   * The usable options for the override.
   * @return options
  */
  
  @Schema(name = "options", description = "The usable options for the override.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("options")
  public List<String> getOptions() {
    return options;
  }

  public void setOptions(List<String> options) {
    this.options = options;
  }

  public OverrideBodyOverrideDetailsInner type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The type of the override.
   * @return type
  */
  
  @Schema(name = "type", description = "The type of the override.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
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
    OverrideBodyOverrideDetailsInner overrideBodyOverrideDetailsInner = (OverrideBodyOverrideDetailsInner) o;
    return Objects.equals(this.id, overrideBodyOverrideDetailsInner.id) &&
        Objects.equals(this.description, overrideBodyOverrideDetailsInner.description) &&
        Objects.equals(this.code, overrideBodyOverrideDetailsInner.code) &&
        Objects.equals(this.options, overrideBodyOverrideDetailsInner.options) &&
        Objects.equals(this.type, overrideBodyOverrideDetailsInner.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, description, code, options, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OverrideBodyOverrideDetailsInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    options: ").append(toIndentedString(options)).append("\n");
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

