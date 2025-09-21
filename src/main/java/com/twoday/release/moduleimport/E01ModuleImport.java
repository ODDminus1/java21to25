package com.twoday.release.moduleimport;

// Trengte fra tidligere import per package
import java.util.List;
import java.util.Map;
import java.util.Set;

public class E01ModuleImport {
    static void main() {
        List<Integer> list = List.of(1, 2, 3);
        Set<Integer> set = Set.of(1, 2, 3);
        Map<Integer, String> map = Map.of(1, "A", 2, "B", 3, "C");
    }
}
