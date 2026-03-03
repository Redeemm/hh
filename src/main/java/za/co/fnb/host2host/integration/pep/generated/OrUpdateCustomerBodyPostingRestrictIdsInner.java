package za.co.fnb.host2host.integration.pep.generated;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OrUpdateCustomerBodyPostingRestrictIdsInner
 */

@JsonTypeName("OrUpdateCustomerBody_postingRestrictIds_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyPostingRestrictIdsInner {

  private BigDecimal postingRestrictId;

  public OrUpdateCustomerBodyPostingRestrictIdsInner postingRestrictId(BigDecimal postingRestrictId) {
    this.postingRestrictId = postingRestrictId;
    return this;
  }

  /**
   * Identifies any restrictions for posting entries that are imposed on a Customer
   * minimum: 0
   * maximum: 2
   * @return postingRestrictId
  */
  @Valid @DecimalMin("0") @DecimalMax("2") 
  @Schema(name = "postingRestrictId", description = "Identifies any restrictions for posting entries that are imposed on a Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("postingRestrictId")
  public BigDecimal getPostingRestrictId() {
    return postingRestrictId;
  }

  public void setPostingRestrictId(BigDecimal postingRestrictId) {
    this.postingRestrictId = postingRestrictId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyPostingRestrictIdsInner orUpdateCustomerBodyPostingRestrictIdsInner = (OrUpdateCustomerBodyPostingRestrictIdsInner) o;
    return Objects.equals(this.postingRestrictId, orUpdateCustomerBodyPostingRestrictIdsInner.postingRestrictId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(postingRestrictId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyPostingRestrictIdsInner {\n");
    sb.append("    postingRestrictId: ").append(toIndentedString(postingRestrictId)).append("\n");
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

