package com.google.android.play.core.common;

import android.os.Bundle;
import com.google.android.play.core.internal.g;
import io.sentry.SentryBaseEvent;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final Map<String, Map<String, Integer>> a;

    static {
        new HashSet(Arrays.asList("app_update", "review"));
        new HashSet(Arrays.asList("native", "unity"));
        a = new HashMap();
        new g("PlayCoreVersion");
    }

    public static synchronized Map<String, Integer> a(String str) {
        if (!a.containsKey(str)) {
            HashMap map = new HashMap();
            map.put(SentryBaseEvent.DEFAULT_PLATFORM, 10900);
            a.put(str, map);
        }
        return a.get(str);
    }

    public static Bundle b(String str) {
        Bundle bundle = new Bundle();
        Map<String, Integer> mapA = a(str);
        bundle.putInt("playcore_version_code", mapA.get(SentryBaseEvent.DEFAULT_PLATFORM).intValue());
        if (mapA.containsKey("native")) {
            bundle.putInt("playcore_native_version", mapA.get("native").intValue());
        }
        if (mapA.containsKey("unity")) {
            bundle.putInt("playcore_unity_version", mapA.get("unity").intValue());
        }
        return bundle;
    }
}
