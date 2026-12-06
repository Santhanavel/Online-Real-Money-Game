package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends x<Boolean> {
    private static f a;

    private f() {
    }

    protected static synchronized f d() {
        if (a == null) {
            a = new f();
        }
        return a;
    }

    @Override // com.google.firebase.perf.config.x
    protected String a() {
        return "isEnabled";
    }

    @Override // com.google.firebase.perf.config.x
    protected String b() {
        return "firebase_performance_collection_enabled";
    }
}
