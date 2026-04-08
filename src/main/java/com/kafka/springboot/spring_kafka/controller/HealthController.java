package com.kafka.springboot.spring_kafka.controller;

import com.kafka.springboot.spring_kafka.config.properties.PropertiesConfig;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    private final PropertiesConfig propertiesConfig;

    public HealthController(PropertiesConfig propertiesConfig){
        this.propertiesConfig = propertiesConfig;
    }

    @GetMapping(value = "/health", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getHealth(){
        return new ResponseEntity<>(propertiesConfig.getAppName()+ ": service is up and running.", HttpStatus.CREATED );

    }


}
