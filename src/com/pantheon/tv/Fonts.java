package com.pantheon.tv;
import android.content.res.AssetManager;
import android.graphics.Typeface;
/** Use Android's own Japanese-capable fallback fonts; no bundled font. */
final class Fonts {
    private static final android.util.SparseArray<Typeface> cache = new android.util.SparseArray<>();
    private Fonts() {}
    static Typeface outfit(AssetManager assets, int weight) {
        Typeface t = cache.get(weight);
        if (t == null) {
            t = Typeface.create(Typeface.create("sans-serif", Typeface.NORMAL), Math.max(100, Math.min(900, weight)), false);
            cache.put(weight, t);
        }
        return t;
    }
}
