package com.example.app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/.well-known/appspecific/**")
                .addResourceLocations("classpath:/META-INF/resources/")
                .resourceChain(true);
        registry.addResourceHandler("/com.chrome.devtools.json")
                .addResourceLocations("classpath:/META-INF/resources/");
    }
}