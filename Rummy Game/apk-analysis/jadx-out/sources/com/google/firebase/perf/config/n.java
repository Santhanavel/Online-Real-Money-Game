package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends x<Boolean> {
    private static n a;

    protected n() {
    }

    protected static synchronized n e() {
        if (a == null) {
            a = new n();
        }
        return a;
    }

    @Override // com.google.firebase.perf.config.x
    protected String a() {
        return "com.google.firebase.perf.SdkEnabled";
    }

    @Override // com.google.firebase.perf.config.x
    protected String c() {
        return "fpr_enabled";
    }

    protected Boolean d() {
        return Boolean.TRUE;
    }
}
