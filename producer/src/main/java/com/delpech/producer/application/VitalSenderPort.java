package com.delpech.producer.application;

import com.delpech.producer.domain.VitalSign;

public interface VitalSenderPort {
    EmitVitalResult send(VitalSign vital);
}
