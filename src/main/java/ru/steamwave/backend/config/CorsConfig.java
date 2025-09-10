package ru.steamwave.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // для всех URL
                        .allowedOrigins("http://localhost:3000", "https://fqngfc4t-3000.euw.devtunnels.ms") // можно "*" для всех
                        .allowedMethods("*") // GET, POST, PUT, DELETE и т.д.
                        .allowedHeaders("*");
            }
        };
    }
}

