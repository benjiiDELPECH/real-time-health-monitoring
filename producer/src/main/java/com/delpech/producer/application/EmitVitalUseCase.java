package com.delpech.producer.application;

import com.delpech.producer.domain.VitalSign;

public class EmitVitalUseCase {
    private final VitalSenderPort sender;

    public EmitVitalUseCase(VitalSenderPort sender) {
        this.sender = sender;
    }

    public EmitVitalResult execute(VitalSign vital) {
        return sender.send(vital);
    }
}
