package com.example.ems.controller;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;


@Component
public class VisitCounter {
    private final Counter counter;
    public VisitCounter(MeterRegistry registry) {
        this.counter = registry.counter("custom.visit.counter");
    }
    public void increment() {
        counter.increment();
    }
}
