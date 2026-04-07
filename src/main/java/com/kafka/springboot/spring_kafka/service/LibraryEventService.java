package com.kafka.springboot.spring_kafka.service;

import com.kafka.springboot.spring_kafka.domain.LibraryEvent;

public interface LibraryEventService {

    public void process(LibraryEvent libraryEvent);
}
