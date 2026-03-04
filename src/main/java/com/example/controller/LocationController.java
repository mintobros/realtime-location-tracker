package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.LocationData;
import com.example.service.LocationConsumer;

@RestController
@RequestMapping("/api")
public class LocationController {

    @Autowired
    private KafkaTemplate<String, LocationData> kafkaTemplate;
    
    @Autowired
    private LocationConsumer consumer;

    private static final String TOPIC = "location-topic";

    @PostMapping("/location")
    public ResponseEntity<String> receiveLocation(@RequestBody LocationData locationData) {
    	System.out.println("Sending Location: " + locationData);

        kafkaTemplate.send(TOPIC, locationData);
        consumer.consume(locationData);
        return ResponseEntity.ok("Location received");
    }
    
    @GetMapping("/")
    public String home() {
        return "layout"; // without .html
    }

}
