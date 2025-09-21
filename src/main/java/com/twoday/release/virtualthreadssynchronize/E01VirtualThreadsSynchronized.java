package com.twoday.release.virtualthreadssynchronize;

import java.util.concurrent.Executors;

public class E01VirtualThreadsSynchronized {
    static void main() {
        var syncronizedCounter = new SyncronizedCounter();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100_000; i++) {
                executor.submit(syncronizedCounter::increment);
            }
        }
        System.out.println(syncronizedCounter.count);
    }

    static class SyncronizedCounter {
        int count = 0;

        void increment() {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            synchronized (this) {
                count++;
            }
        }
    }
}
