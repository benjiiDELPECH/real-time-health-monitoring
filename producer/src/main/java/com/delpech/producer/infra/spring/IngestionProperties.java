package com.delpech.producer.infra.spring;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(
        prefix = "ingestion"
)
public record IngestionProperties (
        String baseUrl
) {
    public IngestionProperties {
        if (baseUrl == null || baseUrl.isBlank())
            throw new IllegalArgumentException("ingestion.base-url is required");
    }
}
