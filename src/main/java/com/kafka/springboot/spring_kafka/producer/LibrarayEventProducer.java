package com.kafka.springboot.spring_kafka.producer;

import com.kafka.springboot.spring_kafka.domain.LibraryEvent;
import com.kafka.springboot.spring_kafka.util.ObjectFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class LibrarayEventProducer {

    @Value("${library.event.request.topic}")
    private String topic;

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectFactory objectFactory;

    public LibrarayEventProducer(KafkaTemplate<String, String> kafkaTemplate,
                                 ObjectFactory objectFactory){
        this.kafkaTemplate = kafkaTemplate;
        this.objectFactory = objectFactory;
    }


    public void sendLibraryEvent(LibraryEvent libraryEvent){
        var key = libraryEvent.libraryEventID().toString();
        var value = objectFactory.writeValueAsString(libraryEvent);

        var completableFuture = kafkaTemplate.send(topic, key, value);

        completableFuture.whenComplete((sendResult, throwable) -> {
            if (throwable != null){
                handFaliure(key, value, throwable);
            } else {
                handleSucess(key, value, sendResult);
            }
        });
    }

    private void handleSucess(String key, String value, SendResult<String, String> sendResult) {
        log.info("Message sent sucessfully for they key :{} amd the value: {}, amd the partition: {}", key, value, sendResult.getRecordMetadata().partition());
    }

    private void handFaliure(String  key, String value, Throwable throwable) {
        log.error("Error sending the message: {}",throwable.getMessage(), throwable);
    }
}
