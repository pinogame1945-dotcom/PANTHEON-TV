package com.pantheon.tv;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
public class AppOrderTest {
    public static void main(String[] args) {
        List<String> installed = new ArrayList<>(Arrays.asList(
                "com.dazn", "jp.ne.docomo.lemino.androidtv", "com.unknown",
                "jp.co.tver.tvapp", "com.google.android.youtube.tv", "input:hardware",
                "com.netflix.ninja", "com.amazon.amazonvideo.livingroom",
                "com.disney.disneyplus", "com.dmm.app.androidtv"));
        installed.sort((a,b) -> Integer.compare(AppOrder.priority(a,a), AppOrder.priority(b,b)));
        List<String> expected = Arrays.asList("input:hardware", "com.google.android.youtube.tv",
                "jp.co.tver.tvapp", "com.netflix.ninja", "com.amazon.amazonvideo.livingroom",
                "jp.ne.docomo.lemino.androidtv", "com.disney.disneyplus", "com.dmm.app.androidtv",
                "com.dazn", "com.unknown");
        if (!installed.equals(expected)) throw new AssertionError(installed);
        if (AppOrder.priority("other", "YouTube") != 10) throw new AssertionError("label fallback");
        System.out.println("App order tests passed");
    }
}