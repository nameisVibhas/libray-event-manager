package com.kafka.springboot.spring_kafka.service;

import com.kafka.springboot.spring_kafka.domain.LibraryEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

public interface LibraryEventService {

    public void process(LibraryEvent libraryEvent);
}
