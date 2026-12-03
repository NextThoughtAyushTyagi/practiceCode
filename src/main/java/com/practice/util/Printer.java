package com.practice.util;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.Supplier;

/** Small helpers for printing and quick checks while practicing. */
public final class Printer {
    private Printer() {}

    public static void print(Object o) {
        if (o instanceof int[] a) System.out.println(Arrays.toString(a));
        else if (o instanceof long[] a) System.out.println(Arrays.toString(a));
        else if (o instanceof char[] a) System.out.println(Arrays.toString(a));
        else if (o instanceof boolean[] a) System.out.println(Arrays.toString(a));
        else if (o instanceof double[] a) System.out.println(Arrays.toString(a));
        else if (o instanceof int[][] a) Arrays.stream(a).map(Arrays::toString).forEach(System.out::println);
        else if (o instanceof char[][] a) Arrays.stream(a).map(Arrays::toString).forEach(System.out::println);
        else if (o instanceof Object[] a) System.out.println(Arrays.deepToString(a));
        else System.out.println(o);
    }

    /** Prints PASS/FAIL comparing expected vs actual (deep equality for arrays). */
    public static void check(String name, Object expected, Object actual) {
        boolean ok = Objects.deepEquals(expected, actual);
        System.out.printf("[%s] %s | expected=%s actual=%s%n", ok ? "PASS" : "FAIL", name, str(expected), str(actual));
    }

    /** Times a piece of code and prints elapsed ms. */
    public static <T> T time(String label, Supplier<T> work) {
        long start = System.nanoTime();
        T result = work.get();
        System.out.printf("%s took %.3f ms%n", label, (System.nanoTime() - start) / 1e6);
        return result;
    }

    private static String str(Object o) {
        if (o instanceof int[] a) return Arrays.toString(a);
        if (o instanceof Object[] a) return Arrays.deepToString(a);
        return String.valueOf(o);
    }
}
