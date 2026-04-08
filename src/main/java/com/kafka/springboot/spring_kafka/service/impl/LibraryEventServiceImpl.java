package com.kafka.springboot.spring_kafka.service.impl;

import com.kafka.springboot.spring_kafka.domain.LibraryEvent;
import com.kafka.springboot.spring_kafka.producer.LibrarayEventProducer;
import com.kafka.springboot.spring_kafka.service.LibraryEventService;
import org.springframework.stereotype.Service;

@Service
public class LibraryEventServiceImpl implements LibraryEventService {

    private final LibrarayEventProducer librarayEventProducer;

    public LibraryEventServiceImpl(LibrarayEventProducer librarayEventProducer){
        this.librarayEventProducer=librarayEventProducer;
    }

    @Override
    public void process(LibraryEvent libraryEvent) {

        if (libraryEvent==null)
            return;

        librarayEventProducer.sendLibraryEvent(libraryEvent);
    }
}
