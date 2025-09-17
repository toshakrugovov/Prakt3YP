package com.example.project2.config;

import com.example.project2.converter.StringToCustomerConverter;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final StringToCustomerConverter stringToCustomerConverter;

    public WebConfig(StringToCustomerConverter stringToCustomerConverter) {
        this.stringToCustomerConverter = stringToCustomerConverter;
    }

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(stringToCustomerConverter);
    }
}
