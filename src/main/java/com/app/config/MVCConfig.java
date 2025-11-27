package com.app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import static com.app.controller.global.Global.uploadPath;

@Configuration
public class MVCConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String path = uploadPath;

        registry.addResourceHandler("/css/**").addResourceLocations("file:" + path + "/css/");
        registry.addResourceHandler("/fonts/**").addResourceLocations("file:" + path + "/fonts/");
        registry.addResourceHandler("/img/**").addResourceLocations("file:" + path + "/img/");
        registry.addResourceHandler("/js/**").addResourceLocations("file:" + path + "/js/");
        registry.addResourceHandler("/scss/**").addResourceLocations("file:" + path + "/scss/");
    }
}
