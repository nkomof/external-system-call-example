package com.mercedes_benz.alice.service;

import com.mercedes_benz.alice.configuration.BeansConfiguration;
import com.mercedes_benz.alice.dto.ListResponseDto;
import com.mercedes_benz.alice.exceptions.ResourceNotFoundException;
import com.nimbusds.oauth2.sdk.*;
import com.nimbusds.oauth2.sdk.token.BearerAccessToken;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Objects;


@Service
@RequiredArgsConstructor
public class AliceUserService {

    private static final Logger logger = LoggerFactory.getLogger(AliceUserService.class);
    private static final String ALICE_USER_ENDPOINT = "/Users";

    private final GenerateAliceTokenService generateAliceTokenService;
    private final BeansConfiguration beansConfiguration;

    @Value("${alice.mys.user-api-url}")
    String userApiUrl;



    public ListResponseDto findUser(String userIdentity, String identityType) throws GeneralException {

        if (userIdentity == null) {
            logger.error("userIdentity parameter is null");
            throw new IllegalArgumentException("userIdentity cannot be null");
        }

        if (identityType == null) {
            logger.error("identityType parameter is null");
            throw new IllegalArgumentException("identityType cannot be null");
        }

        String token;
        try {
            token = generateAliceTokenService.generateAccessToken();
            if (token == null) {
                logger.error("Generated access token is null");
                throw new GeneralException("Failed to generate access token");
            }

        } catch (Exception e) {
            logger.error("Error generating access token", e);
            throw new GeneralException("Failed to generate access token: " + e.getMessage(), e);
        }

        BearerAccessToken accessToken = new BearerAccessToken(token);

        String dPopToken;
        try {
            dPopToken = generateAliceTokenService.generateDPopToken(accessToken, userIdentity);
            logger.info("Generated DPoP token: {}", dPopToken);
            if (dPopToken == null) {
                logger.error("Generated DPoP token is null");
                throw new GeneralException("Failed to generate DPoP token");
            }

        } catch (Exception e) {
            logger.error("Error generating DPoP token", e);
            throw new GeneralException("Failed to generate DPoP token: " + e.getMessage(), e);
        }

        if (Objects.isNull(userApiUrl)) {
            logger.error("aliceAccessUrl is null - check your configuration");
            throw new GeneralException("Alice access URL is not configured");
        }

        try {
            String encodedUserId = URLEncoder.encode(userIdentity, StandardCharsets.UTF_8);

            String filterQuery = switch (identityType.toLowerCase()) {
                case "email" -> String.format("?filter=emails%%20eq%%20%%22%s%%22", encodedUserId);
                case "username" -> String.format("?filter=userName%%20eq%%20%%22%s%%22", encodedUserId);
                case "name" -> String.format("?filter=name.givenName%%20co%%20%%22%s%%22", encodedUserId);
                case "surname" -> String.format("?filter=name.familyName%%20eq%%20%%22%s%%22", encodedUserId);
                default -> {
                    logger.error("Invalid identifier type: {}", identityType);
                    throw new IllegalArgumentException("Invalid identifier type: " + identityType);
                }
            };

            return beansConfiguration.restClientBuilder().build()
                    .get()
                    .uri(URI.create(userApiUrl + ALICE_USER_ENDPOINT + filterQuery))
                    .headers(headers -> {
                        headers.setBearerAuth(token);
                        headers.add("DPoP", dPopToken);
                        logger.info("Request Headers: {}", headers);
                    })
                    .retrieve()
                    .onStatus(status -> status.equals(HttpStatus.NOT_FOUND), (request, response) -> {
                        try {
                            throw new ResourceNotFoundException("User not found for identity: " + userIdentity);
                        } catch (ResourceNotFoundException e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .onStatus(HttpStatusCode::isError, (request, response) -> {
                        String body = new String(response.getBody().readAllBytes());
                        logger.error("API error - Status: {}, Body: {}", response.getStatusCode(), body);
                        try {
                            throw new GeneralException("API Request failed: " + body);
                        } catch (GeneralException e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .body(ListResponseDto.class);

        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error in findUser method", e);
            throw new GeneralException("Unexpected error while finding user: " + e.getMessage(), e);
        }
    }
}