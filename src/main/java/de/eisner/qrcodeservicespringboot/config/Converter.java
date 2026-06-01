package de.eisner.qrcodeservicespringboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.BufferedImageHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverter;

import java.awt.image.BufferedImage;

/**
 * Configuration class for custom HTTP message converters.
 */
@Configuration
public class Converter {

    /**
     * Registers a {@link BufferedImageHttpMessageConverter} bean.
     * This allows Spring to automatically convert {@link java.awt.image.BufferedImage}
     * objects directly into HTTP response bodies (e.g., as PNG or JPEG).
     *
     * @return an instance of BufferedImageHttpMessageConverter
     */
    @Bean
    public HttpMessageConverter<BufferedImage> bufferedImageHttpMessageConverter() {
        return new BufferedImageHttpMessageConverter();
    }
}
