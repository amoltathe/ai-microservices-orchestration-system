package com.at.ai.orchestrator.config;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;


@ConfigurationProperties(prefix = "orchestrator")
public class OrchestratorProperties {

    private Planner planner = new Planner();
    private Steps steps = new Steps();
    private Execution execution = new Execution(); // ✅ ADD THIS

    public Planner getPlanner() {
        return planner;
    }

    public Steps getSteps() {
        return steps;
    }
    public Execution getExecution() {
        return execution;
    }

    public void setExecution(Execution execution) {
        this.execution = execution;
    }

    public static class Planner {
        private int maxRetries;
        private boolean fallbackEnabled;
        private String provider; // ✅ ADD THIS

        public int getMaxRetries() { return maxRetries; }
        public void setMaxRetries(int maxRetries) { this.maxRetries = maxRetries; }

        public boolean isFallbackEnabled() { return fallbackEnabled; }

        public String getProvider() {
            return provider;
        }

        public void setProvider(String provider) {
            this.provider = provider;
        }

        public void setFallbackEnabled(boolean fallbackEnabled) {
            this.fallbackEnabled = fallbackEnabled;
        }
    }

    public static class Steps {
        private List<String> allowed;

        public List<String> getAllowed() {
            return allowed;
        }

        public void setAllowed(List<String> allowed) {
            this.allowed = allowed;
        }
    }
    // =========================
    // EXECUTION (NEW)
    // =========================
    public static class Execution {
        private String provider; // openai / ollama / local

        public String getProvider() {
            return provider;
        }

        public void setProvider(String provider) {
            this.provider = provider;
        }
    }
}