package com.example.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic locationTopic() {
        // topic name = "location-topic", 1 partition, replication factor = 1
        return new NewTopic("location-topic", 1, (short) 1);
    }
}
