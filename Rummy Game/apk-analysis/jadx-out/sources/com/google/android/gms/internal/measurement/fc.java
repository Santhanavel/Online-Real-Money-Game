package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class fc implements ec {
    public static final u6 A;
    public static final u6 B;
    public static final u6 C;
    public static final u6 D;
    public static final u6 E;
    public static final u6 F;
    public static final u6 G;
    public static final u6 H;
    public static final u6 I;
    public static final u6 J;
    public static final u6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u6 f3695b;
    public static final u6 c;
    public static final u6 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u6 f3696e;
    public static final u6 f;
    public static final u6 g;
    public static final u6 h;
    public static final u6 i;
    public static final u6 j;
    public static final u6 k;
    public static final u6 l;
    public static final u6 m;
    public static final u6 n;
    public static final u6 o;
    public static final u6 p;
    public static final u6 q;
    public static final u6 r;
    public static final u6 s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final u6 f3697t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final u6 f3698u;
    public static final u6 v;
    public static final u6 w;
    public static final u6 x;
    public static final u6 y;
    public static final u6 z;

    static {
        r6 r6VarA = new r6(k6.a("com.google.android.gms.measurement")).a();
        a = r6VarA.d("measurement.ad_id_cache_time", 10000L);
        f3695b = r6VarA.d("measurement.max_bundles_per_iteration", 100L);
        c = r6VarA.d("measurement.config.cache_time", 86400000L);
        r6VarA.e("measurement.log_tag", "FA");
        d = r6VarA.e("measurement.config.url_authority", "app-measurement.com");
        f3696e = r6VarA.e("measurement.config.url_scheme", "https");
        f = r6VarA.d("measurement.upload.debug_upload_interval", 1000L);
        g = r6VarA.d("measurement.lifetimevalue.max_currency_tracked", 4L);
        h = r6VarA.d("measurement.store.max_stored_events_per_app", 100000L);
        i = r6VarA.d("measurement.experiment.max_ids", 50L);
        j = r6VarA.d("measurement.audience.filter_result_max_count", 200L);
        k = r6VarA.d("measurement.alarm_manager.minimum_interval", 60000L);
        l = r6VarA.d("measurement.upload.minimum_delay", 500L);
        m = r6VarA.d("measurement.monitoring.sample_period_millis", 86400000L);
        n = r6VarA.d("measurement.upload.realtime_upload_interval", 10000L);
        o = r6VarA.d("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        r6VarA.d("measurement.config.cache_time.service", 3600000L);
        p = r6VarA.d("measurement.service_client.idle_disconnect_millis", 5000L);
        r6VarA.e("measurement.log_tag.service", "FA-SVC");
        q = r6VarA.d("measurement.upload.stale_data_deletion_interval", 86400000L);
        r = r6VarA.d("measurement.sdk.attribution.cache.ttl", 604800000L);
        s = r6VarA.d("measurement.redaction.app_instance_id.ttl", 7200000L);
        f3697t = r6VarA.d("measurement.upload.backoff_period", 43200000L);
        f3698u = r6VarA.d("measurement.upload.initial_upload_delay_time", 15000L);
        v = r6VarA.d("measurement.upload.interval", 3600000L);
        w = r6VarA.d("measurement.upload.max_bundle_size", 65536L);
        x = r6VarA.d("measurement.upload.max_bundles", 100L);
        y = r6VarA.d("measurement.upload.max_conversions_per_day", 500L);
        z = r6VarA.d("measurement.upload.max_error_events_per_day", 1000L);
        A = r6VarA.d("measurement.upload.max_events_per_bundle", 1000L);
        B = r6VarA.d("measurement.upload.max_events_per_day", 100000L);
        C = r6VarA.d("measurement.upload.max_public_events_per_day", 50000L);
        D = r6VarA.d("measurement.upload.max_queue_time", 2419200000L);
        E = r6VarA.d("measurement.upload.max_realtime_events_per_day", 10L);
        F = r6VarA.d("measurement.upload.max_batch_size", 65536L);
        G = r6VarA.d("measurement.upload.retry_count", 6L);
        H = r6VarA.d("measurement.upload.retry_time", 1800000L);
        I = r6VarA.e("measurement.upload.url", "https://app-measurement.com/a");
        J = r6VarA.d("measurement.upload.window_interval", 3600000L);
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long A() {
        return ((Long) E.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final String B() {
        return (String) d.b();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long C() {
        return ((Long) f3698u.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long D() {
        return ((Long) f3695b.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long E() {
        return ((Long) c.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long F() {
        return ((Long) f.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final String G() {
        return (String) f3696e.b();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long H() {
        return ((Long) C.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long I() {
        return ((Long) v.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long a() {
        return ((Long) h.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long b() {
        return ((Long) i.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long c() {
        return ((Long) o.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long d() {
        return ((Long) l.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long e() {
        return ((Long) m.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long f() {
        return ((Long) g.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long g() {
        return ((Long) j.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long h() {
        return ((Long) k.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long i() {
        return ((Long) n.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long j() {
        return ((Long) r.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long k() {
        return ((Long) H.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long l() {
        return ((Long) A.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long m() {
        return ((Long) s.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long n() {
        return ((Long) B.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long o() {
        return ((Long) J.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long p() {
        return ((Long) f3697t.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long q() {
        return ((Long) p.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long r() {
        return ((Long) y.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long s() {
        return ((Long) F.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long t() {
        return ((Long) q.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long u() {
        return ((Long) G.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long v() {
        return ((Long) z.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final String w() {
        return (String) I.b();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long x() {
        return ((Long) D.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long y() {
        return ((Long) w.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long z() {
        return ((Long) x.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final long zza() {
        return ((Long) a.b()).longValue();
    }
}
