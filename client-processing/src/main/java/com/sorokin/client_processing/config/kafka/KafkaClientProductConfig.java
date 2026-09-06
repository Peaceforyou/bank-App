package com.sorokin.client_processing.config.kafka;

import com.sorokin.client_processing.DTO.ClientProductEvent;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

@Configuration
@EnableConfigurationProperties(KafkaClientProductConfig.KafkaClientProductProperties.class)
public class KafkaClientProductConfig {

    @Bean
    public ProducerFactory<String, ClientProductEvent> buildProducerFactory(KafkaClientProductProperties kafkaCardProperties) {
        return new DefaultKafkaProducerFactory<>(kafkaCardProperties.getProperties().buildProducerProperties());
    }

    @Bean(name = "clientProductKafkaTemplate")
    public KafkaTemplate<String, ClientProductEvent> buildKafkaTemplate(ProducerFactory<String, ClientProductEvent> producerFactory) {
        return new KafkaTemplate<>(producerFactory);
    }


    @Data
    @ConfigurationProperties(prefix = "client-product.kafka")
    public static class KafkaClientProductProperties {
        private KafkaProperties properties;
    }
}
