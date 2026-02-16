package com.delpech.producer.domain;

public record PatientId(
        String value
) {
    public PatientId {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("patientId required");
    }

    public static PatientId of(String value) {
        return new PatientId(value);
    }
}
