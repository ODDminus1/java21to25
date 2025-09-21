package com.twoday.release.moduleimport;

import module java.base;
import module java.sql;

// Siden både java.base og java.sql inneholder Date, kan base sin versjon velges ved å eksplisitt velge denne
import java.util.Date;

public class E03ModuleImport {
    static void main() {
        new Date();
    }
}
