package com.kafka.springboot.spring_kafka.domain;

public record LibraryEvent(
        Integer libraryEventID,
        LibraryEventType libraryEventType,
        Book book
) {




}
