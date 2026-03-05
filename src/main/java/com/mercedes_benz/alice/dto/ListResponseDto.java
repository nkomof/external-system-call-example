package com.mercedes_benz.alice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

public record ListResponseDto (
        List<String> schemas,
        int totalResults,
        int itemsPerPage,
        int startIndex,
        List<UserResourceDto> Resources
) {
    public record UserResourceDto(
            List<String> schemas,
            String id,
            MetaDto meta,
            String userName,
            NameDto name,
            List<PhoneNumberDto> phoneNumbers,
            List<EmailDto> emails,

            // For extensions, you can use Map<String, Object> or create dedicated records if structure is known
            @JsonProperty("urn:ietf:params:scim:schemas:extension:enterprise:2.0:User")
            Map<String, Object> urn_ietf_params_scim_schemas_extension_enterprise_2_0_User,
            @JsonProperty("urn:ietf:params:scim:schemas:extension:mercedes-benz:identity:2.0:User")
            MercedesBenzExtensionDto urn_ietf_params_scim_schemas_extension_mercedes_benz_identity_2_0_User
    ) {}

    public record MetaDto(
            String resourceType,
            String lastModified,
            String location,
            String version
    ) {}

    public record NameDto(
            String familyName,
            String givenName
    ) {}

    public record EmailDto(
            String value,
            String display,
            String type
    ) {}

    public record PhoneNumberDto(
            String value,
            String display,
            String type
    ) {}

    public record MercedesBenzExtensionDto(
            String locationCode,
            String organizationalUnit,
            List<EntitlementAssignmentDto> entitlementAssignments
    ) {}

    public record EntitlementAssignmentDto(
            String applicationBusinessId,
            String businessId,
            String description
    ) {}

}
