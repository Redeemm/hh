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
 * OrUpdateCustomerBodyOtherNationalityIdsInner
 */

@JsonTypeName("OrUpdateCustomerBody_otherNationalityIds_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyOtherNationalityIdsInner {

  private String otherNationalityId;

  public OrUpdateCustomerBodyOtherNationalityIdsInner otherNationalityId(String otherNationalityId) {
    this.otherNationalityId = otherNationalityId;
    return this;
  }

  /**
   * Other Nationality of the Customer
   * @return otherNationalityId
  */
  @Size(min = 0, max = 9) 
  @Schema(name = "otherNationalityId", description = "Other Nationality of the Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("otherNationalityId")
  public String getOtherNationalityId() {
    return otherNationalityId;
  }

  public void setOtherNationalityId(String otherNationalityId) {
    this.otherNationalityId = otherNationalityId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyOtherNationalityIdsInner orUpdateCustomerBodyOtherNationalityIdsInner = (OrUpdateCustomerBodyOtherNationalityIdsInner) o;
    return Objects.equals(this.otherNationalityId, orUpdateCustomerBodyOtherNationalityIdsInner.otherNationalityId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(otherNationalityId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyOtherNationalityIdsInner {\n");
    sb.append("    otherNationalityId: ").append(toIndentedString(otherNationalityId)).append("\n");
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

