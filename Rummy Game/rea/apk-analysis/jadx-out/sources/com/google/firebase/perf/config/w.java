package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends x<Float> {
    private static w a;

    private w() {
    }

    protected static synchronized w e() {
        if (a == null) {
            a = new w();
        }
        return a;
    }

    @Override // com.google.firebase.perf.config.x
    protected String a() {
        return "com.google.firebase.perf.TraceSamplingRate";
    }

    @Override // com.google.firebase.perf.config.x
    protected String c() {
        return "fpr_vc_trace_sampling_rate";
    }

    protected Float d() {
        return Float.valueOf(1.0f);
    }
}
