package com.teamzemo.bfhl_surendra;

import com.teamzemo.bfhl_surendra.config.BfhlProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(BfhlProperties.class)
public class BfhlSurendraApplication {

    public static void main(String[] args) {
        SpringApplication.run(BfhlSurendraApplication.class, args);
    }

}
