package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends x<Float> {
    private static t a;

    private t() {
    }

    public static synchronized t e() {
        if (a == null) {
            a = new t();
        }
        return a;
    }

    @Override // com.google.firebase.perf.config.x
    protected String a() {
        return "com.google.firebase.perf.SessionSamplingRate";
    }

    @Override // com.google.firebase.perf.config.x
    protected String b() {
        return "sessions_sampling_percentage";
    }

    @Override // com.google.firebase.perf.config.x
    protected String c() {
        return "fpr_vc_session_sampling_rate";
    }

    protected Float d() {
        return Float.valueOf(0.01f);
    }
}
