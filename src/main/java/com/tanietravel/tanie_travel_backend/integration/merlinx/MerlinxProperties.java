package com.tanietravel.tanie_travel_backend.integration.merlinx;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "merlinx")
@Getter
@Setter
public class MerlinxProperties {
    private String baseUrl;
    private String login;
    private String password;
    private String source;
    private String srcDomain;
    private String expedient;
}