package com.kafka.springboot.spring_kafka.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LibraryEventConsumer {

    @KafkaListener(topics = "${library.event.request.topic}", id = "${library.event.request.topic.id}")
    public void onMessage(@Payload String message){

        log.info("Received Message: {}", message);
    }
}
