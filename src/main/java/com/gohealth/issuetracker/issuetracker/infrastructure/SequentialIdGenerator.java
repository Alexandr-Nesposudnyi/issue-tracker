package com.gohealth.issuetracker.issuetracker.infrastructure;

import com.gohealth.issuetracker.issuetracker.application.IdGenerator;

import java.util.concurrent.atomic.AtomicInteger;

public class SequentialIdGenerator implements IdGenerator {

    private final AtomicInteger counter = new AtomicInteger(0);

    @Override
    public String nextId() {
        int n = counter.incrementAndGet();
        return "AD-" + n;
    }
}

