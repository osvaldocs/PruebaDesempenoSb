package com.coopcredit.credit.infrastructure.config;

import io.micrometer.core.aop.TimedAspect;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MetricsConfig {

    @Bean
    public TimedAspect timedAspect(MeterRegistry registry) {
        return new TimedAspect(registry);
    }

    @Bean
    public Counter creditApplicationsCreated(MeterRegistry registry) {
        return Counter.builder("credit.applications.created")
                .description("Total credit applications created")
                .register(registry);
    }

    @Bean
    public Counter creditApplicationsApproved(MeterRegistry registry) {
        return Counter.builder("credit.applications.approved")
                .description("Total credit applications approved")
                .register(registry);
    }

    @Bean
    public Counter creditApplicationsRejected(MeterRegistry registry) {
        return Counter.builder("credit.applications.rejected")
                .description("Total credit applications rejected")
                .register(registry);
    }

    @Bean
    public Counter authenticationFailures(MeterRegistry registry) {
        return Counter.builder("auth.failures")
                .description("Total authentication failures")
                .register(registry);
    }

    @Bean
    public Counter affiliatesRegistered(MeterRegistry registry) {
        return Counter.builder("affiliates.registered")
                .description("Total affiliates registered")
                .register(registry);
    }
}
