package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class u4 extends l6 {
    static final Pair x = new Pair("", 0L);
    private SharedPreferences c;
    public s4 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q4 f4014e;
    public final q4 f;
    public final t4 g;
    private String h;
    private boolean i;
    private long j;
    public final q4 k;
    public final o4 l;
    public final t4 m;
    public final o4 n;
    public final q4 o;
    public boolean p;
    public final o4 q;
    public final o4 r;
    public final q4 s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final t4 f4015t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final t4 f4016u;
    public final q4 v;
    public final p4 w;

    u4(q5 q5Var) {
        super(q5Var);
        this.k = new q4(this, "session_timeout", 1800000L);
        this.l = new o4(this, "start_new_session", true);
        this.o = new q4(this, "last_pause_time", 0L);
        this.m = new t4(this, "non_personalized_ads", null);
        this.n = new o4(this, "allow_remote_dynamite", false);
        this.f4014e = new q4(this, "first_open_time", 0L);
        this.f = new q4(this, "app_install_time", 0L);
        this.g = new t4(this, "app_instance_id", null);
        this.q = new o4(this, "app_backgrounded", false);
        this.r = new o4(this, "deep_link_retrieval_complete", false);
        this.s = new q4(this, "deep_link_retrieval_attempts", 0L);
        this.f4015t = new t4(this, "firebase_feature_rollouts", null);
        this.f4016u = new t4(this, "deferred_attribution_cache", null);
        this.v = new q4(this, "deferred_attribution_cache_timestamp", 0L);
        this.w = new p4(this, "default_event_parameters", null);
    }

    @Override // com.google.android.gms.measurement.internal.l6
    @EnsuresNonNull.List({@EnsuresNonNull({"this.preferences"}), @EnsuresNonNull({"this.monitoringSample"})})
    protected final void i() {
        SharedPreferences sharedPreferences = this.a.f().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.p = z;
        if (!z) {
            SharedPreferences.Editor editorEdit = this.c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.a.z();
        this.d = new s4(this, "health_monitor", Math.max(0L, ((Long) r3.c.a(null)).longValue()), null);
    }

    @Override // com.google.android.gms.measurement.internal.l6
    protected final boolean j() {
        return true;
    }

    protected final SharedPreferences o() {
        h();
        k();
        com.google.android.gms.common.internal.r.k(this.c);
        return this.c;
    }

    final Pair p(String str) {
        h();
        long jC = this.a.c().c();
        String str2 = this.h;
        if (str2 != null && jC < this.j) {
            return new Pair(str2, Boolean.valueOf(this.i));
        }
        this.j = jC + this.a.z().r(str, r3.f3989b);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            AdvertisingIdClient.a advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.a.f());
            this.h = "";
            String strA = advertisingIdInfo.a();
            if (strA != null) {
                this.h = strA;
            }
            this.i = advertisingIdInfo.b();
        } catch (Exception e2) {
            this.a.b().q().b("Unable to get advertising id", e2);
            this.h = "";
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(this.h, Boolean.valueOf(this.i));
    }

    final i q() {
        h();
        return i.b(o().getString("consent_settings", "G1"));
    }

    final Boolean r() {
        h();
        if (o().contains("measurement_enabled")) {
            return Boolean.valueOf(o().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final void s(Boolean bool) {
        h();
        SharedPreferences.Editor editorEdit = o().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    final void t(boolean z) {
        h();
        this.a.b().v().b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = o().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    final boolean u() {
        SharedPreferences sharedPreferences = this.c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    final boolean v(long j) {
        return j - this.k.a() > this.o.a();
    }

    final boolean w(int i) {
        return i.j(i, o().getInt("consent_source", 100));
    }
}
