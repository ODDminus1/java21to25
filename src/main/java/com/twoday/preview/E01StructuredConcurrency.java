package com.twoday.preview;

import java.util.Random;
import java.util.concurrent.StructuredTaskScope;
import java.util.stream.IntStream;

public class E01StructuredConcurrency {
    static final ScopedValue<String> ORGNR = ScopedValue.newInstance();
    static final Random RANDOM = new Random();

    static void main() {
        ScopedValue.where(ORGNR, "990432368")
                .run(E01StructuredConcurrency::runTask);
    }

    private static void runTask() {
        try (var scope = StructuredTaskScope.open()) {
            var subtasks = IntStream.range(0, 10)
                    .mapToObj(_ -> scope.fork(E01StructuredConcurrency::sleepAndGetSleepDurationMs))
                    .toList();
            scope.join();
            var reduce = subtasks.stream()
                    .map(StructuredTaskScope.Subtask::get)
                    .reduce(0, Integer::sum);
            System.out.printf("Total kjøretid: %s%n", reduce);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static int sleepAndGetSleepDurationMs() {
        try {
            int millis = RANDOM.nextInt(10_000);
            Thread.sleep(millis);
            System.out.printf("Tråd: %s printer orgnummer: %s%n", Thread.currentThread(), ORGNR.get());
            return millis;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
