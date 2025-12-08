package com.twoday.release.moduleimport;

import module java.base; // Trenger nå kun denne

public class E02ModuleImport {
    static void main() {
        List<Integer> list = List.of(1, 2, 3);
        Set<Integer> set = Set.of(1, 2, 3);
        Map<Integer, String> map = Map.of(1, "A", 2, "B", 3, "C");
        BigInteger bigInt = BigInteger.ONE;
    }
}
