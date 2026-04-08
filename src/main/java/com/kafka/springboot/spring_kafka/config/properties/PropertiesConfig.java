package com.kafka.springboot.spring_kafka.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
@Setter
public class PropertiesConfig {

    @Value("${spring.application.name}")
    private String appName;

    @Value("${library.event.request.topic.id}")
    private String libraryEventGroupId;
}
