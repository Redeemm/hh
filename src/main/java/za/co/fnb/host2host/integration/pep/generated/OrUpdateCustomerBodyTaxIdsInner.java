package za.co.fnb.host2host.integration.pep.generated;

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
 * OrUpdateCustomerBodyTaxIdsInner
 */

@JsonTypeName("OrUpdateCustomerBody_taxIds_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyTaxIdsInner {

  private String taxId;

  public OrUpdateCustomerBodyTaxIdsInner taxId(String taxId) {
    this.taxId = taxId;
    return this;
  }

  /**
   * Holds the Customer's TAX/SSN Id.
   * @return taxId
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "taxId", description = "Holds the Customer's TAX/SSN Id.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("taxId")
  public String getTaxId() {
    return taxId;
  }

  public void setTaxId(String taxId) {
    this.taxId = taxId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyTaxIdsInner orUpdateCustomerBodyTaxIdsInner = (OrUpdateCustomerBodyTaxIdsInner) o;
    return Objects.equals(this.taxId, orUpdateCustomerBodyTaxIdsInner.taxId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(taxId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyTaxIdsInner {\n");
    sb.append("    taxId: ").append(toIndentedString(taxId)).append("\n");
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

