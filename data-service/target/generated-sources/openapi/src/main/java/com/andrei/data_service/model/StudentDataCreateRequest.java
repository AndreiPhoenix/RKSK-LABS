package com.andrei.data_service.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * StudentDataCreateRequest
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-12-24T23:57:55.007651900+05:00[Asia/Yekaterinburg]", comments = "Generator version: 7.15.0")
public class StudentDataCreateRequest {

  private String fullName;

  private String passport;

  public StudentDataCreateRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public StudentDataCreateRequest(String fullName, String passport) {
    this.fullName = fullName;
    this.passport = passport;
  }

  public StudentDataCreateRequest fullName(String fullName) {
    this.fullName = fullName;
    return this;
  }

  /**
   * Get fullName
   * @return fullName
   */
  @NotNull 
  @Schema(name = "fullName", example = "Иванов Иван Иванович", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("fullName")
  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public StudentDataCreateRequest passport(String passport) {
    this.passport = passport;
    return this;
  }

  /**
   * Get passport
   * @return passport
   */
  @NotNull 
  @Schema(name = "passport", example = "1234 567890", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("passport")
  public String getPassport() {
    return passport;
  }

  public void setPassport(String passport) {
    this.passport = passport;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    StudentDataCreateRequest studentDataCreateRequest = (StudentDataCreateRequest) o;
    return Objects.equals(this.fullName, studentDataCreateRequest.fullName) &&
        Objects.equals(this.passport, studentDataCreateRequest.passport);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fullName, passport);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class StudentDataCreateRequest {\n");
    sb.append("    fullName: ").append(toIndentedString(fullName)).append("\n");
    sb.append("    passport: ").append(toIndentedString(passport)).append("\n");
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

