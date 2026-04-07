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
public class SellerConsumer {

    @KafkaListener(id = "${geo.seller.location.feedback.ingestion.topic.id}",
            topics = "${geo.seller.location.feedback.ingestion.topic}",
            groupId = "${geo.seller.location.feedback.group-id}",
            containerFactory = "sellerLocationFeedbackKafkaListenerContainerFactory")
    public void onMessage(
            @Payload String message,
            Acknowledgment acknowledgment,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.OFFSET) int offset,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition) {
        log.info("Topic = {}, Offset = {}, Partition = {}. Received Request message = {}", topic, offset, partition, message);
        acknowledgment.acknowledge();

        try {

            if(message == null) {
                log.error("Message = {}. Can not parse message.", message);
                return;
            }

            log.info("Recived Message :{}",message);

        }
        catch (Exception e) {
            log.error("Error processing message. Message = {}, Error = {}", message, e);
        }
    }
}
