package com.example.demo.constants;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration
@PropertySources({@PropertySource("classpath:dev-application.properties")})
public class ApllicationConstants {
    public final static String applicationName="spring.application.name";
}
