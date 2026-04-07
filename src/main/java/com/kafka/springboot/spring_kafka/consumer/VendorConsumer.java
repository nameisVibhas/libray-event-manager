package com.kafka.springboot.spring_kafka.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class VendorConsumer {


    @KafkaListener(id = "${geo.vendoraddress.request.topic.id}", topics = "${geo.vendoraddress.request.topic}", groupId = "${geo.vendoraddress.request.group-id}", containerFactory = "vendorAddressKafkaListenerContainerFactory")
    public void onMessage(
            @Payload String message,
            Acknowledgment acknowledgment,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.OFFSET) int offset,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition) {
        log.info("Topic = {}, Offset = {}, Partition = {}. Received Request message = {}", topic, offset, partition, message);
        try {
            acknowledgment.acknowledge();
            log.info("Message acknowledged successfully for Topic = {}, Offset = {}, Partition = {}", topic, offset, partition);
        } catch (Exception e) {
            log.error("Error acknowledging message for Topic = {}, Offset = {}, Partition = {}: {}", topic, offset, partition, e.getMessage(), e);
        }




        log.info("Received message :{}", message);
    }
}
