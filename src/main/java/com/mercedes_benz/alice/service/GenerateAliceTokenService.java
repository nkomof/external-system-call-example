package com.mercedes_benz.alice.service;

import com.mercedes_benz.alice.utils.DPopUtil;
import com.mercedes_benz.alice.utils.JWKUtil;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.oauth2.sdk.*;
import com.nimbusds.oauth2.sdk.auth.ClientAuthentication;
import com.nimbusds.oauth2.sdk.auth.ClientSecretBasic;
import com.nimbusds.oauth2.sdk.auth.Secret;
import com.nimbusds.oauth2.sdk.id.ClientID;
import com.nimbusds.oauth2.sdk.token.AccessToken;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class GenerateAliceTokenService {

    private static final Logger logger = LoggerFactory.getLogger(GenerateAliceTokenService.class);

    private static final String API_USER_ENDPOINT = "/Users";

    //@Value("${alice.wao-private-jwk}")
    @Value("${alice.mys.private-jwk}")
    String privateJwk;

    //@Value("${alice.wao-sso-token-url}")
    @Value("${alice.mys.sso-token-url}")
    String ssoTokenUrl;

    //@Value("${alice.wao-user-api-url}")
    @Value("${alice.mys.user-api-url}")
    String userApiUrl;

   //@Value("${alice.wao-scope}")
    @Value("${alice.mys.alice-scope}")
    String intScope;

    //@Value("${alice.wao-client-secret}")
    @Value("${alice.mys.client-secret}")
    String clientSecret;

    //@Value("${alice.wao-client-id}")
    @Value("${alice.mys.client-id}")
    String clientId;

    /**
     * Generate Alice Access Token using technical user client credentials
     * @return - Access Token for Alice user
     * @throws IOException - When clientAuth, clientGrant, scope are incorrect
     * @throws GeneralException - When generating Access Token fails
     */
    public String generateAccessToken() throws IOException, GeneralException {

        ClientID clientID = new ClientID(clientId);
        Secret secret = new Secret(clientSecret);

        URI tokenEndpoint = URI.create(ssoTokenUrl);
        ClientAuthentication clientAuth = new ClientSecretBasic(clientID, secret);

        AuthorizationGrant clientGrant = new ClientCredentialsGrant();
        Scope scope = new Scope(intScope);

        // Create token request
        TokenRequest request = new TokenRequest(tokenEndpoint, clientAuth, clientGrant, scope);

        // Send request and parse response
        TokenResponse response = TokenResponse.parse(request.toHTTPRequest().send());
        if (!response.indicatesSuccess()) {
            TokenErrorResponse errorResponse = response.toErrorResponse();
            logger.error("Token request failed: {}", errorResponse.getErrorObject().getDescription());
            throw new GeneralException("Failed to obtain access token");
        }

        AccessTokenResponse successResponse = response.toSuccessResponse();
        AccessToken accessToken = successResponse.getTokens().getAccessToken();

        return accessToken.getValue();
    }

    /**
     * Generate a DPoP for a logged-in user
     * @param accessToken - To authenticate the user
     * @param userIdentifier - The ID for the user to be authenticated
     * @return - Generated demonstration of the proof of possession
     * @throws JOSEException - When signing or decrypting JSON Objects fails
     * @throws GeneralException - When generating demonstration of the proof of possession fails
     */
    public String generateDPopToken(AccessToken accessToken, String userIdentifier) throws JOSEException, GeneralException {

        String encodedUserId = URLEncoder.encode(userIdentifier, StandardCharsets.UTF_8);

        String filterQuery = String.format("?filter=userIdentifier%%20eq%%20%%22%s%%22", encodedUserId);


        String baseUrl = userApiUrl + API_USER_ENDPOINT;

        String endPointUrl = baseUrl + "?" + filterQuery;

        String dPopToken;
        if (accessToken == null) {
            throw new IllegalArgumentException("Access token cannot be null");
        }

        // Create DPoP token
        dPopToken = DPopUtil.createDPoPJWT("GET", endPointUrl, JWKUtil.parseECJWKFromPEM(privateJwk), accessToken.toAuthorizationHeader());
        return dPopToken;
    }
}
