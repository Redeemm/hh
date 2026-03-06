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
 * CreatePaymentOrderBodyMessageTypeInner
 */

@JsonTypeName("createPaymentOrderBody_messageType_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyMessageTypeInner {

  private String incomingMessageType;

  public CreatePaymentOrderBodyMessageTypeInner incomingMessageType(String incomingMessageType) {
    this.incomingMessageType = incomingMessageType;
    return this;
  }

  /**
   * Indicates the supported message type to be received from the clearing house or the direct participant.
   * @return incomingMessageType
  */
  @Size(min = 0, max = 19) 
  @Schema(name = "incomingMessageType", description = "Indicates the supported message type to be received from the clearing house or the direct participant.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("incomingMessageType")
  public String getIncomingMessageType() {
    return incomingMessageType;
  }

  public void setIncomingMessageType(String incomingMessageType) {
    this.incomingMessageType = incomingMessageType;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrderBodyMessageTypeInner createPaymentOrderBodyMessageTypeInner = (CreatePaymentOrderBodyMessageTypeInner) o;
    return Objects.equals(this.incomingMessageType, createPaymentOrderBodyMessageTypeInner.incomingMessageType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(incomingMessageType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyMessageTypeInner {\n");
    sb.append("    incomingMessageType: ").append(toIndentedString(incomingMessageType)).append("\n");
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

