package com.kafka.springboot.spring_kafka.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.processing.Pattern;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;

@Getter
@Service
@RequiredArgsConstructor
@Component
public class OrderData {

    @NotBlank(message = "orderID cannot be empty")
    private String orderID;

    @NotBlank(message = "addressLine cannot be empty")
    @Size(max = 255, message = "addressLine too long")
    private String addressLine;

    @NotBlank(message = "city cannot be empty")
    private String city;

    @NotBlank(message = "state cannot be empty")
    private String state;

    @NotBlank(message = "pincode cannot be empty")
    private String pincode;

    @NotBlank(message = "country cannot be empty")
    private String country;

    @NotNull(message = "createdTimestamp cannot be null")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSX", timezone = "UTC")
    private Instant createdTimestamp;

    @NotNull(message = "latitude cannot be null")
    @DecimalMin(value = "-90.0", inclusive = true, message = "Latitude must be >= -90")
    @DecimalMax(value = "90.0", inclusive = true, message = "Latitude must be <= 90")
    private Double latitude;

    @NotNull(message = "longitude cannot be null")
    @DecimalMin(value = "-180.0", inclusive = true, message = "Longitude must be >= -180")
    @DecimalMax(value = "180.0", inclusive = true, message = "Longitude must be <= 180")
    private Double longitude;

}
