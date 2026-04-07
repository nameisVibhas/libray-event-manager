package com.kafka.springboot.spring_kafka.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class ObjectFactory {

    private final ObjectMapper objectMapper;

    public ObjectFactory (ObjectMapper objectMapper){
        this.objectMapper = objectMapper;
    }

    public <T> String writeValueAsString(T object) {
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error converting object to JSON string", e);
        }
    }
}
