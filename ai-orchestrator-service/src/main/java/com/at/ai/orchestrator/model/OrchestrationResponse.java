package com.at.ai.orchestrator.model;

import java.time.Instant;
import java.util.List;

public record OrchestrationResponse(

        String status,              // SUCCESS / FAILED
        String message,
        List<String> executedSteps,
        String traceId,
        Instant timestamp

) {}
