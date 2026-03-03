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
 * OrUpdateCustomerBodyFaxIdsInner
 */

@JsonTypeName("OrUpdateCustomerBody_faxIds_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyFaxIdsInner {

  private String faxId;

  public OrUpdateCustomerBodyFaxIdsInner faxId(String faxId) {
    this.faxId = faxId;
    return this;
  }

  /**
   * The fax (facsimile) number of the customer
   * @return faxId
  */
  @Size(min = 0, max = 17) 
  @Schema(name = "faxId", description = "The fax (facsimile) number of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("faxId")
  public String getFaxId() {
    return faxId;
  }

  public void setFaxId(String faxId) {
    this.faxId = faxId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyFaxIdsInner orUpdateCustomerBodyFaxIdsInner = (OrUpdateCustomerBodyFaxIdsInner) o;
    return Objects.equals(this.faxId, orUpdateCustomerBodyFaxIdsInner.faxId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(faxId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyFaxIdsInner {\n");
    sb.append("    faxId: ").append(toIndentedString(faxId)).append("\n");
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

