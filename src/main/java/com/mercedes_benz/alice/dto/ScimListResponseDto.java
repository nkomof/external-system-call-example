package com.mercedes_benz.alice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.time.OffsetDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ScimListResponseDto(List<AliceUserResource.Resource> Resources) {

    public record Resource(
            List<String> schemas,
            Integer totalResults,
            Integer itemsPerPage,
            Integer startIndex,
            List<UserResourceDto> Resources
    ) {}

    public record UserResourceDto(
            List<String> schemas,
            String id,
            MetaDto meta,
            String userName,
            NameDto name,
            List<EmailDto> emails,
            // Custom extension for Mercedes-Benz identity
            @JsonProperty("urn:ietf:params:scim:schemas:extension:mercedes-benz:identity:2.0:User")
            MercedesBenzIdentityExtensionDto mercedesBenzIdentityExtension,

            List<EntitlementAssignmentDto> entitlementAssignments
    ) {}

    public record MetaDto(
            String resourceType,
            OffsetDateTime lastModified,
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

    public record MercedesBenzIdentityExtensionDto(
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
