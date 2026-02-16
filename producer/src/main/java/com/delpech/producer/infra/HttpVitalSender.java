package com.delpech.producer.infra;

import com.delpech.producer.application.EmitVitalResult;
import com.delpech.producer.application.VitalSenderPort;
import com.delpech.producer.domain.VitalSign;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class HttpVitalSender  implements VitalSenderPort {
    private static final Logger log = LoggerFactory.getLogger(HttpVitalSender.class);
    private final WebClient webClient;

    public HttpVitalSender(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public EmitVitalResult send(VitalSign vital) {
        try {
            webClient.post()
                    .uri("/vitals")
                    .bodyValue(vital)
                    .retrieve()
                    .toBodilessEntity()
                    .block();
            log.info("vital sent patientId={} heartRate={}", vital.patientId(), vital.heartRate());
            return new EmitVitalResult.Send(vital);
        } catch (Exception e) {
            log.error("vital send failed patientId={} reason={}", vital.patientId(), e.getMessage());
            return new EmitVitalResult.Failed(e.getMessage());
        }
    }
}
