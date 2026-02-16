package com.delpech.producer.infra.spring;

import com.delpech.producer.application.EmitVitalUseCase;
import com.delpech.producer.application.VitalSenderPort;
import com.delpech.producer.infra.VitalScheduler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ProducerConfig {
    @Bean
    public WebClient webClient(
            IngestionProperties properties
    ) {
        return WebClient.builder()
                .baseUrl(properties.baseUrl())
                .build();
    }
    @Bean
    public EmitVitalUseCase emitVitalUseCase(
            VitalSenderPort sender
    ) {
        return new EmitVitalUseCase(sender);
    }
}
