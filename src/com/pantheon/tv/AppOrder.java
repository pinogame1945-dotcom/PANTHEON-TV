package com.pantheon.tv;

import java.util.Locale;

/** Stable priority for commonly used Japanese TV apps. Unlisted apps retain their Japanese sort. */
final class AppOrder {
    private AppOrder() {}

    static int priority(String pkg, String label) {
        String p = pkg.toLowerCase(Locale.ROOT), l = label.toLowerCase(Locale.ROOT);
        if (p.startsWith("input:") || p.equals("com.tcl.tv")) return 0;
        if (p.equals("com.google.android.youtube.tv") || l.equals("youtube")) return 10;
        if (p.startsWith("jp.co.tver.") || l.equals("tver")) return 20;
        if (p.startsWith("com.netflix.") || l.equals("netflix")) return 30;
        if (p.startsWith("com.amazon.amazonvideo.") || p.startsWith("com.amazon.avod.") || l.contains("prime video")) return 40;
        if (p.startsWith("jp.ne.docomo.lemino") || l.equals("lemino")) return 50;
        if (p.startsWith("tv.abema") || l.equals("abema")) return 60;
        if (p.startsWith("jp.unext.") || l.equals("u-next")) return 70;
        if (p.startsWith("com.disney.disneyplus") || l.contains("disney+")) return 80;
        if (p.startsWith("com.dmm.app.") || l.contains("dmm tv")) return 90;
        if (p.startsWith("com.dazn") || l.equals("dazn")) return 100;
        return 1000;
    }
}
