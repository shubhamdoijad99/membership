package com.firstclub.pricing;

import com.firstclub.pricing.config.ServiceProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(ServiceProperties.class)
public class PricingClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(PricingClientApplication.class, args);
    }
}
