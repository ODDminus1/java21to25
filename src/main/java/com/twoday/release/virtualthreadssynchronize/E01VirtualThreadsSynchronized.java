package com.twoday.release.virtualthreadssynchronize;

import java.util.concurrent.Executors;

public class E01VirtualThreadsSynchronized {
    static void main() {
        var synchronizedSleeper = new SynchronizedSleeper();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100_000; i++) {
                executor.submit(synchronizedSleeper::run);
            }
            executor.submit(() -> System.out.println("Hei"));
        }
    }

    static class SynchronizedSleeper {
        void run() {
            try {
                synchronized (this) {
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
