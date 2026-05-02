package com.at.ai.orchestrator.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;

import java.io.IOException;
import java.util.UUID;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class TraceFilter extends OncePerRequestFilter {

    private static final String TRACE_HEADER = "X-TRACE-ID";
    private static final String TRACE_KEY = "traceId";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            jakarta.servlet.FilterChain filterChain
    ) throws jakarta.servlet.ServletException, IOException {

        try {
            String traceId = request.getHeader(TRACE_HEADER);

            if (traceId == null || traceId.isBlank()) {
                traceId = UUID.randomUUID().toString();
            }

            // store in MDC (for logging)
            MDC.put(TRACE_KEY, traceId);

            // return in response
            response.setHeader(TRACE_HEADER, traceId);

            filterChain.doFilter(request, response);

        } finally {
            MDC.clear();
        }
    }
}