package com.genisson.sotc;

/** Conservative first-run graphics defaults for phones with 4 GiB RAM or less. */
final class AndroidPerformanceDefaults {
    static final String INITIALIZED_KEY = "android_low_memory_defaults_v1";
    static final long LOW_MEMORY_LIMIT_BYTES = 4L * 1024L * 1024L * 1024L;

    private AndroidPerformanceDefaults() { }

    static boolean useLowPreset(long totalMemoryBytes) {
        return totalMemoryBytes > 0 && totalMemoryBytes <= LOW_MEMORY_LIMIT_BYTES;
    }
}
