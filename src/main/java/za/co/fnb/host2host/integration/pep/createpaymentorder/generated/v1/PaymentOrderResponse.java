package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.PaymentOrderResponseBody;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.ScreenHeader;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PaymentOrderResponse
 */

@Schema(name = "PaymentOrderResponse", description = "PaymentOrderResponse")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class PaymentOrderResponse {

  private ScreenHeader header;

  private PaymentOrderResponseBody body;

  public PaymentOrderResponse header(ScreenHeader header) {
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
  public ScreenHeader getHeader() {
    return header;
  }

  public void setHeader(ScreenHeader header) {
    this.header = header;
  }

  public PaymentOrderResponse body(PaymentOrderResponseBody body) {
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
  public PaymentOrderResponseBody getBody() {
    return body;
  }

  public void setBody(PaymentOrderResponseBody body) {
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
    PaymentOrderResponse paymentOrderResponse = (PaymentOrderResponse) o;
    return Objects.equals(this.header, paymentOrderResponse.header) &&
        Objects.equals(this.body, paymentOrderResponse.body);
  }

  @Override
  public int hashCode() {
    return Objects.hash(header, body);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaymentOrderResponse {\n");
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

