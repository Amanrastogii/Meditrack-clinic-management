package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {

    private static IdGenerator instance;   // Singleton instance
    private AtomicInteger counter;

    // Private constructor
    private IdGenerator() {
        counter = new AtomicInteger(0);
    }

    // Lazy Initialization Singleton
    public static synchronized IdGenerator getInstance() {
        if (instance == null) {
            instance = new IdGenerator();
        }
        return instance;
    }

    public String generateId(String prefix) {
        return prefix + counter.incrementAndGet();
    }
}
