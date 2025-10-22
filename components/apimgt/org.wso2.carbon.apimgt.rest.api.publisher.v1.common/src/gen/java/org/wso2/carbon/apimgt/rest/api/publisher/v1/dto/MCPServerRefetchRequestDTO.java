package org.wso2.carbon.apimgt.rest.api.publisher.v1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import javax.validation.constraints.*;

import io.swagger.annotations.*;
import java.util.Objects;

import javax.xml.bind.annotation.*;
import org.wso2.carbon.apimgt.rest.api.common.annotations.Scope;
import com.fasterxml.jackson.annotation.JsonCreator;

import javax.validation.Valid;

@ApiModel(description = "MCP Server Definition Refetch Request")
public class MCPServerRefetchRequestDTO {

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

    @JsonProperty("forceRefetch")
    private Boolean forceRefetch = false;

    @JsonProperty("validationOptions")
    private Object validationOptions = null;

    /**
     * Specifies what to refetch from the definition
     **/
    public MCPServerRefetchRequestDTO refetchType(RefetchTypeEnum refetchType) {
        this.refetchType = refetchType;
        return this;
    }

    @ApiModelProperty(example = "TOOLS", required = true, value = "Specifies what to refetch from the definition: - TOOLS: Refetch tool list for external MCP servers - OPERATIONS: Refetch operation list for OpenAPI-based MCP servers - ALL: Refetch both tools and operations (applicable for both types)")
    @JsonProperty("refetchType")
    @NotNull
    public RefetchTypeEnum getRefetchType() {
        return refetchType;
    }
    public void setRefetchType(RefetchTypeEnum refetchType) {
        this.refetchType = refetchType;
    }

    /**
     * Specifies how to handle existing definitions
     **/
    public MCPServerRefetchRequestDTO updateMode(UpdateModeEnum updateMode) {
        this.updateMode = updateMode;
        return this;
    }

    @ApiModelProperty(example = "MERGE", required = true, value = "Specifies how to handle existing definitions: - REPLACE: Replace existing tools/operations with newly fetched ones - MERGE: Add new tools/operations while keeping existing ones (duplicates handled by name/id)")
    @JsonProperty("updateMode")
    @NotNull
    public UpdateModeEnum getUpdateMode() {
        return updateMode;
    }
    public void setUpdateMode(UpdateModeEnum updateMode) {
        this.updateMode = updateMode;
    }

    /**
     * Force refetch even if the definition hasn't changed
     **/
    public MCPServerRefetchRequestDTO forceRefetch(Boolean forceRefetch) {
        this.forceRefetch = forceRefetch;
        return this;
    }

    @ApiModelProperty(value = "Force refetch even if the definition hasn't changed")
    @JsonProperty("forceRefetch")
    public Boolean getForceRefetch() {
        return forceRefetch;
    }
    public void setForceRefetch(Boolean forceRefetch) {
        this.forceRefetch = forceRefetch;
    }

    /**
     * Validation options for the refetch operation
     **/
    public MCPServerRefetchRequestDTO validationOptions(Object validationOptions) {
        this.validationOptions = validationOptions;
        return this;
    }

    @ApiModelProperty(value = "Validation options for the refetch operation")
    @JsonProperty("validationOptions")
    public Object getValidationOptions() {
        return validationOptions;
    }
    public void setValidationOptions(Object validationOptions) {
        this.validationOptions = validationOptions;
    }

    @Override
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MCPServerRefetchRequestDTO mcpServerRefetchRequest = (MCPServerRefetchRequestDTO) o;
        return Objects.equals(this.refetchType, mcpServerRefetchRequest.refetchType) &&
                Objects.equals(this.updateMode, mcpServerRefetchRequest.updateMode) &&
                Objects.equals(this.forceRefetch, mcpServerRefetchRequest.forceRefetch) &&
                Objects.equals(this.validationOptions, mcpServerRefetchRequest.validationOptions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(refetchType, updateMode, forceRefetch, validationOptions);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MCPServerRefetchRequestDTO {\n");
        sb.append("    refetchType: ").append(toIndentedString(refetchType)).append("\n");
        sb.append("    updateMode: ").append(toIndentedString(updateMode)).append("\n");
        sb.append("    forceRefetch: ").append(toIndentedString(forceRefetch)).append("\n");
        sb.append("    validationOptions: ").append(toIndentedString(validationOptions)).append("\n");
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