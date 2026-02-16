package com.delpech.producer.infra;

import com.delpech.producer.application.EmitVitalUseCase;
import com.delpech.producer.domain.PatientId;
import com.delpech.producer.domain.VitalSign;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Random;

@Component
public class VitalScheduler {
    private final EmitVitalUseCase useCase;
    private final Random random = new Random();

    public VitalScheduler(EmitVitalUseCase useCase) {
        this.useCase = useCase;
    }

    @Scheduled(fixedRate = 2000)
    void tick() {
        var vital = new VitalSign(
                PatientId.of("patient-1"),
                60 + random.nextInt(41),  // 60-100 bpm
                36.0 + random.nextDouble() * 1.5,         // 36.0-37.5 C
                Instant.now()                             // horloge ici, pas dans le domain
        );
        useCase.execute(vital);
    }
}
