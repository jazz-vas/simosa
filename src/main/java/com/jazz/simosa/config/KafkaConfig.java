package com.jazz.simosa.config;

import com.jazz.simosa.cqrs.event.UserSignedUpEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConfig {
    @Bean
    public KafkaTemplate<String, UserSignedUpEvent> kafkaTemplate(ProducerFactory<String, UserSignedUpEvent> producerFactory) {
        return new KafkaTemplate<>(producerFactory);
    }
}