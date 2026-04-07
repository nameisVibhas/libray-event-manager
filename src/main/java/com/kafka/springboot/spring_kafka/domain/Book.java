package com.kafka.springboot.spring_kafka.domain;

public record Book(
        Integer bookId,
        String bookName,
        String bookAuthor
) {
}
