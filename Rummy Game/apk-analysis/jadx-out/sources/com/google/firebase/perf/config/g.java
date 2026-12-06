package com.google.firebase.perf.config;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends x<Float> {
    private static g a;

    private g() {
    }

    protected static synchronized g e() {
        if (a == null) {
            a = new g();
        }
        return a;
    }

    @Override // com.google.firebase.perf.config.x
    protected String a() {
        return "com.google.firebase.perf.FragmentSamplingRate";
    }

    @Override // com.google.firebase.perf.config.x
    protected String b() {
        return "fragment_sampling_percentage";
    }

    @Override // com.google.firebase.perf.config.x
    protected String c() {
        return "fpr_vc_fragment_sampling_rate";
    }

    protected Float d() {
        return Float.valueOf(0.0f);
    }
}
