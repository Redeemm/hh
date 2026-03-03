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
 * OrUpdateCustomerBodyEmployDetailsInner
 */

@JsonTypeName("OrUpdateCustomerBody_employDetails_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyEmployDetailsInner {

  private String employStatus;

  private String occupation;

  private String employJobTitle;

  private String employerName;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate employStartDate;

  private String salaryCurrency;

  private BigDecimal salaryAmount;

  public OrUpdateCustomerBodyEmployDetailsInner employStatus(String employStatus) {
    this.employStatus = employStatus;
    return this;
  }

  /**
   * Employment status of the customer
   * @return employStatus
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "employStatus", description = "Employment status of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("employStatus")
  public String getEmployStatus() {
    return employStatus;
  }

  public void setEmployStatus(String employStatus) {
    this.employStatus = employStatus;
  }

  public OrUpdateCustomerBodyEmployDetailsInner occupation(String occupation) {
    this.occupation = occupation;
    return this;
  }

  /**
   * Occupation of the customer
   * @return occupation
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "occupation", description = "Occupation of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("occupation")
  public String getOccupation() {
    return occupation;
  }

  public void setOccupation(String occupation) {
    this.occupation = occupation;
  }

  public OrUpdateCustomerBodyEmployDetailsInner employJobTitle(String employJobTitle) {
    this.employJobTitle = employJobTitle;
    return this;
  }

  /**
   * Employment Job Title of the Customer
   * @return employJobTitle
  */
  @Size(min = 0, max = 10) 
  @Schema(name = "employJobTitle", description = "Employment Job Title of the Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("employJobTitle")
  public String getEmployJobTitle() {
    return employJobTitle;
  }

  public void setEmployJobTitle(String employJobTitle) {
    this.employJobTitle = employJobTitle;
  }

  public OrUpdateCustomerBodyEmployDetailsInner employerName(String employerName) {
    this.employerName = employerName;
    return this;
  }

  /**
   * Name of the customer's employer
   * @return employerName
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "employerName", description = "Name of the customer's employer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("employerName")
  public String getEmployerName() {
    return employerName;
  }

  public void setEmployerName(String employerName) {
    this.employerName = employerName;
  }

  public OrUpdateCustomerBodyEmployDetailsInner employStartDate(LocalDate employStartDate) {
    this.employStartDate = employStartDate;
    return this;
  }

  /**
   * Starting date of the customer's employment
   * @return employStartDate
  */
  @Valid 
  @Schema(name = "employStartDate", description = "Starting date of the customer's employment", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("employStartDate")
  public LocalDate getEmployStartDate() {
    return employStartDate;
  }

  public void setEmployStartDate(LocalDate employStartDate) {
    this.employStartDate = employStartDate;
  }

  public OrUpdateCustomerBodyEmployDetailsInner salaryCurrency(String salaryCurrency) {
    this.salaryCurrency = salaryCurrency;
    return this;
  }

  /**
   * Currency in which the Salary information of the customer is maintained
   * @return salaryCurrency
  */
  @Size(min = 0, max = 3) 
  @Schema(name = "salaryCurrency", description = "Currency in which the Salary information of the customer is maintained", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("salaryCurrency")
  public String getSalaryCurrency() {
    return salaryCurrency;
  }

  public void setSalaryCurrency(String salaryCurrency) {
    this.salaryCurrency = salaryCurrency;
  }

  public OrUpdateCustomerBodyEmployDetailsInner salaryAmount(BigDecimal salaryAmount) {
    this.salaryAmount = salaryAmount;
    return this;
  }

  /**
   * Gross Salary details of the customer
   * minimum: 0
   * maximum: 19
   * @return salaryAmount
  */
  @Valid @DecimalMin("0") @DecimalMax("19") 
  @Schema(name = "salaryAmount", description = "Gross Salary details of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("salaryAmount")
  public BigDecimal getSalaryAmount() {
    return salaryAmount;
  }

  public void setSalaryAmount(BigDecimal salaryAmount) {
    this.salaryAmount = salaryAmount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyEmployDetailsInner orUpdateCustomerBodyEmployDetailsInner = (OrUpdateCustomerBodyEmployDetailsInner) o;
    return Objects.equals(this.employStatus, orUpdateCustomerBodyEmployDetailsInner.employStatus) &&
        Objects.equals(this.occupation, orUpdateCustomerBodyEmployDetailsInner.occupation) &&
        Objects.equals(this.employJobTitle, orUpdateCustomerBodyEmployDetailsInner.employJobTitle) &&
        Objects.equals(this.employerName, orUpdateCustomerBodyEmployDetailsInner.employerName) &&
        Objects.equals(this.employStartDate, orUpdateCustomerBodyEmployDetailsInner.employStartDate) &&
        Objects.equals(this.salaryCurrency, orUpdateCustomerBodyEmployDetailsInner.salaryCurrency) &&
        Objects.equals(this.salaryAmount, orUpdateCustomerBodyEmployDetailsInner.salaryAmount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(employStatus, occupation, employJobTitle, employerName, employStartDate, salaryCurrency, salaryAmount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyEmployDetailsInner {\n");
    sb.append("    employStatus: ").append(toIndentedString(employStatus)).append("\n");
    sb.append("    occupation: ").append(toIndentedString(occupation)).append("\n");
    sb.append("    employJobTitle: ").append(toIndentedString(employJobTitle)).append("\n");
    sb.append("    employerName: ").append(toIndentedString(employerName)).append("\n");
    sb.append("    employStartDate: ").append(toIndentedString(employStartDate)).append("\n");
    sb.append("    salaryCurrency: ").append(toIndentedString(salaryCurrency)).append("\n");
    sb.append("    salaryAmount: ").append(toIndentedString(salaryAmount)).append("\n");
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

