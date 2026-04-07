package com.kafka.springboot.spring_kafka.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
@Setter
public class PropertiesConfig {

    @Value("${spring.application.name}")
    private String appName;


    // Kafka Group Ids
    @Value("${geo.vendoraddress.audit.group-id}")
    private String vendorAuditGroupId;

    @Value("${geo.vendoraddress.request.group-id}")
    private String vendorAddressGroupId;

    @Value("${geo.seller.location.feedback.group-id}")
    private String sellerLocationFeedbackGroupId;
}
