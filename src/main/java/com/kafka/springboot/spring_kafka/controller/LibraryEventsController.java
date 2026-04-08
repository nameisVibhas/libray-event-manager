package com.kafka.springboot.spring_kafka.controller;

import com.kafka.springboot.spring_kafka.domain.LibraryEvent;
import com.kafka.springboot.spring_kafka.model.ApiResponse;
import com.kafka.springboot.spring_kafka.model.OrderData;
import com.kafka.springboot.spring_kafka.processor.LibraryEventProcessor;
import com.kafka.springboot.spring_kafka.processor.OrderDataProcessor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
@RequestMapping("/api")
public class LibraryEventsController {

    private final OrderDataProcessor orderDataProcessor;
    private final LibraryEventProcessor libraryEventProcessor;

    //Constructor Ingestion
    public LibraryEventsController(OrderDataProcessor orderDataProcessor,
                                   LibraryEventProcessor libraryEventProcessor){
        this.orderDataProcessor = orderDataProcessor;
        this.libraryEventProcessor = libraryEventProcessor;
    }


    @PostMapping("/v1/libraryEvent")
    public ResponseEntity<LibraryEvent> postLibrayEvent(@RequestBody LibraryEvent libraryEvent){

        log.info("Recevied LibraryEvent : {}", libraryEvent);
        libraryEventProcessor.process(libraryEvent);
        return ResponseEntity.status(HttpStatus.CREATED).body(libraryEvent);
    }

    @PostMapping("/v1/deliver")
    public ResponseEntity<String> callDelivery(@RequestBody OrderData orderData){

        log.info("Recevied Request for OrderData : {}", orderData);

        if(orderData== null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.BAD_REQUEST.toString());

        return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(orderDataProcessor.proccess(orderData));
    }
}
