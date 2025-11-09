package com.example.demo.controller;

import com.example.demo.properties.VersionProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class VersionController implements InitializingBean {

    private final VersionProperties properties;

    private Map<String, String> versionResponse;

    @GetMapping(value = "/version",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> getVersion() {
        return versionResponse;
    }

    @Override
    public void afterPropertiesSet() {
        Instant instant = Instant.parse(properties.getBuildTime());
        ZonedDateTime jakartaTime = instant.atZone(ZoneId.of("Asia/Jakarta"));
        String formattedTime = jakartaTime.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        versionResponse = new LinkedHashMap<>();
        versionResponse.put("maven.groupId", properties.getGroupId());
        versionResponse.put("maven.artifactId", properties.getArtifactId());
        versionResponse.put("maven.pom.version", properties.getVersion());
        versionResponse.put("maven.build.time", formattedTime);
    }
}
