package com.camtravel.config;

import com.iyzipay.Options;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class IyzicoConfig {
    @Bean
    public Options iyzicoOptions() {
        Options options = new Options();
        options.setApiKey("sandbox-qpSaxo5XSnyKWFL1LZjuJepaQW1f3dOq");
        options.setSecretKey("sandbox-YFHQdXwCurNVb8c02l2yaeTMak4alnR8");
        options.setBaseUrl("https://sandbox-api.iyzipay.com");
        return options;
    }
}