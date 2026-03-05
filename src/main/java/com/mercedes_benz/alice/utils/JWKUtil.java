package com.mercedes_benz.alice.utils;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.JWK;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class JWKUtil {

    private static final Logger logger = LoggerFactory.getLogger(JWKUtil.class);
    /**
     * Parse EC PEM-encoded key to public / private JWK.
     *
     * @param path
     *            The path to the PEM file.
     * @return The Elliptic Curve JWK.
     */
    public static JWK parseECJWKFromPEM(Path path) throws IOException, JOSEException {

        logger.info("--- parse Elliptic Curve (EC) Key from PEM file {}", path.toString());
        return parseECJWKFromPEM(Files.readString(path));
    }

    /**
     * Parse EC PEM-encoded key to public / private JWK.
     *
     * @param pem
     *            The string of PEM-encoded object.
     * @return The Elliptic Curve JWK.
     */
    public static JWK parseECJWKFromPEM(String pem) throws JOSEException {

        logger.info("--- parse Elliptic Curve (EC) Key from PEM key");
        JWK jwk = JWK.parseFromPEMEncodedObjects(pem).toECKey();

        logger.info("EC JWK:\nprivate: \n{}\npublic: \n{}\n", jwk.toJSONString(), jwk.toPublicJWK().toJSONString());
        return jwk;
    }

}
