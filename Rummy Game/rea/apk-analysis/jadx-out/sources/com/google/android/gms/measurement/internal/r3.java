package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.internal.measurement.ac;
import com.google.android.gms.internal.measurement.be;
import com.google.android.gms.internal.measurement.cd;
import com.google.android.gms.internal.measurement.dc;
import com.google.android.gms.internal.measurement.ee;
import com.google.android.gms.internal.measurement.fd;
import com.google.android.gms.internal.measurement.gc;
import com.google.android.gms.internal.measurement.he;
import com.google.android.gms.internal.measurement.id;
import com.google.android.gms.internal.measurement.jc;
import com.google.android.gms.internal.measurement.ke;
import com.google.android.gms.internal.measurement.ld;
import com.google.android.gms.internal.measurement.mc;
import com.google.android.gms.internal.measurement.ne;
import com.google.android.gms.internal.measurement.pd;
import com.google.android.gms.internal.measurement.qc;
import com.google.android.gms.internal.measurement.rb;
import com.google.android.gms.internal.measurement.re;
import com.google.android.gms.internal.measurement.sd;
import com.google.android.gms.internal.measurement.tc;
import com.google.android.gms.internal.measurement.ub;
import com.google.android.gms.internal.measurement.ue;
import com.google.android.gms.internal.measurement.vd;
import com.google.android.gms.internal.measurement.wc;
import com.google.android.gms.internal.measurement.xb;
import com.google.android.gms.internal.measurement.yd;
import com.google.android.gms.internal.measurement.zc;
import com.google.logging.type.LogSeverity;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class r3 {
    public static final q3 A;
    public static final q3 A0;
    public static final q3 B;
    public static final q3 B0;
    public static final q3 C;
    public static final q3 C0;
    public static final q3 D;
    public static final q3 D0;
    public static final q3 E;
    public static final q3 E0;
    public static final q3 F;
    public static final q3 F0;
    public static final q3 G;
    public static final q3 G0;
    public static final q3 H;
    public static final q3 H0;
    public static final q3 I;
    public static final q3 I0;
    public static final q3 J;
    public static final q3 J0;
    public static final q3 K;
    public static final q3 K0;
    public static final q3 L;
    public static final q3 L0;
    public static final q3 M;
    public static final q3 M0;
    public static final q3 N;
    public static final q3 O;
    public static final q3 P;
    public static final q3 Q;
    public static final q3 R;
    public static final q3 S;
    public static final q3 T;
    public static final q3 U;
    public static final q3 V;
    public static final q3 W;
    public static final q3 X;
    public static final q3 Y;
    public static final q3 Z;
    private static final List a = Collections.synchronizedList(new ArrayList());
    public static final q3 a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q3 f3989b;
    public static final q3 b0;
    public static final q3 c;
    public static final q3 c0;
    public static final q3 d;
    public static final q3 d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q3 f3990e;
    public static final q3 e0;
    public static final q3 f;
    public static final q3 f0;
    public static final q3 g;
    public static final q3 g0;
    public static final q3 h;
    public static final q3 h0;
    public static final q3 i;
    public static final q3 i0;
    public static final q3 j;
    public static final q3 j0;
    public static final q3 k;
    public static final q3 k0;
    public static final q3 l;
    public static final q3 l0;
    public static final q3 m;
    public static final q3 m0;
    public static final q3 n;
    public static final q3 n0;
    public static final q3 o;
    public static final q3 o0;
    public static final q3 p;
    public static final q3 p0;
    public static final q3 q;
    public static final q3 q0;
    public static final q3 r;
    public static final q3 r0;
    public static final q3 s;
    public static final q3 s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final q3 f3991t;
    public static final q3 t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final q3 f3992u;
    public static final q3 u0;
    public static final q3 v;
    public static final q3 v0;
    public static final q3 w;
    public static final q3 w0;
    public static final q3 x;
    public static final q3 x0;
    public static final q3 y;
    public static final q3 y0;
    public static final q3 z;
    public static final q3 z0;

    static {
        Collections.synchronizedSet(new HashSet());
        f3989b = a("measurement.ad_id_cache_time", 10000L, 10000L, new n3() { // from class: com.google.android.gms.measurement.internal.y
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.m());
            }
        });
        c = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, new n3() { // from class: com.google.android.gms.measurement.internal.b0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.w());
            }
        });
        d = a("measurement.config.cache_time", 86400000L, 3600000L, new n3() { // from class: com.google.android.gms.measurement.internal.n0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.o());
            }
        });
        f3990e = a("measurement.config.url_scheme", "https", "https", new n3() { // from class: com.google.android.gms.measurement.internal.z0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return dc.k();
            }
        });
        f = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new n3() { // from class: com.google.android.gms.measurement.internal.m1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return dc.j();
            }
        });
        g = a("measurement.upload.max_bundles", 100, 100, new n3() { // from class: com.google.android.gms.measurement.internal.y1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.H());
            }
        });
        h = a("measurement.upload.max_batch_size", 65536, 65536, new n3() { // from class: com.google.android.gms.measurement.internal.l2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.e());
            }
        });
        i = a("measurement.upload.max_bundle_size", 65536, 65536, new n3() { // from class: com.google.android.gms.measurement.internal.x2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.G());
            }
        });
        Integer numValueOf = Integer.valueOf(RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
        j = a("measurement.upload.max_events_per_bundle", numValueOf, numValueOf, new n3() { // from class: com.google.android.gms.measurement.internal.j3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.K());
            }
        });
        k = a("measurement.upload.max_events_per_day", 100000, 100000, new n3() { // from class: com.google.android.gms.measurement.internal.k3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.a());
            }
        });
        l = a("measurement.upload.max_error_events_per_day", numValueOf, numValueOf, new n3() { // from class: com.google.android.gms.measurement.internal.k0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.J());
            }
        });
        m = a("measurement.upload.max_public_events_per_day", 50000, 50000, new n3() { // from class: com.google.android.gms.measurement.internal.v0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.b());
            }
        });
        n = a("measurement.upload.max_conversions_per_day", 10000, 10000, new n3() { // from class: com.google.android.gms.measurement.internal.h1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.I());
            }
        });
        o = a("measurement.upload.max_realtime_events_per_day", 10, 10, new n3() { // from class: com.google.android.gms.measurement.internal.s1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.d());
            }
        });
        p = a("measurement.store.max_stored_events_per_app", 100000, 100000, new n3() { // from class: com.google.android.gms.measurement.internal.e2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.r());
            }
        });
        q = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new n3() { // from class: com.google.android.gms.measurement.internal.p2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return dc.l();
            }
        });
        r = a("measurement.upload.backoff_period", 43200000L, 43200000L, new n3() { // from class: com.google.android.gms.measurement.internal.a3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.D());
            }
        });
        s = a("measurement.upload.window_interval", 3600000L, 3600000L, new n3() { // from class: com.google.android.gms.measurement.internal.l3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.h());
            }
        });
        f3991t = a("measurement.upload.interval", 3600000L, 3600000L, new n3() { // from class: com.google.android.gms.measurement.internal.m3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.F());
            }
        });
        f3992u = a("measurement.upload.realtime_upload_interval", 10000L, 10000L, new n3() { // from class: com.google.android.gms.measurement.internal.z
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.x());
            }
        });
        v = a("measurement.upload.debug_upload_interval", 1000L, 1000L, new n3() { // from class: com.google.android.gms.measurement.internal.c0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.p());
            }
        });
        w = a("measurement.upload.minimum_delay", 500L, 500L, new n3() { // from class: com.google.android.gms.measurement.internal.d0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.v());
            }
        });
        x = a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, new n3() { // from class: com.google.android.gms.measurement.internal.e0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.u());
            }
        });
        y = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new n3() { // from class: com.google.android.gms.measurement.internal.f0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.A());
            }
        });
        z = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new n3() { // from class: com.google.android.gms.measurement.internal.g0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.y());
            }
        });
        A = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new n3() { // from class: com.google.android.gms.measurement.internal.h0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.E());
            }
        });
        B = a("measurement.upload.retry_time", 1800000L, 1800000L, new n3() { // from class: com.google.android.gms.measurement.internal.i0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.g());
            }
        });
        C = a("measurement.upload.retry_count", 6, 6, new n3() { // from class: com.google.android.gms.measurement.internal.j0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.f());
            }
        });
        D = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new n3() { // from class: com.google.android.gms.measurement.internal.l0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.c());
            }
        });
        E = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, new n3() { // from class: com.google.android.gms.measurement.internal.m0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.q());
            }
        });
        Integer numValueOf2 = Integer.valueOf(LogSeverity.INFO_VALUE);
        F = a("measurement.audience.filter_result_max_count", numValueOf2, numValueOf2, new n3() { // from class: com.google.android.gms.measurement.internal.o0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.t());
            }
        });
        G = a("measurement.upload.max_public_user_properties", 25, 25, null);
        Integer numValueOf3 = Integer.valueOf(LogSeverity.ERROR_VALUE);
        H = a("measurement.upload.max_event_name_cardinality", numValueOf3, numValueOf3, null);
        I = a("measurement.upload.max_public_event_params", 25, 25, null);
        J = a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new n3() { // from class: com.google.android.gms.measurement.internal.p0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.z());
            }
        });
        Boolean bool = Boolean.FALSE;
        K = a("measurement.test.boolean_flag", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.q0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(pd.f());
            }
        });
        L = a("measurement.test.string_flag", "---", "---", new n3() { // from class: com.google.android.gms.measurement.internal.r0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return pd.e();
            }
        });
        M = a("measurement.test.long_flag", -1L, -1L, new n3() { // from class: com.google.android.gms.measurement.internal.s0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(pd.c());
            }
        });
        N = a("measurement.test.int_flag", -2, -2, new n3() { // from class: com.google.android.gms.measurement.internal.t0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) pd.b());
            }
        });
        Double dValueOf = Double.valueOf(-3.0d);
        O = a("measurement.test.double_flag", dValueOf, dValueOf, new n3() { // from class: com.google.android.gms.measurement.internal.u0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Double.valueOf(pd.a());
            }
        });
        P = a("measurement.experiment.max_ids", 50, 50, new n3() { // from class: com.google.android.gms.measurement.internal.w0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.s());
            }
        });
        Q = a("measurement.max_bundles_per_iteration", 100, 100, new n3() { // from class: com.google.android.gms.measurement.internal.x0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) dc.n());
            }
        });
        R = a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new n3() { // from class: com.google.android.gms.measurement.internal.y0
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.B());
            }
        });
        S = a("measurement.redaction.app_instance_id.ttl", 7200000L, 7200000L, new n3() { // from class: com.google.android.gms.measurement.internal.a1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Long.valueOf(dc.C());
            }
        });
        Boolean bool2 = Boolean.TRUE;
        T = a("measurement.validation.internal_limits_internal_event_params", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.c1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(ld.b());
            }
        });
        U = a("measurement.collection.log_event_and_bundle_v2", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.d1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(vd.b());
            }
        });
        V = a("measurement.quality.checksum", bool, bool, null);
        W = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.e1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(wc.d());
            }
        });
        X = a("measurement.audience.refresh_event_count_filters_timestamp", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.f1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(wc.c());
            }
        });
        Y = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.g1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(wc.e());
            }
        });
        Z = a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.i1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(re.b());
            }
        });
        a0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.j1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(fd.b());
            }
        });
        b0 = a("measurement.lifecycle.app_in_background_parameter", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.k1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(id.b());
            }
        });
        c0 = a("measurement.integration.disable_firebase_instance_id", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.l1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(ne.c());
            }
        });
        d0 = a("measurement.collection.service.update_with_analytics_fix", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.n1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(ue.b());
            }
        });
        e0 = a("measurement.client.firebase_feature_rollout.v1.enable", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.o1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(qc.c());
            }
        });
        f0 = a("measurement.client.sessions.check_on_reset_and_enable2", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.p1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(cd.c());
            }
        });
        g0 = a("measurement.scheduler.task_thread.cleanup_on_exit", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.q1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(be.b());
            }
        });
        a("measurement.collection.synthetic_data_mitigation", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.r1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(ke.b());
            }
        });
        h0 = a("measurement.androidId.delete_feature", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.t1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(ub.b());
            }
        });
        i0 = a("measurement.service.storage_consent_support_version", 203600, 203600, new n3() { // from class: com.google.android.gms.measurement.internal.u1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Integer.valueOf((int) gc.a());
            }
        });
        a("measurement.client.click_identifier_control.dev", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.v1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(xb.b());
            }
        });
        a("measurement.service.click_identifier_control", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.w1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(ac.b());
            }
        });
        j0 = a("measurement.client.consent.gmpappid_worker_thread_fix", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.x1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(tc.c());
            }
        });
        k0 = a("measurement.module.pixie.fix_array", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.z1
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(sd.c());
            }
        });
        l0 = a("measurement.adid_zero.service", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.a2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(rb.d());
            }
        });
        m0 = a("measurement.adid_zero.remove_lair_if_adidzero_false", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.b2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(rb.f());
            }
        });
        n0 = a("measurement.adid_zero.remove_lair_if_userid_cleared", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.d2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(rb.g());
            }
        });
        o0 = a("measurement.adid_zero.remove_lair_on_id_value_change_only", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.f2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(rb.h());
            }
        });
        p0 = a("measurement.adid_zero.adid_uid", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.g2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(rb.e());
            }
        });
        q0 = a("measurement.adid_zero.app_instance_id_fix", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.h2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(rb.c());
            }
        });
        r0 = a("measurement.service.refactor.package_side_screen", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.i2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(ee.c());
            }
        });
        s0 = a("measurement.enhanced_campaign.service", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.j2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(jc.d());
            }
        });
        t0 = a("measurement.enhanced_campaign.client", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.k2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(jc.c());
            }
        });
        u0 = a("measurement.enhanced_campaign.srsltid.client", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.m2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(jc.e());
            }
        });
        v0 = a("measurement.enhanced_campaign.srsltid.service", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.n2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(jc.f());
            }
        });
        w0 = a("measurement.service.store_null_safelist", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.o2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(mc.c());
            }
        });
        x0 = a("measurement.service.store_safelist", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.q2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(mc.d());
            }
        });
        y0 = a("measurement.redaction.no_aiid_in_config_request", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.r2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.k());
            }
        });
        z0 = a("measurement.redaction.config_redacted_fields", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.s2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.e());
            }
        });
        A0 = a("measurement.redaction.upload_redacted_fields", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.t2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.l());
            }
        });
        B0 = a("measurement.redaction.upload_subdomain_override", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.u2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.m());
            }
        });
        C0 = a("measurement.redaction.device_info", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.v2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.f());
            }
        });
        D0 = a("measurement.redaction.user_id", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.w2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.n());
            }
        });
        E0 = a("measurement.redaction.google_signals", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.y2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.j());
            }
        });
        F0 = a("measurement.collection.enable_session_stitching_token.service", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.z2
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(he.d());
            }
        });
        G0 = a("measurement.collection.enable_session_stitching_token.client.dev", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.b3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(he.c());
            }
        });
        H0 = a("measurement.redaction.app_instance_id", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.c3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.c());
            }
        });
        I0 = a("measurement.redaction.populate_ephemeral_app_instance_id", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.e3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.i());
            }
        });
        J0 = a("measurement.redaction.enhanced_uid", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.f3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.h());
            }
        });
        K0 = a("measurement.redaction.e_tag", bool, bool, new n3() { // from class: com.google.android.gms.measurement.internal.g3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.g());
            }
        });
        L0 = a("measurement.redaction.client_ephemeral_aiid_generation", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.h3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(yd.d());
            }
        });
        M0 = a("measurement.audience.dynamic_filters.oob_fix", bool2, bool2, new n3() { // from class: com.google.android.gms.measurement.internal.i3
            @Override // com.google.android.gms.measurement.internal.n3
            public final Object zza() {
                q3 q3Var = r3.f3989b;
                return Boolean.valueOf(zc.c());
            }
        });
    }

    static q3 a(String str, Object obj, Object obj2, n3 n3Var) {
        q3 q3Var = new q3(str, obj, obj2, n3Var, null);
        a.add(q3Var);
        return q3Var;
    }

    public static Map c(Context context) {
        com.google.android.gms.internal.measurement.a6 a6VarA = com.google.android.gms.internal.measurement.a6.a(context.getContentResolver(), com.google.android.gms.internal.measurement.k6.a("com.google.android.gms.measurement"));
        return a6VarA == null ? Collections.emptyMap() : a6VarA.b();
    }
}
