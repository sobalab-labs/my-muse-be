package com.sobalab.mymuse.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class MymuseApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(MymuseApiApplication.class, args);
    }

}
