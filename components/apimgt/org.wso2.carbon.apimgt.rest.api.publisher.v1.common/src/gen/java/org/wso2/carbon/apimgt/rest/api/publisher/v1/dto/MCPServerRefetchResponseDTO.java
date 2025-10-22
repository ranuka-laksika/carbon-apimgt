package org.wso2.carbon.apimgt.rest.api.publisher.v1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import javax.validation.constraints.*;
import java.util.List;
import java.util.ArrayList;

import io.swagger.annotations.*;
import java.util.Objects;

import javax.xml.bind.annotation.*;
import org.wso2.carbon.apimgt.rest.api.common.annotations.Scope;
import com.fasterxml.jackson.annotation.JsonCreator;

import javax.validation.Valid;

@ApiModel(description = "MCP Server Definition Refetch Response")
public class MCPServerRefetchResponseDTO {

    @JsonProperty("success")
    private Boolean success = null;

    @JsonProperty("message")
    private String message = null;

    public enum RefetchTypeEnum {
        TOOLS("TOOLS"),
        OPERATIONS("OPERATIONS"),
        ALL("ALL");

        private String value;

        RefetchTypeEnum(String value) {
            this.value = value;
        }

        @Override
        @JsonValue
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static RefetchTypeEnum fromValue(String text) {
            for (RefetchTypeEnum b : RefetchTypeEnum.values()) {
                if (String.valueOf(b.value).equals(text)) {
                    return b;
                }
            }
            return null;
        }
    }

    @JsonProperty("refetchType")
    private RefetchTypeEnum refetchType = null;

    public enum UpdateModeEnum {
        REPLACE("REPLACE"),
        MERGE("MERGE");

        private String value;

        UpdateModeEnum(String value) {
            this.value = value;
        }

        @Override
        @JsonValue
        public String toString() {
            return String.valueOf(value);
        }

        @JsonCreator
        public static UpdateModeEnum fromValue(String text) {
            for (UpdateModeEnum b : UpdateModeEnum.values()) {
                if (String.valueOf(b.value).equals(text)) {
                    return b;
                }
            }
            return null;
        }
    }

    @JsonProperty("updateMode")
    private UpdateModeEnum updateMode = null;

    @JsonProperty("summary")
    private Object summary = null;

    @JsonProperty("details")
    private Object details = null;

    @JsonProperty("warnings")
    private List<String> warnings = new ArrayList<>();

    @JsonProperty("errors")
    private List<String> errors = new ArrayList<>();

    /**
     * Whether the refetch operation was successful
     **/
    public MCPServerRefetchResponseDTO success(Boolean success) {
        this.success = success;
        return this;
    }

    @ApiModelProperty(value = "Whether the refetch operation was successful")
    @JsonProperty("success")
    public Boolean getSuccess() {
        return success;
    }
    public void setSuccess(Boolean success) {
        this.success = success;
    }

    /**
     * Human-readable message about the refetch operation
     **/
    public MCPServerRefetchResponseDTO message(String message) {
        this.message = message;
        return this;
    }

    @ApiModelProperty(value = "Human-readable message about the refetch operation")
    @JsonProperty("message")
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * The type of refetch that was performed
     **/
    public MCPServerRefetchResponseDTO refetchType(RefetchTypeEnum refetchType) {
        this.refetchType = refetchType;
        return this;
    }

    @ApiModelProperty(value = "The type of refetch that was performed")
    @JsonProperty("refetchType")
    public RefetchTypeEnum getRefetchType() {
        return refetchType;
    }
    public void setRefetchType(RefetchTypeEnum refetchType) {
        this.refetchType = refetchType;
    }

    /**
     * The update mode that was used
     **/
    public MCPServerRefetchResponseDTO updateMode(UpdateModeEnum updateMode) {
        this.updateMode = updateMode;
        return this;
    }

    @ApiModelProperty(value = "The update mode that was used")
    @JsonProperty("updateMode")
    public UpdateModeEnum getUpdateMode() {
        return updateMode;
    }
    public void setUpdateMode(UpdateModeEnum updateMode) {
        this.updateMode = updateMode;
    }

    /**
     * Summary of the refetch operation
     **/
    public MCPServerRefetchResponseDTO summary(Object summary) {
        this.summary = summary;
        return this;
    }

    @ApiModelProperty(value = "Summary of the refetch operation")
    @JsonProperty("summary")
    public Object getSummary() {
        return summary;
    }
    public void setSummary(Object summary) {
        this.summary = summary;
    }

    /**
     * Detailed information about what was changed
     **/
    public MCPServerRefetchResponseDTO details(Object details) {
        this.details = details;
        return this;
    }

    @ApiModelProperty(value = "Detailed information about what was changed")
    @JsonProperty("details")
    public Object getDetails() {
        return details;
    }
    public void setDetails(Object details) {
        this.details = details;
    }

    /**
     * List of warning messages from the refetch operation
     **/
    public MCPServerRefetchResponseDTO warnings(List<String> warnings) {
        this.warnings = warnings;
        return this;
    }

    public MCPServerRefetchResponseDTO addWarningsItem(String warningsItem) {
        if (this.warnings == null) {
            this.warnings = new ArrayList<>();
        }
        this.warnings.add(warningsItem);
        return this;
    }

    @ApiModelProperty(value = "List of warning messages from the refetch operation")
    @JsonProperty("warnings")
    public List<String> getWarnings() {
        return warnings;
    }
    public void setWarnings(List<String> warnings) {
        this.warnings = warnings;
    }

    /**
     * List of error messages (if any) from the refetch operation
     **/
    public MCPServerRefetchResponseDTO errors(List<String> errors) {
        this.errors = errors;
        return this;
    }

    public MCPServerRefetchResponseDTO addErrorsItem(String errorsItem) {
        if (this.errors == null) {
            this.errors = new ArrayList<>();
        }
        this.errors.add(errorsItem);
        return this;
    }

    @ApiModelProperty(value = "List of error messages (if any) from the refetch operation")
    @JsonProperty("errors")
    public List<String> getErrors() {
        return errors;
    }
    public void setErrors(List<String> errors) {
        this.errors = errors;
    }

    @Override
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MCPServerRefetchResponseDTO mcpServerRefetchResponse = (MCPServerRefetchResponseDTO) o;
        return Objects.equals(this.success, mcpServerRefetchResponse.success) &&
                Objects.equals(this.message, mcpServerRefetchResponse.message) &&
                Objects.equals(this.refetchType, mcpServerRefetchResponse.refetchType) &&
                Objects.equals(this.updateMode, mcpServerRefetchResponse.updateMode) &&
                Objects.equals(this.summary, mcpServerRefetchResponse.summary) &&
                Objects.equals(this.details, mcpServerRefetchResponse.details) &&
                Objects.equals(this.warnings, mcpServerRefetchResponse.warnings) &&
                Objects.equals(this.errors, mcpServerRefetchResponse.errors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(success, message, refetchType, updateMode, summary, details, warnings, errors);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MCPServerRefetchResponseDTO {\n");
        sb.append("    success: ").append(toIndentedString(success)).append("\n");
        sb.append("    message: ").append(toIndentedString(message)).append("\n");
        sb.append("    refetchType: ").append(toIndentedString(refetchType)).append("\n");
        sb.append("    updateMode: ").append(toIndentedString(updateMode)).append("\n");
        sb.append("    summary: ").append(toIndentedString(summary)).append("\n");
        sb.append("    details: ").append(toIndentedString(details)).append("\n");
        sb.append("    warnings: ").append(toIndentedString(warnings)).append("\n");
        sb.append("    errors: ").append(toIndentedString(errors)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}