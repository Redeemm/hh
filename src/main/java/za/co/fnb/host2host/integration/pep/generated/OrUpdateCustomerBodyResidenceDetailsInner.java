package za.co.fnb.host2host.integration.pep.generated;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OrUpdateCustomerBodyResidenceDetailsInner
 */

@JsonTypeName("OrUpdateCustomerBody_residenceDetails_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyResidenceDetailsInner {

  private String residenceStatus;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate residenceSince;

  private String residenceType;

  private BigDecimal residenceValue;

  private BigDecimal residenceMortgageValue;

  public OrUpdateCustomerBodyResidenceDetailsInner residenceStatus(String residenceStatus) {
    this.residenceStatus = residenceStatus;
    return this;
  }

  /**
   * Residence Status of the Customer for CRM purpose like Owner, Tenant, Householder, Nester etc.
   * @return residenceStatus
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "residenceStatus", description = "Residence Status of the Customer for CRM purpose like Owner, Tenant, Householder, Nester etc.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("residenceStatus")
  public String getResidenceStatus() {
    return residenceStatus;
  }

  public void setResidenceStatus(String residenceStatus) {
    this.residenceStatus = residenceStatus;
  }

  public OrUpdateCustomerBodyResidenceDetailsInner residenceSince(LocalDate residenceSince) {
    this.residenceSince = residenceSince;
    return this;
  }

  /**
   * The date since the user has obtained the residence.
   * @return residenceSince
  */
  @Valid 
  @Schema(name = "residenceSince", description = "The date since the user has obtained the residence.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("residenceSince")
  public LocalDate getResidenceSince() {
    return residenceSince;
  }

  public void setResidenceSince(LocalDate residenceSince) {
    this.residenceSince = residenceSince;
  }

  public OrUpdateCustomerBodyResidenceDetailsInner residenceType(String residenceType) {
    this.residenceType = residenceType;
    return this;
  }

  /**
   * Residence type of the customer like Farmhouse, Independent house, Residential Apartment, Serviced Apartments
   * @return residenceType
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "residenceType", description = "Residence type of the customer like Farmhouse, Independent house, Residential Apartment, Serviced Apartments", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("residenceType")
  public String getResidenceType() {
    return residenceType;
  }

  public void setResidenceType(String residenceType) {
    this.residenceType = residenceType;
  }

  public OrUpdateCustomerBodyResidenceDetailsInner residenceValue(BigDecimal residenceValue) {
    this.residenceValue = residenceValue;
    return this;
  }

  /**
   * Market Value of the customer's residence
   * minimum: 0
   * maximum: 19
   * @return residenceValue
  */
  @Valid @DecimalMin("0") @DecimalMax("19") 
  @Schema(name = "residenceValue", description = "Market Value of the customer's residence", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("residenceValue")
  public BigDecimal getResidenceValue() {
    return residenceValue;
  }

  public void setResidenceValue(BigDecimal residenceValue) {
    this.residenceValue = residenceValue;
  }

  public OrUpdateCustomerBodyResidenceDetailsInner residenceMortgageValue(BigDecimal residenceMortgageValue) {
    this.residenceMortgageValue = residenceMortgageValue;
    return this;
  }

  /**
   * Mortgage value of the residence property of the customer
   * minimum: 0
   * maximum: 19
   * @return residenceMortgageValue
  */
  @Valid @DecimalMin("0") @DecimalMax("19") 
  @Schema(name = "residenceMortgageValue", description = "Mortgage value of the residence property of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("residenceMortgageValue")
  public BigDecimal getResidenceMortgageValue() {
    return residenceMortgageValue;
  }

  public void setResidenceMortgageValue(BigDecimal residenceMortgageValue) {
    this.residenceMortgageValue = residenceMortgageValue;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyResidenceDetailsInner orUpdateCustomerBodyResidenceDetailsInner = (OrUpdateCustomerBodyResidenceDetailsInner) o;
    return Objects.equals(this.residenceStatus, orUpdateCustomerBodyResidenceDetailsInner.residenceStatus) &&
        Objects.equals(this.residenceSince, orUpdateCustomerBodyResidenceDetailsInner.residenceSince) &&
        Objects.equals(this.residenceType, orUpdateCustomerBodyResidenceDetailsInner.residenceType) &&
        Objects.equals(this.residenceValue, orUpdateCustomerBodyResidenceDetailsInner.residenceValue) &&
        Objects.equals(this.residenceMortgageValue, orUpdateCustomerBodyResidenceDetailsInner.residenceMortgageValue);
  }

  @Override
  public int hashCode() {
    return Objects.hash(residenceStatus, residenceSince, residenceType, residenceValue, residenceMortgageValue);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyResidenceDetailsInner {\n");
    sb.append("    residenceStatus: ").append(toIndentedString(residenceStatus)).append("\n");
    sb.append("    residenceSince: ").append(toIndentedString(residenceSince)).append("\n");
    sb.append("    residenceType: ").append(toIndentedString(residenceType)).append("\n");
    sb.append("    residenceValue: ").append(toIndentedString(residenceValue)).append("\n");
    sb.append("    residenceMortgageValue: ").append(toIndentedString(residenceMortgageValue)).append("\n");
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

