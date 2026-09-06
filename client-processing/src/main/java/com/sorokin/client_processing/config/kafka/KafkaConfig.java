package com.sorokin.client_processing.config.kafka;

import com.sorokin.client_processing.DTO.CardCreationEvent;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.*;

@Configuration
@EnableConfigurationProperties(KafkaConfig.KafkaCardProperties.class)
public class KafkaConfig {

    @Bean
    public ProducerFactory<String, CardCreationEvent> buildProducerFactory(KafkaCardProperties kafkaCardProperties) {
        return new DefaultKafkaProducerFactory<>(kafkaCardProperties.getProperties().buildProducerProperties());
    }

    @Bean(name = "cardKafkaTemplate")
    public KafkaTemplate<String,CardCreationEvent> buildKafkaTemplate(ProducerFactory<String,CardCreationEvent> producerFactory, @Value("${card.topic}") String cardTopic)  {
        var template = new KafkaTemplate<>(producerFactory);
        template.setDefaultTopic(cardTopic);
        return new KafkaTemplate<>(producerFactory);
    }


    @Data
    @ConfigurationProperties(prefix = "card.kafka")
    public static class KafkaCardProperties {
        private KafkaProperties properties;
    }
}
