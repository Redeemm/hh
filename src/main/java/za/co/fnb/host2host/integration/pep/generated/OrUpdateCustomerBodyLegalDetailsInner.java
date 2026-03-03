package za.co.fnb.host2host.integration.pep.generated;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OrUpdateCustomerBodyLegalDetailsInner
 */

@JsonTypeName("OrUpdateCustomerBody_legalDetails_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyLegalDetailsInner {

  private String legalId;

  private String legalDocumentName;

  private String legalHolderName;

  private String legalIssueAuthorisedDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate legalIssueDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate legalExpiredDate;

  public OrUpdateCustomerBodyLegalDetailsInner legalId(String legalId) {
    this.legalId = legalId;
    return this;
  }

  /**
   * Unique reference number of the legal documents submitted as identification proof
   * @return legalId
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "legalId", description = "Unique reference number of the legal documents submitted as identification proof", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("legalId")
  public String getLegalId() {
    return legalId;
  }

  public void setLegalId(String legalId) {
    this.legalId = legalId;
  }

  public OrUpdateCustomerBodyLegalDetailsInner legalDocumentName(String legalDocumentName) {
    this.legalDocumentName = legalDocumentName;
    return this;
  }

  /**
   * Name of the legal documents such as passport, driving licence etc., provided as identification proof
   * @return legalDocumentName
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "legalDocumentName", description = "Name of the legal documents such as passport, driving licence etc., provided as identification proof", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("legalDocumentName")
  public String getLegalDocumentName() {
    return legalDocumentName;
  }

  public void setLegalDocumentName(String legalDocumentName) {
    this.legalDocumentName = legalDocumentName;
  }

  public OrUpdateCustomerBodyLegalDetailsInner legalHolderName(String legalHolderName) {
    this.legalHolderName = legalHolderName;
    return this;
  }

  /**
   * Name of the account holder in the Legal Document
   * @return legalHolderName
  */
  @Size(min = 0, max = 100) 
  @Schema(name = "legalHolderName", description = "Name of the account holder in the Legal Document", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("legalHolderName")
  public String getLegalHolderName() {
    return legalHolderName;
  }

  public void setLegalHolderName(String legalHolderName) {
    this.legalHolderName = legalHolderName;
  }

  public OrUpdateCustomerBodyLegalDetailsInner legalIssueAuthorisedDate(String legalIssueAuthorisedDate) {
    this.legalIssueAuthorisedDate = legalIssueAuthorisedDate;
    return this;
  }

  /**
   * Authority who issued the legal document
   * @return legalIssueAuthorisedDate
  */
  @Size(min = 0, max = 75) 
  @Schema(name = "legalIssueAuthorisedDate", description = "Authority who issued the legal document", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("legalIssueAuthorisedDate")
  public String getLegalIssueAuthorisedDate() {
    return legalIssueAuthorisedDate;
  }

  public void setLegalIssueAuthorisedDate(String legalIssueAuthorisedDate) {
    this.legalIssueAuthorisedDate = legalIssueAuthorisedDate;
  }

  public OrUpdateCustomerBodyLegalDetailsInner legalIssueDate(LocalDate legalIssueDate) {
    this.legalIssueDate = legalIssueDate;
    return this;
  }

  /**
   * Date of Issue of the legal document
   * @return legalIssueDate
  */
  @Valid 
  @Schema(name = "legalIssueDate", description = "Date of Issue of the legal document", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("legalIssueDate")
  public LocalDate getLegalIssueDate() {
    return legalIssueDate;
  }

  public void setLegalIssueDate(LocalDate legalIssueDate) {
    this.legalIssueDate = legalIssueDate;
  }

  public OrUpdateCustomerBodyLegalDetailsInner legalExpiredDate(LocalDate legalExpiredDate) {
    this.legalExpiredDate = legalExpiredDate;
    return this;
  }

  /**
   * Expiry date of the legal document submitted as proof
   * @return legalExpiredDate
  */
  @Valid 
  @Schema(name = "legalExpiredDate", description = "Expiry date of the legal document submitted as proof", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("legalExpiredDate")
  public LocalDate getLegalExpiredDate() {
    return legalExpiredDate;
  }

  public void setLegalExpiredDate(LocalDate legalExpiredDate) {
    this.legalExpiredDate = legalExpiredDate;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyLegalDetailsInner orUpdateCustomerBodyLegalDetailsInner = (OrUpdateCustomerBodyLegalDetailsInner) o;
    return Objects.equals(this.legalId, orUpdateCustomerBodyLegalDetailsInner.legalId) &&
        Objects.equals(this.legalDocumentName, orUpdateCustomerBodyLegalDetailsInner.legalDocumentName) &&
        Objects.equals(this.legalHolderName, orUpdateCustomerBodyLegalDetailsInner.legalHolderName) &&
        Objects.equals(this.legalIssueAuthorisedDate, orUpdateCustomerBodyLegalDetailsInner.legalIssueAuthorisedDate) &&
        Objects.equals(this.legalIssueDate, orUpdateCustomerBodyLegalDetailsInner.legalIssueDate) &&
        Objects.equals(this.legalExpiredDate, orUpdateCustomerBodyLegalDetailsInner.legalExpiredDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(legalId, legalDocumentName, legalHolderName, legalIssueAuthorisedDate, legalIssueDate, legalExpiredDate);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyLegalDetailsInner {\n");
    sb.append("    legalId: ").append(toIndentedString(legalId)).append("\n");
    sb.append("    legalDocumentName: ").append(toIndentedString(legalDocumentName)).append("\n");
    sb.append("    legalHolderName: ").append(toIndentedString(legalHolderName)).append("\n");
    sb.append("    legalIssueAuthorisedDate: ").append(toIndentedString(legalIssueAuthorisedDate)).append("\n");
    sb.append("    legalIssueDate: ").append(toIndentedString(legalIssueDate)).append("\n");
    sb.append("    legalExpiredDate: ").append(toIndentedString(legalExpiredDate)).append("\n");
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

