package com.genisson.sotc;

import java.util.Set;

/** Conservative first-run graphics defaults for phones with 4 GiB RAM or less. */
final class AndroidPerformanceDefaults {
    static final String INITIALIZED_KEY = "android_low_memory_defaults_v1";
    static final long LOW_MEMORY_LIMIT_BYTES = 4L * 1024L * 1024L * 1024L;

    // Options that change rendering, image quality, or frame presentation.
    // VOLUME and SHOW_FPS are deliberately excluded: saving audio or the FPS
    // overlay must not suppress the first-run graphics profile on a small phone.
    private static final String[] GRAPHICS_OPTION_KEYS = {
        "PRESET", "RENDER_SCALE", "ANTI_ALIASING", "TEXTURE_FILTER", "MODEL_DETAIL", "EFFECT_DETAIL",
        "FRAME_GENERATION", "CAP_30", "SCREEN_MODE", "VSYNC", "UPSCALE_FSR",
        "BLOOM", "BLOOM_STRENGTH", "BLOOM_ROUNDS", "BLOOM_SPREAD", "VERTEX_FOG", "FOG_AMOUNT",
        "DEPTH_FOG", "GLOW", "DEPTH_OF_FIELD", "SHADOWS", "PARTICLES", "SCREEN_BLUR",
        "FEEDBACK", "REFLECTIONS", "REFRACTION"
    };

    private AndroidPerformanceDefaults() { }

    static boolean useLowPreset(long totalMemoryBytes) {
        return totalMemoryBytes > 0 && totalMemoryBytes <= LOW_MEMORY_LIMIT_BYTES;
    }

    static boolean hasSavedGraphicsOptions(Set<String> preferenceKeys) {
        if (preferenceKeys == null || preferenceKeys.isEmpty()) return false;
        for (String key : GRAPHICS_OPTION_KEYS) {
            if (preferenceKeys.contains(key)) return true;
        }
        return false;
    }
}
