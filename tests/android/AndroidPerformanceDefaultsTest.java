package com.genisson.sotc;

import java.util.Set;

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

        check(!AndroidPerformanceDefaults.hasSavedGraphicsOptions(Set.of()),
                "empty preferences should allow the low-memory preset");
        check(AndroidPerformanceDefaults.hasSavedGraphicsOptions(Set.of("PRESET")),
                "a saved preset must be preserved");
        check(AndroidPerformanceDefaults.hasSavedGraphicsOptions(Set.of("RENDER_SCALE")),
                "a saved render scale must be preserved");
        check(AndroidPerformanceDefaults.hasSavedGraphicsOptions(Set.of("SHADOWS")),
                "a saved visual effect must be preserved");
        check(AndroidPerformanceDefaults.hasSavedGraphicsOptions(Set.of("VSYNC")),
                "a saved frame-presentation option must be preserved");
        check(AndroidPerformanceDefaults.hasSavedGraphicsOptions(Set.of("VOLUME", "PRESET")),
                "a saved graphics option must be preserved alongside audio settings");
        check(!AndroidPerformanceDefaults.hasSavedGraphicsOptions(Set.of("VOLUME")),
                "saving only volume must not suppress the low-memory preset");
        check(!AndroidPerformanceDefaults.hasSavedGraphicsOptions(Set.of("SHOW_FPS")),
                "saving only the FPS counter must not suppress the low-memory preset");
        check(!AndroidPerformanceDefaults.hasSavedGraphicsOptions(Set.of("fps_position")),
                "saving only the FPS counter position must not suppress the low-memory preset");

        System.out.println("Android low-memory graphics default tests passed.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
