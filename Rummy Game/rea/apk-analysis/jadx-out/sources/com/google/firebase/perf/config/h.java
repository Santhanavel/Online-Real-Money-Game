package com.google.firebase.perf.config;

import com.google.firebase.perf.BuildConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends x<String> {
    private static h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Long, String> f4814b = Collections.unmodifiableMap(new a());

    /* JADX INFO: compiled from: ConfigurationConstants.java */
    class a extends HashMap<Long, String> {
        a() {
            put(461L, "FIREPERF_AUTOPUSH");
            put(462L, "FIREPERF");
            put(675L, "FIREPERF_INTERNAL_LOW");
            put(676L, "FIREPERF_INTERNAL_HIGH");
        }
    }

    private h() {
    }

    public static synchronized h e() {
        if (a == null) {
            a = new h();
        }
        return a;
    }

    protected static String f(long j) {
        return f4814b.get(Long.valueOf(j));
    }

    protected static boolean g(long j) {
        return f4814b.containsKey(Long.valueOf(j));
    }

    @Override // com.google.firebase.perf.config.x
    protected String a() {
        return "com.google.firebase.perf.LogSourceName";
    }

    @Override // com.google.firebase.perf.config.x
    protected String c() {
        return "fpr_log_source";
    }

    protected String d() {
        return BuildConfig.TRANSPORT_LOG_SRC;
    }
}
