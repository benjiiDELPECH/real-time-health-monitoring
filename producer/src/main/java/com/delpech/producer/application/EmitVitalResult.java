package com.delpech.producer.application;

import com.delpech.producer.domain.VitalSign;

public sealed interface EmitVitalResult {
    record Send(VitalSign vital) implements EmitVitalResult {}
    record Failed(String reason) implements EmitVitalResult {}
}
