package za.co.fnb.host2host.integration.temenos.createpaymentorder.generated.v1;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.media.Schema;


import jakarta.annotation.Generated;

/**
 * PaymentOrder
 */

@Schema(name = "createPaymentOrder", description = "PaymentOrder")
@JsonTypeName("createPaymentOrder")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrder {

  private PayloadHeader header;

  private CreatePaymentOrderBody body;

  public CreatePaymentOrder header(PayloadHeader header) {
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
  public PayloadHeader getHeader() {
    return header;
  }

  public void setHeader(PayloadHeader header) {
    this.header = header;
  }

  public CreatePaymentOrder body(CreatePaymentOrderBody body) {
    this.body = body;
    return this;
  }

  /**
   * Get body
   * @return body
  */
  @Valid 
  @Schema(name = "body", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("body")
  public CreatePaymentOrderBody getBody() {
    return body;
  }

  public void setBody(CreatePaymentOrderBody body) {
    this.body = body;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrder createPaymentOrder = (CreatePaymentOrder) o;
    return Objects.equals(this.header, createPaymentOrder.header) &&
        Objects.equals(this.body, createPaymentOrder.body);
  }

  @Override
  public int hashCode() {
    return Objects.hash(header, body);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrder {\n");
    sb.append("    header: ").append(toIndentedString(header)).append("\n");
    sb.append("    body: ").append(toIndentedString(body)).append("\n");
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

