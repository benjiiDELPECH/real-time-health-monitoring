package com.delpech.producer.domain;

import java.time.Instant;

public record VitalSign(
        PatientId patientId,
        int heartRate,
        double temperature,
        Instant timestamp
) {
    public VitalSign {
        if (heartRate < 30 || heartRate > 220)
            throw new IllegalArgumentException("heartRate out of range: " + heartRate);
        if (temperature < 34.0 || temperature > 42.0)
            throw new IllegalArgumentException("temperature out of range: " + temperature);
        if (timestamp == null)
            throw new IllegalArgumentException("timestamp required");
    }
}
