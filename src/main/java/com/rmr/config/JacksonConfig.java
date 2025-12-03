package com.rmr.config;

import org.n52.jackson.datatype.jts.JtsModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JacksonConfig {
    @Bean
    public JtsModule jtsModule() {
        // Este módulo le enseña a Jackson cómo convertir tipos como Point, Polygon, etc.
        // a formato GeoJSON estándar.
        return new JtsModule();
    }
    
}
