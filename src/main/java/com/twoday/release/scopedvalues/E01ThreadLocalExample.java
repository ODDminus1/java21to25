package com.twoday.release.scopedvalues;

public class E01ThreadLocalExample {
    private static final ThreadLocal<String> ORGNR = new ThreadLocal<>();

    static void main() throws InterruptedException {
        ORGNR.set("990432368");
        printOrgnr();
        Thread thread = new Thread(E01ThreadLocalExample::printOrgnr);
        thread.start();
        thread.join();
    }

    private static void printOrgnr() {
        System.out.printf("Fra tråd: %s orgnr: %s%n", Thread.currentThread(), ORGNR.get());
    }
}
