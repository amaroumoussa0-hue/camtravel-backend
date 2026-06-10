package com.camtravel.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "deuoywsnk",
                "api_key", "954287612193269",
                "api_secret", "tcOeU6Z_hOC55rImV0Eom116Tkw"
        ));
    }
}