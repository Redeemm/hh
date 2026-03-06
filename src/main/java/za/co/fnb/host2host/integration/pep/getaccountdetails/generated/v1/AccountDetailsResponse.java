package za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.AccountDetailsResponseBodyInner;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.QueryHeader;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * AccountDetailsResponse
 */

@Schema(name = "AccountDetailsResponse", description = "AccountDetailsResponse")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T11:17:45.197619Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class AccountDetailsResponse {

  private QueryHeader header;

  @Valid
  private List<@Valid AccountDetailsResponseBodyInner> body = new ArrayList<>();

  public AccountDetailsResponse header(QueryHeader header) {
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
  public QueryHeader getHeader() {
    return header;
  }

  public void setHeader(QueryHeader header) {
    this.header = header;
  }

  public AccountDetailsResponse body(List<@Valid AccountDetailsResponseBodyInner> body) {
    this.body = body;
    return this;
  }

  public AccountDetailsResponse addBodyItem(AccountDetailsResponseBodyInner bodyItem) {
    if (this.body == null) {
      this.body = new ArrayList<>();
    }
    this.body.add(bodyItem);
    return this;
  }

  /**
   * Get body
   * @return body
  */
  @Valid 
  @Schema(name = "body", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("body")
  public List<@Valid AccountDetailsResponseBodyInner> getBody() {
    return body;
  }

  public void setBody(List<@Valid AccountDetailsResponseBodyInner> body) {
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
    AccountDetailsResponse accountDetailsResponse = (AccountDetailsResponse) o;
    return Objects.equals(this.header, accountDetailsResponse.header) &&
        Objects.equals(this.body, accountDetailsResponse.body);
  }

  @Override
  public int hashCode() {
    return Objects.hash(header, body);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AccountDetailsResponse {\n");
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

