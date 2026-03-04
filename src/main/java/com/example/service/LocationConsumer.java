package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.example.model.LocationData;
import com.example.model.LocationEntity;
import com.example.repository.LocationRepository;

@Component
public class LocationConsumer {

    @Autowired
    private LocationRepository repository;

    @KafkaListener(topics = "location-topic", groupId = "geo-group")
    public void consume(LocationData data) {
        LocationEntity entity = new LocationEntity();
        entity.setLatitude(data.getLatitude());
        entity.setLongitude(data.getLongitude());
        entity.setTimestamp(data.getTimestamp());
        entity.setDeviceId(data.getDeviceId());
        repository.save(entity);
    }
    
}

