package com.ucacue.udipsai.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Mapea la URL "/descargas/**" a la carpeta física en tu disco C:
        registry.addResourceHandler("/descargas/**")
                .addResourceLocations("file:C:/Proyectos/UDIPSAI/udipsai-uploads/");
    }
}
