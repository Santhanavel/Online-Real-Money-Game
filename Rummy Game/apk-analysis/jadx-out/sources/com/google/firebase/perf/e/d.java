package com.google.firebase.perf.e;

import android.app.Activity;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FrameMetricsRecorder.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f4822e = com.google.firebase.perf.g.a.e();
    private final Activity a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FrameMetricsAggregator f4823b;
    private final Map<Fragment, com.google.firebase.perf.metrics.c.a> c;
    private boolean d;

    public d(Activity activity) {
        this(activity, new FrameMetricsAggregator(), new HashMap());
    }

    static boolean a() {
        try {
            Class.forName("androidx.core.app.FrameMetricsAggregator");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private com.google.firebase.perf.util.c<com.google.firebase.perf.metrics.c.a> b() {
        if (!this.d) {
            f4822e.a("No recording has been started.");
            return com.google.firebase.perf.util.c.a();
        }
        SparseIntArray[] sparseIntArrayArrB = this.f4823b.b();
        if (sparseIntArrayArrB == null) {
            f4822e.a("FrameMetricsAggregator.mMetrics is uninitialized.");
            return com.google.firebase.perf.util.c.a();
        }
        if (sparseIntArrayArrB[0] != null) {
            return com.google.firebase.perf.util.c.e(com.google.firebase.perf.metrics.c.a(sparseIntArrayArrB));
        }
        f4822e.a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
        return com.google.firebase.perf.util.c.a();
    }

    public void c() {
        if (this.d) {
            f4822e.b("FrameMetricsAggregator is already recording %s", this.a.getClass().getSimpleName());
        } else {
            this.f4823b.a(this.a);
            this.d = true;
        }
    }

    public void d(Fragment fragment) {
        if (!this.d) {
            f4822e.a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            return;
        }
        if (this.c.containsKey(fragment)) {
            f4822e.b("Cannot start sub-recording because one is already ongoing with the key %s", fragment.getClass().getSimpleName());
            return;
        }
        com.google.firebase.perf.util.c<com.google.firebase.perf.metrics.c.a> cVarB = b();
        if (cVarB.d()) {
            this.c.put(fragment, cVarB.c());
        } else {
            f4822e.b("startFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        }
    }

    public com.google.firebase.perf.util.c<com.google.firebase.perf.metrics.c.a> e() {
        if (!this.d) {
            f4822e.a("Cannot stop because no recording was started");
            return com.google.firebase.perf.util.c.a();
        }
        if (!this.c.isEmpty()) {
            f4822e.a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
            this.c.clear();
        }
        com.google.firebase.perf.util.c<com.google.firebase.perf.metrics.c.a> cVarB = b();
        try {
            this.f4823b.c(this.a);
            this.f4823b.d();
            this.d = false;
            return cVarB;
        } catch (IllegalArgumentException e2) {
            f4822e.k("View not hardware accelerated. Unable to collect FrameMetrics. %s", e2.toString());
            return com.google.firebase.perf.util.c.a();
        }
    }

    public com.google.firebase.perf.util.c<com.google.firebase.perf.metrics.c.a> f(Fragment fragment) {
        if (!this.d) {
            f4822e.a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
            return com.google.firebase.perf.util.c.a();
        }
        if (!this.c.containsKey(fragment)) {
            f4822e.b("Sub-recording associated with key %s was not started or does not exist", fragment.getClass().getSimpleName());
            return com.google.firebase.perf.util.c.a();
        }
        com.google.firebase.perf.metrics.c.a aVarRemove = this.c.remove(fragment);
        com.google.firebase.perf.util.c<com.google.firebase.perf.metrics.c.a> cVarB = b();
        if (cVarB.d()) {
            return com.google.firebase.perf.util.c.e(cVarB.c().a(aVarRemove));
        }
        f4822e.b("stopFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        return com.google.firebase.perf.util.c.a();
    }

    d(Activity activity, FrameMetricsAggregator frameMetricsAggregator, Map<Fragment, com.google.firebase.perf.metrics.c.a> map) {
        this.d = false;
        this.a = activity;
        this.f4823b = frameMetricsAggregator;
        this.c = map;
    }
}
