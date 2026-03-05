package com.mercedes_benz.alice.configuration;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "alice.mys")
public class AliceVariables {
    private String privateJwt;
    private String clientId;
    private String clientSecret;
    private String ssoTokenUrl;
    private String aliceScope;
    private String userApiUrl;
}
