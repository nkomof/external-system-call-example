package com.mercedes_benz.alice.utils;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.crypto.impl.ECDSA;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jwt.SignedJWT;
import com.nimbusds.oauth2.sdk.GeneralException;
import com.nimbusds.oauth2.sdk.dpop.DefaultDPoPProofFactory;
import com.nimbusds.oauth2.sdk.id.JWTID;
import com.nimbusds.oauth2.sdk.token.AccessToken;
import com.nimbusds.oauth2.sdk.token.AccessTokenType;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.util.Date;
import java.util.UUID;

@Component
public class DPopUtil {

    private static final Logger logger = LoggerFactory.getLogger(DPopUtil.class);


    public static String createDPoPJWT(final String httpMethod, final String endpointUrl, final JWK jwk,
                                       final String accessToken) throws JOSEException, GeneralException {

         logger.info("--- generate a new DPoP JWT for {} {}", httpMethod, endpointUrl);
        final AccessToken bearerAccessToken = AccessToken.parse(accessToken, AccessTokenType.BEARER);

        // Generate a new signed DPoP JWT.
        final SignedJWT signedJWT = new DefaultDPoPProofFactory(jwk, ECDSA.resolveAlgorithm(jwk.toECKey().getCurve()))
                .createDPoPJWT(new JWTID(UUID.randomUUID().toString()), httpMethod,
                        URI.create(StringUtils.substringBefore(endpointUrl, '?')), new Date(), bearerAccessToken, null);

        final String dpopJwt = signedJWT.serialize();

        logger.info("DPoP JWT:\n{}\n", dpopJwt);
        return dpopJwt;
    }
}
