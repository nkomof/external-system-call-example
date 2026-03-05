package com.mercedes_benz.alice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AliceUserDto(
        String userName,
        Name name,
        String displayName,
        List<Email> emails,
        @JsonProperty("urn:ietf:params:scim:schemas:extension:enterprise:2.0:User")
        EnterpriseExtension enterpriseExtension,

        @JsonProperty("urn:ietf:params:scim:schemas:extension:mercedes-benz:identity:2.0:User")
        MercedesBenzExtension mercedesBenzExtension
) {
    public record Name(String familyName, String givenName
    ) {}

    public record Email(String value, String display, String type
    ) {}

    public record EnterpriseExtension(String department
    ) {}

    public record MercedesBenzExtension(String structureId, String organizationalUnit, List<ScimListResponseDto.EntitlementAssignmentDto> entitlementAssignments
    ) {}
}
