package com.kafka.springboot.spring_kafka.processor;

import com.kafka.springboot.spring_kafka.model.OrderData;
import com.kafka.springboot.spring_kafka.service.OrderDataService;
import com.kafka.springboot.spring_kafka.util.StringUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class OrderDataProcessor {

    private final OrderDataService orderDataService;


    public OrderDataProcessor (OrderDataService orderDataService){
        this.orderDataService = orderDataService;
    }

    public String proccess(OrderData orderData){

        if (orderData == null)
            return null;

        validateRequest(orderData);

        orderDataService.handelRequest(orderData);
        return null;
    }

    private void validateRequest(OrderData orderData) {
        String addressLine = orderData.getAddressLine();
        String orderId = orderData.getOrderID();
        String pincode = orderData.getPincode();



        if (StringUtil.isNullOrEmptyOrBlank(addressLine))
            return;

        if (StringUtil.isNullOrEmptyOrBlank(orderId))
            return;

        if(isValidPincode(pincode))
            return;
    }

    public static boolean isValidPincode(String pincode) {
        if (pincode == null) {
            return false;
        }
        return pincode.matches("^[1-9][0-9]{5}$");
    }
}
