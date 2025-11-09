package com.example.demo;

import com.example.demo.properties.VersionProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@EnableConfigurationProperties({
        VersionProperties.class
})
@PropertySource(
        ignoreResourceNotFound = true,
        value = "classpath:version.properties"
)
public class VersionAutoConfiguration {
}