package com.kafka.springboot.spring_kafka.processor;

import com.kafka.springboot.spring_kafka.domain.LibraryEvent;
import com.kafka.springboot.spring_kafka.service.LibraryEventService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
@Slf4j
@Component
public class LibraryEventProcessor {

    private final LibraryEventService libraryEventService;
    private LibraryEventProcessor (LibraryEventService libraryEventService){
        this.libraryEventService=libraryEventService;
    }
    public void process(LibraryEvent libraryEvent){

        if (libraryEvent==null){
            log.error("Library Event is null:{}", libraryEvent);
            return;
        }

        libraryEventService.process(libraryEvent);

    }
}
