package com.mercedes_benz.alice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AliceUserResource(List<Resource> Resources) {

        public record Resource(
                String userName,
                Name name,
                String displayName,
                List<Email> emails,

                @JsonProperty("urn:ietf:params:scim:schemas:extension:enterprise:2.0:User")
                EnterpriseUserExtension enterpriseUserExtension,

                @JsonProperty("urn:ietf:params:scim:schemas:extension:mercedes-benz:identity:2.0:User")
                MercedesBenzUserExtension mercedesBenzUserExtension
        ) { }

        public record Name(
                String familyName,
                String givenName
        ) {}

        public record Email(
                String value,
                String display,
                String type
        ) {}

        public record EnterpriseUserExtension(
                String department
        ) {}

        public record MercedesBenzUserExtension(
                String structureId,
                String organizationalUnit
        ) {}
}

