package za.co.fnb.host2host.integration.pep.generated;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyAddressCitiesInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyAddressesInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyCommunicationDevicesInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyContactDetailsInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyCountriesInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyCustomerNamesInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyDisplayNamesInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyEmployDetailsInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyFaxIdsInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyLegalDetailsInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyOfficePhoneNumbersInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyOtherNationalityIdsInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyPostingRestrictIdsInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyRelationshipDetailsInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyResidenceDetailsInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyStreetsInner;
import za.co.fnb.host2host.integration.pep.generated.OrUpdateCustomerBodyTaxIdsInner;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OrUpdateCustomerBody
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBody {

  @Valid
  private List<@Valid OrUpdateCustomerBodyDisplayNamesInner> displayNames = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyCustomerNamesInner> customerNames = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyCommunicationDevicesInner> communicationDevices = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyFaxIdsInner> faxIds = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyOfficePhoneNumbersInner> officePhoneNumbers = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyStreetsInner> streets = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyAddressesInner> addresses = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyAddressCitiesInner> addressCities = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyCountriesInner> countries = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyLegalDetailsInner> legalDetails = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyOtherNationalityIdsInner> otherNationalityIds = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyEmployDetailsInner> employDetails = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyResidenceDetailsInner> residenceDetails = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyRelationshipDetailsInner> relationshipDetails = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyPostingRestrictIdsInner> postingRestrictIds = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyTaxIdsInner> taxIds = new ArrayList<>();

  @Valid
  private List<@Valid OrUpdateCustomerBodyContactDetailsInner> contactDetails = new ArrayList<>();

  private BigDecimal language;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate dateOfBirth;

  private BigDecimal customerStatus;

  private String customerMnemonic;

  private String nationalityId;

  private String residenceId;

  private BigDecimal accountOfficerId;

  private BigDecimal industryId;

  private BigDecimal target;

  private BigDecimal sectorId;

  private String gender;

  private String maritalStatus;

  private String customerCompany;

  private BigDecimal customerLiability;

  private BigDecimal postCode;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate contactDate;

  private String introducer;

  private String kycRelationship;

  private Boolean isKycComplete;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate kycLastReviewDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate kycNextSystemReviewDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate kycNextReviewDate;

  private String amlCheck;

  private String amlResult;

  private String amlLastResultDate;

  private String title;

  private String isSecureMessage;

  private String lastName;

  private String givenName;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate birthIncorpDate;

  private String domicile;

  private String manualRiskClass;

  private String overrideReason;

  private BigDecimal numberOfDependents;

  public OrUpdateCustomerBody displayNames(List<@Valid OrUpdateCustomerBodyDisplayNamesInner> displayNames) {
    this.displayNames = displayNames;
    return this;
  }

  public OrUpdateCustomerBody addDisplayNamesItem(OrUpdateCustomerBodyDisplayNamesInner displayNamesItem) {
    if (this.displayNames == null) {
      this.displayNames = new ArrayList<>();
    }
    this.displayNames.add(displayNamesItem);
    return this;
  }

  /**
   * Contains the name used for display or enrichment purposes
   * @return displayNames
  */
  @Valid 
  @Schema(name = "displayNames", description = "Contains the name used for display or enrichment purposes", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("displayNames")
  public List<@Valid OrUpdateCustomerBodyDisplayNamesInner> getDisplayNames() {
    return displayNames;
  }

  public void setDisplayNames(List<@Valid OrUpdateCustomerBodyDisplayNamesInner> displayNames) {
    this.displayNames = displayNames;
  }

  public OrUpdateCustomerBody customerNames(List<@Valid OrUpdateCustomerBodyCustomerNamesInner> customerNames) {
    this.customerNames = customerNames;
    return this;
  }

  public OrUpdateCustomerBody addCustomerNamesItem(OrUpdateCustomerBodyCustomerNamesInner customerNamesItem) {
    if (this.customerNames == null) {
      this.customerNames = new ArrayList<>();
    }
    this.customerNames.add(customerNamesItem);
    return this;
  }

  /**
   * Name of the customer
   * @return customerNames
  */
  @Valid 
  @Schema(name = "customerNames", description = "Name of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerNames")
  public List<@Valid OrUpdateCustomerBodyCustomerNamesInner> getCustomerNames() {
    return customerNames;
  }

  public void setCustomerNames(List<@Valid OrUpdateCustomerBodyCustomerNamesInner> customerNames) {
    this.customerNames = customerNames;
  }

  public OrUpdateCustomerBody communicationDevices(List<@Valid OrUpdateCustomerBodyCommunicationDevicesInner> communicationDevices) {
    this.communicationDevices = communicationDevices;
    return this;
  }

  public OrUpdateCustomerBody addCommunicationDevicesItem(OrUpdateCustomerBodyCommunicationDevicesInner communicationDevicesItem) {
    if (this.communicationDevices == null) {
      this.communicationDevices = new ArrayList<>();
    }
    this.communicationDevices.add(communicationDevicesItem);
    return this;
  }

  /**
   * Indicates the communication details of the customer like PhoneNumber, email.
   * @return communicationDevices
  */
  @Valid 
  @Schema(name = "communicationDevices", description = "Indicates the communication details of the customer like PhoneNumber, email.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("communicationDevices")
  public List<@Valid OrUpdateCustomerBodyCommunicationDevicesInner> getCommunicationDevices() {
    return communicationDevices;
  }

  public void setCommunicationDevices(List<@Valid OrUpdateCustomerBodyCommunicationDevicesInner> communicationDevices) {
    this.communicationDevices = communicationDevices;
  }

  public OrUpdateCustomerBody faxIds(List<@Valid OrUpdateCustomerBodyFaxIdsInner> faxIds) {
    this.faxIds = faxIds;
    return this;
  }

  public OrUpdateCustomerBody addFaxIdsItem(OrUpdateCustomerBodyFaxIdsInner faxIdsItem) {
    if (this.faxIds == null) {
      this.faxIds = new ArrayList<>();
    }
    this.faxIds.add(faxIdsItem);
    return this;
  }

  /**
   * The fax (facsimile) number of the customer
   * @return faxIds
  */
  @Valid 
  @Schema(name = "faxIds", description = "The fax (facsimile) number of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("faxIds")
  public List<@Valid OrUpdateCustomerBodyFaxIdsInner> getFaxIds() {
    return faxIds;
  }

  public void setFaxIds(List<@Valid OrUpdateCustomerBodyFaxIdsInner> faxIds) {
    this.faxIds = faxIds;
  }

  public OrUpdateCustomerBody officePhoneNumbers(List<@Valid OrUpdateCustomerBodyOfficePhoneNumbersInner> officePhoneNumbers) {
    this.officePhoneNumbers = officePhoneNumbers;
    return this;
  }

  public OrUpdateCustomerBody addOfficePhoneNumbersItem(OrUpdateCustomerBodyOfficePhoneNumbersInner officePhoneNumbersItem) {
    if (this.officePhoneNumbers == null) {
      this.officePhoneNumbers = new ArrayList<>();
    }
    this.officePhoneNumbers.add(officePhoneNumbersItem);
    return this;
  }

  /**
   * The office phone number of the customer
   * @return officePhoneNumbers
  */
  @Valid 
  @Schema(name = "officePhoneNumbers", description = "The office phone number of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("officePhoneNumbers")
  public List<@Valid OrUpdateCustomerBodyOfficePhoneNumbersInner> getOfficePhoneNumbers() {
    return officePhoneNumbers;
  }

  public void setOfficePhoneNumbers(List<@Valid OrUpdateCustomerBodyOfficePhoneNumbersInner> officePhoneNumbers) {
    this.officePhoneNumbers = officePhoneNumbers;
  }

  public OrUpdateCustomerBody streets(List<@Valid OrUpdateCustomerBodyStreetsInner> streets) {
    this.streets = streets;
    return this;
  }

  public OrUpdateCustomerBody addStreetsItem(OrUpdateCustomerBodyStreetsInner streetsItem) {
    if (this.streets == null) {
      this.streets = new ArrayList<>();
    }
    this.streets.add(streetsItem);
    return this;
  }

  /**
   * Contains the first line of customer's base address, example building number, street number etc.
   * @return streets
  */
  @Valid 
  @Schema(name = "streets", description = "Contains the first line of customer's base address, example building number, street number etc.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("streets")
  public List<@Valid OrUpdateCustomerBodyStreetsInner> getStreets() {
    return streets;
  }

  public void setStreets(List<@Valid OrUpdateCustomerBodyStreetsInner> streets) {
    this.streets = streets;
  }

  public OrUpdateCustomerBody addresses(List<@Valid OrUpdateCustomerBodyAddressesInner> addresses) {
    this.addresses = addresses;
    return this;
  }

  public OrUpdateCustomerBody addAddressesItem(OrUpdateCustomerBodyAddressesInner addressesItem) {
    if (this.addresses == null) {
      this.addresses = new ArrayList<>();
    }
    this.addresses.add(addressesItem);
    return this;
  }

  /**
   * Communication Address of the Customer
   * @return addresses
  */
  @Valid 
  @Schema(name = "addresses", description = "Communication Address of the Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("addresses")
  public List<@Valid OrUpdateCustomerBodyAddressesInner> getAddresses() {
    return addresses;
  }

  public void setAddresses(List<@Valid OrUpdateCustomerBodyAddressesInner> addresses) {
    this.addresses = addresses;
  }

  public OrUpdateCustomerBody addressCities(List<@Valid OrUpdateCustomerBodyAddressCitiesInner> addressCities) {
    this.addressCities = addressCities;
    return this;
  }

  public OrUpdateCustomerBody addAddressCitiesItem(OrUpdateCustomerBodyAddressCitiesInner addressCitiesItem) {
    if (this.addressCities == null) {
      this.addressCities = new ArrayList<>();
    }
    this.addressCities.add(addressCitiesItem);
    return this;
  }

  /**
   * The town and/or city component of the base address of a customer
   * @return addressCities
  */
  @Valid 
  @Schema(name = "addressCities", description = "The town and/or city component of the base address of a customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("addressCities")
  public List<@Valid OrUpdateCustomerBodyAddressCitiesInner> getAddressCities() {
    return addressCities;
  }

  public void setAddressCities(List<@Valid OrUpdateCustomerBodyAddressCitiesInner> addressCities) {
    this.addressCities = addressCities;
  }

  public OrUpdateCustomerBody countries(List<@Valid OrUpdateCustomerBodyCountriesInner> countries) {
    this.countries = countries;
    return this;
  }

  public OrUpdateCustomerBody addCountriesItem(OrUpdateCustomerBodyCountriesInner countriesItem) {
    if (this.countries == null) {
      this.countries = new ArrayList<>();
    }
    this.countries.add(countriesItem);
    return this;
  }

  /**
   * Identifies the country of the customer.
   * @return countries
  */
  @Valid 
  @Schema(name = "countries", description = "Identifies the country of the customer.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("countries")
  public List<@Valid OrUpdateCustomerBodyCountriesInner> getCountries() {
    return countries;
  }

  public void setCountries(List<@Valid OrUpdateCustomerBodyCountriesInner> countries) {
    this.countries = countries;
  }

  public OrUpdateCustomerBody legalDetails(List<@Valid OrUpdateCustomerBodyLegalDetailsInner> legalDetails) {
    this.legalDetails = legalDetails;
    return this;
  }

  public OrUpdateCustomerBody addLegalDetailsItem(OrUpdateCustomerBodyLegalDetailsInner legalDetailsItem) {
    if (this.legalDetails == null) {
      this.legalDetails = new ArrayList<>();
    }
    this.legalDetails.add(legalDetailsItem);
    return this;
  }

  /**
   * Indicates the legal document details of the Customer
   * @return legalDetails
  */
  @Valid 
  @Schema(name = "legalDetails", description = "Indicates the legal document details of the Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("legalDetails")
  public List<@Valid OrUpdateCustomerBodyLegalDetailsInner> getLegalDetails() {
    return legalDetails;
  }

  public void setLegalDetails(List<@Valid OrUpdateCustomerBodyLegalDetailsInner> legalDetails) {
    this.legalDetails = legalDetails;
  }

  public OrUpdateCustomerBody otherNationalityIds(List<@Valid OrUpdateCustomerBodyOtherNationalityIdsInner> otherNationalityIds) {
    this.otherNationalityIds = otherNationalityIds;
    return this;
  }

  public OrUpdateCustomerBody addOtherNationalityIdsItem(OrUpdateCustomerBodyOtherNationalityIdsInner otherNationalityIdsItem) {
    if (this.otherNationalityIds == null) {
      this.otherNationalityIds = new ArrayList<>();
    }
    this.otherNationalityIds.add(otherNationalityIdsItem);
    return this;
  }

  /**
   * Other Nationality of the Customer
   * @return otherNationalityIds
  */
  @Valid 
  @Schema(name = "otherNationalityIds", description = "Other Nationality of the Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("otherNationalityIds")
  public List<@Valid OrUpdateCustomerBodyOtherNationalityIdsInner> getOtherNationalityIds() {
    return otherNationalityIds;
  }

  public void setOtherNationalityIds(List<@Valid OrUpdateCustomerBodyOtherNationalityIdsInner> otherNationalityIds) {
    this.otherNationalityIds = otherNationalityIds;
  }

  public OrUpdateCustomerBody employDetails(List<@Valid OrUpdateCustomerBodyEmployDetailsInner> employDetails) {
    this.employDetails = employDetails;
    return this;
  }

  public OrUpdateCustomerBody addEmployDetailsItem(OrUpdateCustomerBodyEmployDetailsInner employDetailsItem) {
    if (this.employDetails == null) {
      this.employDetails = new ArrayList<>();
    }
    this.employDetails.add(employDetailsItem);
    return this;
  }

  /**
   * Indicates the employment details of Customer like Status, title, occupation.
   * @return employDetails
  */
  @Valid 
  @Schema(name = "employDetails", description = "Indicates the employment details of Customer like Status, title, occupation.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("employDetails")
  public List<@Valid OrUpdateCustomerBodyEmployDetailsInner> getEmployDetails() {
    return employDetails;
  }

  public void setEmployDetails(List<@Valid OrUpdateCustomerBodyEmployDetailsInner> employDetails) {
    this.employDetails = employDetails;
  }

  public OrUpdateCustomerBody residenceDetails(List<@Valid OrUpdateCustomerBodyResidenceDetailsInner> residenceDetails) {
    this.residenceDetails = residenceDetails;
    return this;
  }

  public OrUpdateCustomerBody addResidenceDetailsItem(OrUpdateCustomerBodyResidenceDetailsInner residenceDetailsItem) {
    if (this.residenceDetails == null) {
      this.residenceDetails = new ArrayList<>();
    }
    this.residenceDetails.add(residenceDetailsItem);
    return this;
  }

  /**
   * Indicates the residence details of Customer or entity like type, status, value.
   * @return residenceDetails
  */
  @Valid 
  @Schema(name = "residenceDetails", description = "Indicates the residence details of Customer or entity like type, status, value.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("residenceDetails")
  public List<@Valid OrUpdateCustomerBodyResidenceDetailsInner> getResidenceDetails() {
    return residenceDetails;
  }

  public void setResidenceDetails(List<@Valid OrUpdateCustomerBodyResidenceDetailsInner> residenceDetails) {
    this.residenceDetails = residenceDetails;
  }

  public OrUpdateCustomerBody relationshipDetails(List<@Valid OrUpdateCustomerBodyRelationshipDetailsInner> relationshipDetails) {
    this.relationshipDetails = relationshipDetails;
    return this;
  }

  public OrUpdateCustomerBody addRelationshipDetailsItem(OrUpdateCustomerBodyRelationshipDetailsInner relationshipDetailsItem) {
    if (this.relationshipDetails == null) {
      this.relationshipDetails = new ArrayList<>();
    }
    this.relationshipDetails.add(relationshipDetailsItem);
    return this;
  }

  /**
   * Indicates the details of Relationship maintained by the Customer or Entity
   * @return relationshipDetails
  */
  @Valid 
  @Schema(name = "relationshipDetails", description = "Indicates the details of Relationship maintained by the Customer or Entity", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("relationshipDetails")
  public List<@Valid OrUpdateCustomerBodyRelationshipDetailsInner> getRelationshipDetails() {
    return relationshipDetails;
  }

  public void setRelationshipDetails(List<@Valid OrUpdateCustomerBodyRelationshipDetailsInner> relationshipDetails) {
    this.relationshipDetails = relationshipDetails;
  }

  public OrUpdateCustomerBody postingRestrictIds(List<@Valid OrUpdateCustomerBodyPostingRestrictIdsInner> postingRestrictIds) {
    this.postingRestrictIds = postingRestrictIds;
    return this;
  }

  public OrUpdateCustomerBody addPostingRestrictIdsItem(OrUpdateCustomerBodyPostingRestrictIdsInner postingRestrictIdsItem) {
    if (this.postingRestrictIds == null) {
      this.postingRestrictIds = new ArrayList<>();
    }
    this.postingRestrictIds.add(postingRestrictIdsItem);
    return this;
  }

  /**
   * Identifies any restrictions for posting entries that are imposed on a Customer
   * @return postingRestrictIds
  */
  @Valid 
  @Schema(name = "postingRestrictIds", description = "Identifies any restrictions for posting entries that are imposed on a Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("postingRestrictIds")
  public List<@Valid OrUpdateCustomerBodyPostingRestrictIdsInner> getPostingRestrictIds() {
    return postingRestrictIds;
  }

  public void setPostingRestrictIds(List<@Valid OrUpdateCustomerBodyPostingRestrictIdsInner> postingRestrictIds) {
    this.postingRestrictIds = postingRestrictIds;
  }

  public OrUpdateCustomerBody taxIds(List<@Valid OrUpdateCustomerBodyTaxIdsInner> taxIds) {
    this.taxIds = taxIds;
    return this;
  }

  public OrUpdateCustomerBody addTaxIdsItem(OrUpdateCustomerBodyTaxIdsInner taxIdsItem) {
    if (this.taxIds == null) {
      this.taxIds = new ArrayList<>();
    }
    this.taxIds.add(taxIdsItem);
    return this;
  }

  /**
   * Holds the Customer's TAX/SSN Id.
   * @return taxIds
  */
  @Valid 
  @Schema(name = "taxIds", description = "Holds the Customer's TAX/SSN Id.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("taxIds")
  public List<@Valid OrUpdateCustomerBodyTaxIdsInner> getTaxIds() {
    return taxIds;
  }

  public void setTaxIds(List<@Valid OrUpdateCustomerBodyTaxIdsInner> taxIds) {
    this.taxIds = taxIds;
  }

  public OrUpdateCustomerBody contactDetails(List<@Valid OrUpdateCustomerBodyContactDetailsInner> contactDetails) {
    this.contactDetails = contactDetails;
    return this;
  }

  public OrUpdateCustomerBody addContactDetailsItem(OrUpdateCustomerBodyContactDetailsInner contactDetailsItem) {
    if (this.contactDetails == null) {
      this.contactDetails = new ArrayList<>();
    }
    this.contactDetails.add(contactDetailsItem);
    return this;
  }

  /**
   * Contains the contact details
   * @return contactDetails
  */
  @Valid 
  @Schema(name = "contactDetails", description = "Contains the contact details", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("contactDetails")
  public List<@Valid OrUpdateCustomerBodyContactDetailsInner> getContactDetails() {
    return contactDetails;
  }

  public void setContactDetails(List<@Valid OrUpdateCustomerBodyContactDetailsInner> contactDetails) {
    this.contactDetails = contactDetails;
  }

  public OrUpdateCustomerBody language(BigDecimal language) {
    this.language = language;
    return this;
  }

  /**
   * The language that the contents of the field are displayed in.
   * minimum: 0
   * maximum: 2
   * @return language
  */
  @Valid @DecimalMin("0") @DecimalMax("2") 
  @Schema(name = "language", description = "The language that the contents of the field are displayed in.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("language")
  public BigDecimal getLanguage() {
    return language;
  }

  public void setLanguage(BigDecimal language) {
    this.language = language;
  }

  public OrUpdateCustomerBody dateOfBirth(LocalDate dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
    return this;
  }

  /**
   * The date of birth of an individual customer
   * @return dateOfBirth
  */
  @Valid 
  @Schema(name = "dateOfBirth", description = "The date of birth of an individual customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dateOfBirth")
  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  public void setDateOfBirth(LocalDate dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
  }

  public OrUpdateCustomerBody customerStatus(BigDecimal customerStatus) {
    this.customerStatus = customerStatus;
    return this;
  }

  /**
   * The internal bank status of a customer
   * minimum: 0
   * maximum: 4
   * @return customerStatus
  */
  @Valid @DecimalMin("0") @DecimalMax("4") 
  @Schema(name = "customerStatus", description = "The internal bank status of a customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerStatus")
  public BigDecimal getCustomerStatus() {
    return customerStatus;
  }

  public void setCustomerStatus(BigDecimal customerStatus) {
    this.customerStatus = customerStatus;
  }

  public OrUpdateCustomerBody customerMnemonic(String customerMnemonic) {
    this.customerMnemonic = customerMnemonic;
    return this;
  }

  /**
   * Specifies an alternative easy means of referencing the Customer
   * @return customerMnemonic
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "customerMnemonic", description = "Specifies an alternative easy means of referencing the Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerMnemonic")
  public String getCustomerMnemonic() {
    return customerMnemonic;
  }

  public void setCustomerMnemonic(String customerMnemonic) {
    this.customerMnemonic = customerMnemonic;
  }

  public OrUpdateCustomerBody nationalityId(String nationalityId) {
    this.nationalityId = nationalityId;
    return this;
  }

  /**
   * The identifier of the nationality of a customer
   * @return nationalityId
  */
  @Size(min = 0, max = 2) 
  @Schema(name = "nationalityId", description = "The identifier of the nationality of a customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("nationalityId")
  public String getNationalityId() {
    return nationalityId;
  }

  public void setNationalityId(String nationalityId) {
    this.nationalityId = nationalityId;
  }

  public OrUpdateCustomerBody residenceId(String residenceId) {
    this.residenceId = residenceId;
    return this;
  }

  /**
   * The identifier of the country of residence of a customer
   * @return residenceId
  */
  @Size(min = 0, max = 2) 
  @Schema(name = "residenceId", description = "The identifier of the country of residence of a customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("residenceId")
  public String getResidenceId() {
    return residenceId;
  }

  public void setResidenceId(String residenceId) {
    this.residenceId = residenceId;
  }

  public OrUpdateCustomerBody accountOfficerId(BigDecimal accountOfficerId) {
    this.accountOfficerId = accountOfficerId;
    return this;
  }

  /**
   * The identifier of the department head or specific account officer responsible for the customer
   * minimum: 0
   * maximum: 4
   * @return accountOfficerId
  */
  @Valid @DecimalMin("0") @DecimalMax("4") 
  @Schema(name = "accountOfficerId", description = "The identifier of the department head or specific account officer responsible for the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountOfficerId")
  public BigDecimal getAccountOfficerId() {
    return accountOfficerId;
  }

  public void setAccountOfficerId(BigDecimal accountOfficerId) {
    this.accountOfficerId = accountOfficerId;
  }

  public OrUpdateCustomerBody industryId(BigDecimal industryId) {
    this.industryId = industryId;
    return this;
  }

  /**
   * An institution-defined identifier of the industry in which the customer is trading, operating or is associated with
   * minimum: 0
   * maximum: 1E+1
   * @return industryId
  */
  @Valid @DecimalMin("0") @DecimalMax("1E+1") 
  @Schema(name = "industryId", description = "An institution-defined identifier of the industry in which the customer is trading, operating or is associated with", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("industryId")
  public BigDecimal getIndustryId() {
    return industryId;
  }

  public void setIndustryId(BigDecimal industryId) {
    this.industryId = industryId;
  }

  public OrUpdateCustomerBody target(BigDecimal target) {
    this.target = target;
    return this;
  }

  /**
   * Specifies how the Customer is considered by the bank and how he fits in with the Account Officer's overall marketing strategy
   * minimum: 0
   * maximum: 4
   * @return target
  */
  @Valid @DecimalMin("0") @DecimalMax("4") 
  @Schema(name = "target", description = "Specifies how the Customer is considered by the bank and how he fits in with the Account Officer's overall marketing strategy", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("target")
  public BigDecimal getTarget() {
    return target;
  }

  public void setTarget(BigDecimal target) {
    this.target = target;
  }

  public OrUpdateCustomerBody sectorId(BigDecimal sectorId) {
    this.sectorId = sectorId;
    return this;
  }

  /**
   * An institution-defined identifier of the type of customer
   * minimum: 0
   * maximum: 1E+1
   * @return sectorId
  */
  @Valid @DecimalMin("0") @DecimalMax("1E+1") 
  @Schema(name = "sectorId", description = "An institution-defined identifier of the type of customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sectorId")
  public BigDecimal getSectorId() {
    return sectorId;
  }

  public void setSectorId(BigDecimal sectorId) {
    this.sectorId = sectorId;
  }

  public OrUpdateCustomerBody gender(String gender) {
    this.gender = gender;
    return this;
  }

  /**
   * Gender of the Individual Customer
   * @return gender
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "gender", description = "Gender of the Individual Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("gender")
  public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public OrUpdateCustomerBody maritalStatus(String maritalStatus) {
    this.maritalStatus = maritalStatus;
    return this;
  }

  /**
   * Marital status of the customer
   * @return maritalStatus
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "maritalStatus", description = "Marital status of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("maritalStatus")
  public String getMaritalStatus() {
    return maritalStatus;
  }

  public void setMaritalStatus(String maritalStatus) {
    this.maritalStatus = maritalStatus;
  }

  public OrUpdateCustomerBody customerCompany(String customerCompany) {
    this.customerCompany = customerCompany;
    return this;
  }

  /**
   * Branch of the customer. Accepts the id of the COMPANY which shares customer with currently signed in company
   * @return customerCompany
  */
  @Size(min = 0, max = 11) 
  @Schema(name = "customerCompany", description = "Branch of the customer. Accepts the id of the COMPANY which shares customer with currently signed in company", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerCompany")
  public String getCustomerCompany() {
    return customerCompany;
  }

  public void setCustomerCompany(String customerCompany) {
    this.customerCompany = customerCompany;
  }

  public OrUpdateCustomerBody customerLiability(BigDecimal customerLiability) {
    this.customerLiability = customerLiability;
    return this;
  }

  /**
   * Indicates the customer consolidation number for credit grouping purposes, within the same branch/country.
   * minimum: 0
   * maximum: 1E+1
   * @return customerLiability
  */
  @Valid @DecimalMin("0") @DecimalMax("1E+1") 
  @Schema(name = "customerLiability", description = "Indicates the customer consolidation number for credit grouping purposes, within the same branch/country.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerLiability")
  public BigDecimal getCustomerLiability() {
    return customerLiability;
  }

  public void setCustomerLiability(BigDecimal customerLiability) {
    this.customerLiability = customerLiability;
  }

  public OrUpdateCustomerBody postCode(BigDecimal postCode) {
    this.postCode = postCode;
    return this;
  }

  /**
   * Identifies the address postal code for the customer.
   * minimum: 0
   * maximum: 35
   * @return postCode
  */
  @Valid @DecimalMin("0") @DecimalMax("35") 
  @Schema(name = "postCode", description = "Identifies the address postal code for the customer.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("postCode")
  public BigDecimal getPostCode() {
    return postCode;
  }

  public void setPostCode(BigDecimal postCode) {
    this.postCode = postCode;
  }

  public OrUpdateCustomerBody contactDate(LocalDate contactDate) {
    this.contactDate = contactDate;
    return this;
  }

  /**
   * Date that first contact was made with the Customer.
   * @return contactDate
  */
  @Valid 
  @Schema(name = "contactDate", description = "Date that first contact was made with the Customer.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("contactDate")
  public LocalDate getContactDate() {
    return contactDate;
  }

  public void setContactDate(LocalDate contactDate) {
    this.contactDate = contactDate;
  }

  public OrUpdateCustomerBody introducer(String introducer) {
    this.introducer = introducer;
    return this;
  }

  /**
   * Name of the person who introduced the Customer to the bank
   * @return introducer
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "introducer", description = "Name of the person who introduced the Customer to the bank", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("introducer")
  public String getIntroducer() {
    return introducer;
  }

  public void setIntroducer(String introducer) {
    this.introducer = introducer;
  }

  public OrUpdateCustomerBody kycRelationship(String kycRelationship) {
    this.kycRelationship = kycRelationship;
    return this;
  }

  /**
   * Indicates the Customer Relationship details of the customer
   * @return kycRelationship
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "kycRelationship", description = "Indicates the Customer Relationship details of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("kycRelationship")
  public String getKycRelationship() {
    return kycRelationship;
  }

  public void setKycRelationship(String kycRelationship) {
    this.kycRelationship = kycRelationship;
  }

  public OrUpdateCustomerBody isKycComplete(Boolean isKycComplete) {
    this.isKycComplete = isKycComplete;
    return this;
  }

  /**
   * Whether information related to the customer has been collected and verified
   * @return isKycComplete
  */
  
  @Schema(name = "isKycComplete", description = "Whether information related to the customer has been collected and verified", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isKycComplete")
  public Boolean getIsKycComplete() {
    return isKycComplete;
  }

  public void setIsKycComplete(Boolean isKycComplete) {
    this.isKycComplete = isKycComplete;
  }

  public OrUpdateCustomerBody kycLastReviewDate(LocalDate kycLastReviewDate) {
    this.kycLastReviewDate = kycLastReviewDate;
    return this;
  }

  /**
   * Date customer KYC information was last reviewed
   * @return kycLastReviewDate
  */
  @Valid 
  @Schema(name = "kycLastReviewDate", description = "Date customer KYC information was last reviewed", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("kycLastReviewDate")
  public LocalDate getKycLastReviewDate() {
    return kycLastReviewDate;
  }

  public void setKycLastReviewDate(LocalDate kycLastReviewDate) {
    this.kycLastReviewDate = kycLastReviewDate;
  }

  public OrUpdateCustomerBody kycNextSystemReviewDate(LocalDate kycNextSystemReviewDate) {
    this.kycNextSystemReviewDate = kycNextSystemReviewDate;
    return this;
  }

  /**
   * Date system has calculated customer should next be reviewed.
   * @return kycNextSystemReviewDate
  */
  @Valid 
  @Schema(name = "kycNextSystemReviewDate", description = "Date system has calculated customer should next be reviewed.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("kycNextSystemReviewDate")
  public LocalDate getKycNextSystemReviewDate() {
    return kycNextSystemReviewDate;
  }

  public void setKycNextSystemReviewDate(LocalDate kycNextSystemReviewDate) {
    this.kycNextSystemReviewDate = kycNextSystemReviewDate;
  }

  public OrUpdateCustomerBody kycNextReviewDate(LocalDate kycNextReviewDate) {
    this.kycNextReviewDate = kycNextReviewDate;
    return this;
  }

  /**
   * Next date of KYC review defined manually by the User
   * @return kycNextReviewDate
  */
  @Valid 
  @Schema(name = "kycNextReviewDate", description = "Next date of KYC review defined manually by the User", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("kycNextReviewDate")
  public LocalDate getKycNextReviewDate() {
    return kycNextReviewDate;
  }

  public void setKycNextReviewDate(LocalDate kycNextReviewDate) {
    this.kycNextReviewDate = kycNextReviewDate;
  }

  public OrUpdateCustomerBody amlCheck(String amlCheck) {
    this.amlCheck = amlCheck;
    return this;
  }

  /**
   * Describe the legal controls that is required by institutions to prevent or report Anti Money Laundering activities. It can have YES, SENT or NULL values.
   * @return amlCheck
  */
  @Size(min = 0, max = 4) 
  @Schema(name = "amlCheck", description = "Describe the legal controls that is required by institutions to prevent or report Anti Money Laundering activities. It can have YES, SENT or NULL values.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("amlCheck")
  public String getAmlCheck() {
    return amlCheck;
  }

  public void setAmlCheck(String amlCheck) {
    this.amlCheck = amlCheck;
  }

  public OrUpdateCustomerBody amlResult(String amlResult) {
    this.amlResult = amlResult;
    return this;
  }

  /**
   * Describe the results of Anti Money Laundering.
   * @return amlResult
  */
  @Size(min = 0, max = 14) 
  @Schema(name = "amlResult", description = "Describe the results of Anti Money Laundering.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("amlResult")
  public String getAmlResult() {
    return amlResult;
  }

  public void setAmlResult(String amlResult) {
    this.amlResult = amlResult;
  }

  public OrUpdateCustomerBody amlLastResultDate(String amlLastResultDate) {
    this.amlLastResultDate = amlLastResultDate;
    return this;
  }

  /**
   * The last date when Anti Money Laundering result is performed and updated
   * @return amlLastResultDate
  */
  @Size(min = 0, max = 11) 
  @Schema(name = "amlLastResultDate", description = "The last date when Anti Money Laundering result is performed and updated", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("amlLastResultDate")
  public String getAmlLastResultDate() {
    return amlLastResultDate;
  }

  public void setAmlLastResultDate(String amlLastResultDate) {
    this.amlLastResultDate = amlLastResultDate;
  }

  public OrUpdateCustomerBody title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Main menu title or header which the user wants to display on the screen when requesting the display of this main menu. This field can be expanded to allow the user to enter the description of the main menu in various languages.
   * @return title
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "title", description = "Main menu title or header which the user wants to display on the screen when requesting the display of this main menu. This field can be expanded to allow the user to enter the description of the main menu in various languages.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("title")
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public OrUpdateCustomerBody isSecureMessage(String isSecureMessage) {
    this.isSecureMessage = isSecureMessage;
    return this;
  }

  /**
   * If 'Yes', then the customer will receive a SECURE message.
   * @return isSecureMessage
  */
  @Size(min = 0, max = 3) 
  @Schema(name = "isSecureMessage", description = "If 'Yes', then the customer will receive a SECURE message.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isSecureMessage")
  public String getIsSecureMessage() {
    return isSecureMessage;
  }

  public void setIsSecureMessage(String isSecureMessage) {
    this.isSecureMessage = isSecureMessage;
  }

  public OrUpdateCustomerBody lastName(String lastName) {
    this.lastName = lastName;
    return this;
  }

  /**
   * The last name of an individual customer
   * @return lastName
  */
  @Size(min = 0, max = 50) 
  @Schema(name = "lastName", description = "The last name of an individual customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("lastName")
  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public OrUpdateCustomerBody givenName(String givenName) {
    this.givenName = givenName;
    return this;
  }

  /**
   * Customer's given name
   * @return givenName
  */
  @Size(min = 0, max = 50) 
  @Schema(name = "givenName", description = "Customer's given name", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("givenName")
  public String getGivenName() {
    return givenName;
  }

  public void setGivenName(String givenName) {
    this.givenName = givenName;
  }

  public OrUpdateCustomerBody birthIncorpDate(LocalDate birthIncorpDate) {
    this.birthIncorpDate = birthIncorpDate;
    return this;
  }

  /**
   * Date on which the entity is incorporated
   * @return birthIncorpDate
  */
  @Valid 
  @Schema(name = "birthIncorpDate", description = "Date on which the entity is incorporated", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("birthIncorpDate")
  public LocalDate getBirthIncorpDate() {
    return birthIncorpDate;
  }

  public void setBirthIncorpDate(LocalDate birthIncorpDate) {
    this.birthIncorpDate = birthIncorpDate;
  }

  public OrUpdateCustomerBody domicile(String domicile) {
    this.domicile = domicile;
    return this;
  }

  /**
   * Indicates country of domicile
   * @return domicile
  */
  @Size(min = 0, max = 9) 
  @Schema(name = "domicile", description = "Indicates country of domicile", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("domicile")
  public String getDomicile() {
    return domicile;
  }

  public void setDomicile(String domicile) {
    this.domicile = domicile;
  }

  public OrUpdateCustomerBody manualRiskClass(String manualRiskClass) {
    this.manualRiskClass = manualRiskClass;
    return this;
  }

  /**
   * Customer's risk class updated manually by the User overriding the risk class calculated by the KYC process
   * @return manualRiskClass
  */
  @Size(min = 0, max = 10) 
  @Schema(name = "manualRiskClass", description = "Customer's risk class updated manually by the User overriding the risk class calculated by the KYC process", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("manualRiskClass")
  public String getManualRiskClass() {
    return manualRiskClass;
  }

  public void setManualRiskClass(String manualRiskClass) {
    this.manualRiskClass = manualRiskClass;
  }

  public OrUpdateCustomerBody overrideReason(String overrideReason) {
    this.overrideReason = overrideReason;
    return this;
  }

  /**
   * Reason for changing the customer's risk class from the calculated risk class.
   * @return overrideReason
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "overrideReason", description = "Reason for changing the customer's risk class from the calculated risk class.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("overrideReason")
  public String getOverrideReason() {
    return overrideReason;
  }

  public void setOverrideReason(String overrideReason) {
    this.overrideReason = overrideReason;
  }

  public OrUpdateCustomerBody numberOfDependents(BigDecimal numberOfDependents) {
    this.numberOfDependents = numberOfDependents;
    return this;
  }

  /**
   * Specifies the number of dependents to the customer
   * minimum: 0
   * maximum: 2
   * @return numberOfDependents
  */
  @Valid @DecimalMin("0") @DecimalMax("2") 
  @Schema(name = "numberOfDependents", description = "Specifies the number of dependents to the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("numberOfDependents")
  public BigDecimal getNumberOfDependents() {
    return numberOfDependents;
  }

  public void setNumberOfDependents(BigDecimal numberOfDependents) {
    this.numberOfDependents = numberOfDependents;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBody orUpdateCustomerBody = (OrUpdateCustomerBody) o;
    return Objects.equals(this.displayNames, orUpdateCustomerBody.displayNames) &&
        Objects.equals(this.customerNames, orUpdateCustomerBody.customerNames) &&
        Objects.equals(this.communicationDevices, orUpdateCustomerBody.communicationDevices) &&
        Objects.equals(this.faxIds, orUpdateCustomerBody.faxIds) &&
        Objects.equals(this.officePhoneNumbers, orUpdateCustomerBody.officePhoneNumbers) &&
        Objects.equals(this.streets, orUpdateCustomerBody.streets) &&
        Objects.equals(this.addresses, orUpdateCustomerBody.addresses) &&
        Objects.equals(this.addressCities, orUpdateCustomerBody.addressCities) &&
        Objects.equals(this.countries, orUpdateCustomerBody.countries) &&
        Objects.equals(this.legalDetails, orUpdateCustomerBody.legalDetails) &&
        Objects.equals(this.otherNationalityIds, orUpdateCustomerBody.otherNationalityIds) &&
        Objects.equals(this.employDetails, orUpdateCustomerBody.employDetails) &&
        Objects.equals(this.residenceDetails, orUpdateCustomerBody.residenceDetails) &&
        Objects.equals(this.relationshipDetails, orUpdateCustomerBody.relationshipDetails) &&
        Objects.equals(this.postingRestrictIds, orUpdateCustomerBody.postingRestrictIds) &&
        Objects.equals(this.taxIds, orUpdateCustomerBody.taxIds) &&
        Objects.equals(this.contactDetails, orUpdateCustomerBody.contactDetails) &&
        Objects.equals(this.language, orUpdateCustomerBody.language) &&
        Objects.equals(this.dateOfBirth, orUpdateCustomerBody.dateOfBirth) &&
        Objects.equals(this.customerStatus, orUpdateCustomerBody.customerStatus) &&
        Objects.equals(this.customerMnemonic, orUpdateCustomerBody.customerMnemonic) &&
        Objects.equals(this.nationalityId, orUpdateCustomerBody.nationalityId) &&
        Objects.equals(this.residenceId, orUpdateCustomerBody.residenceId) &&
        Objects.equals(this.accountOfficerId, orUpdateCustomerBody.accountOfficerId) &&
        Objects.equals(this.industryId, orUpdateCustomerBody.industryId) &&
        Objects.equals(this.target, orUpdateCustomerBody.target) &&
        Objects.equals(this.sectorId, orUpdateCustomerBody.sectorId) &&
        Objects.equals(this.gender, orUpdateCustomerBody.gender) &&
        Objects.equals(this.maritalStatus, orUpdateCustomerBody.maritalStatus) &&
        Objects.equals(this.customerCompany, orUpdateCustomerBody.customerCompany) &&
        Objects.equals(this.customerLiability, orUpdateCustomerBody.customerLiability) &&
        Objects.equals(this.postCode, orUpdateCustomerBody.postCode) &&
        Objects.equals(this.contactDate, orUpdateCustomerBody.contactDate) &&
        Objects.equals(this.introducer, orUpdateCustomerBody.introducer) &&
        Objects.equals(this.kycRelationship, orUpdateCustomerBody.kycRelationship) &&
        Objects.equals(this.isKycComplete, orUpdateCustomerBody.isKycComplete) &&
        Objects.equals(this.kycLastReviewDate, orUpdateCustomerBody.kycLastReviewDate) &&
        Objects.equals(this.kycNextSystemReviewDate, orUpdateCustomerBody.kycNextSystemReviewDate) &&
        Objects.equals(this.kycNextReviewDate, orUpdateCustomerBody.kycNextReviewDate) &&
        Objects.equals(this.amlCheck, orUpdateCustomerBody.amlCheck) &&
        Objects.equals(this.amlResult, orUpdateCustomerBody.amlResult) &&
        Objects.equals(this.amlLastResultDate, orUpdateCustomerBody.amlLastResultDate) &&
        Objects.equals(this.title, orUpdateCustomerBody.title) &&
        Objects.equals(this.isSecureMessage, orUpdateCustomerBody.isSecureMessage) &&
        Objects.equals(this.lastName, orUpdateCustomerBody.lastName) &&
        Objects.equals(this.givenName, orUpdateCustomerBody.givenName) &&
        Objects.equals(this.birthIncorpDate, orUpdateCustomerBody.birthIncorpDate) &&
        Objects.equals(this.domicile, orUpdateCustomerBody.domicile) &&
        Objects.equals(this.manualRiskClass, orUpdateCustomerBody.manualRiskClass) &&
        Objects.equals(this.overrideReason, orUpdateCustomerBody.overrideReason) &&
        Objects.equals(this.numberOfDependents, orUpdateCustomerBody.numberOfDependents);
  }

  @Override
  public int hashCode() {
    return Objects.hash(displayNames, customerNames, communicationDevices, faxIds, officePhoneNumbers, streets, addresses, addressCities, countries, legalDetails, otherNationalityIds, employDetails, residenceDetails, relationshipDetails, postingRestrictIds, taxIds, contactDetails, language, dateOfBirth, customerStatus, customerMnemonic, nationalityId, residenceId, accountOfficerId, industryId, target, sectorId, gender, maritalStatus, customerCompany, customerLiability, postCode, contactDate, introducer, kycRelationship, isKycComplete, kycLastReviewDate, kycNextSystemReviewDate, kycNextReviewDate, amlCheck, amlResult, amlLastResultDate, title, isSecureMessage, lastName, givenName, birthIncorpDate, domicile, manualRiskClass, overrideReason, numberOfDependents);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBody {\n");
    sb.append("    displayNames: ").append(toIndentedString(displayNames)).append("\n");
    sb.append("    customerNames: ").append(toIndentedString(customerNames)).append("\n");
    sb.append("    communicationDevices: ").append(toIndentedString(communicationDevices)).append("\n");
    sb.append("    faxIds: ").append(toIndentedString(faxIds)).append("\n");
    sb.append("    officePhoneNumbers: ").append(toIndentedString(officePhoneNumbers)).append("\n");
    sb.append("    streets: ").append(toIndentedString(streets)).append("\n");
    sb.append("    addresses: ").append(toIndentedString(addresses)).append("\n");
    sb.append("    addressCities: ").append(toIndentedString(addressCities)).append("\n");
    sb.append("    countries: ").append(toIndentedString(countries)).append("\n");
    sb.append("    legalDetails: ").append(toIndentedString(legalDetails)).append("\n");
    sb.append("    otherNationalityIds: ").append(toIndentedString(otherNationalityIds)).append("\n");
    sb.append("    employDetails: ").append(toIndentedString(employDetails)).append("\n");
    sb.append("    residenceDetails: ").append(toIndentedString(residenceDetails)).append("\n");
    sb.append("    relationshipDetails: ").append(toIndentedString(relationshipDetails)).append("\n");
    sb.append("    postingRestrictIds: ").append(toIndentedString(postingRestrictIds)).append("\n");
    sb.append("    taxIds: ").append(toIndentedString(taxIds)).append("\n");
    sb.append("    contactDetails: ").append(toIndentedString(contactDetails)).append("\n");
    sb.append("    language: ").append(toIndentedString(language)).append("\n");
    sb.append("    dateOfBirth: ").append(toIndentedString(dateOfBirth)).append("\n");
    sb.append("    customerStatus: ").append(toIndentedString(customerStatus)).append("\n");
    sb.append("    customerMnemonic: ").append(toIndentedString(customerMnemonic)).append("\n");
    sb.append("    nationalityId: ").append(toIndentedString(nationalityId)).append("\n");
    sb.append("    residenceId: ").append(toIndentedString(residenceId)).append("\n");
    sb.append("    accountOfficerId: ").append(toIndentedString(accountOfficerId)).append("\n");
    sb.append("    industryId: ").append(toIndentedString(industryId)).append("\n");
    sb.append("    target: ").append(toIndentedString(target)).append("\n");
    sb.append("    sectorId: ").append(toIndentedString(sectorId)).append("\n");
    sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
    sb.append("    maritalStatus: ").append(toIndentedString(maritalStatus)).append("\n");
    sb.append("    customerCompany: ").append(toIndentedString(customerCompany)).append("\n");
    sb.append("    customerLiability: ").append(toIndentedString(customerLiability)).append("\n");
    sb.append("    postCode: ").append(toIndentedString(postCode)).append("\n");
    sb.append("    contactDate: ").append(toIndentedString(contactDate)).append("\n");
    sb.append("    introducer: ").append(toIndentedString(introducer)).append("\n");
    sb.append("    kycRelationship: ").append(toIndentedString(kycRelationship)).append("\n");
    sb.append("    isKycComplete: ").append(toIndentedString(isKycComplete)).append("\n");
    sb.append("    kycLastReviewDate: ").append(toIndentedString(kycLastReviewDate)).append("\n");
    sb.append("    kycNextSystemReviewDate: ").append(toIndentedString(kycNextSystemReviewDate)).append("\n");
    sb.append("    kycNextReviewDate: ").append(toIndentedString(kycNextReviewDate)).append("\n");
    sb.append("    amlCheck: ").append(toIndentedString(amlCheck)).append("\n");
    sb.append("    amlResult: ").append(toIndentedString(amlResult)).append("\n");
    sb.append("    amlLastResultDate: ").append(toIndentedString(amlLastResultDate)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    isSecureMessage: ").append(toIndentedString(isSecureMessage)).append("\n");
    sb.append("    lastName: ").append(toIndentedString(lastName)).append("\n");
    sb.append("    givenName: ").append(toIndentedString(givenName)).append("\n");
    sb.append("    birthIncorpDate: ").append(toIndentedString(birthIncorpDate)).append("\n");
    sb.append("    domicile: ").append(toIndentedString(domicile)).append("\n");
    sb.append("    manualRiskClass: ").append(toIndentedString(manualRiskClass)).append("\n");
    sb.append("    overrideReason: ").append(toIndentedString(overrideReason)).append("\n");
    sb.append("    numberOfDependents: ").append(toIndentedString(numberOfDependents)).append("\n");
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

