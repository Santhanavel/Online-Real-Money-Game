package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends x<Float> {
    private static k a;

    private k() {
    }

    protected static synchronized k e() {
        if (a == null) {
            a = new k();
        }
        return a;
    }

    @Override // com.google.firebase.perf.config.x
    protected String a() {
        return "com.google.firebase.perf.NetworkRequestSamplingRate";
    }

    @Override // com.google.firebase.perf.config.x
    protected String c() {
        return "fpr_vc_network_request_sampling_rate";
    }

    protected Float d() {
        return Float.valueOf(1.0f);
    }
}
