package com.genisson.sotc;

public final class AndroidPerformanceDefaultsTest {
    public static void main(String[] args) {
        long gib = 1024L * 1024 * 1024;
        check(!AndroidPerformanceDefaults.useLowPreset(0), "unknown RAM must not be classified");
        check(!AndroidPerformanceDefaults.useLowPreset(-1), "negative RAM must not be classified");
        check(AndroidPerformanceDefaults.useLowPreset(3 * gib), "3 GiB phone should use the low preset");
        check(AndroidPerformanceDefaults.useLowPreset(4 * gib), "4 GiB phone should use the low preset");
        check(!AndroidPerformanceDefaults.useLowPreset(4 * gib + 1),
                "devices above 4 GiB should keep their existing default");
        check(!AndroidPerformanceDefaults.useLowPreset(6 * gib), "6 GiB phone should keep its existing default");
        System.out.println("Android low-memory graphics default tests passed.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
