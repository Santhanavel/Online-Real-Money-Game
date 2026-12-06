package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends x<Boolean> {
    private static e a;

    private e() {
    }

    protected static synchronized e e() {
        if (a == null) {
            a = new e();
        }
        return a;
    }

    @Override // com.google.firebase.perf.config.x
    protected String b() {
        return "firebase_performance_collection_deactivated";
    }

    protected Boolean d() {
        return Boolean.FALSE;
    }
}
