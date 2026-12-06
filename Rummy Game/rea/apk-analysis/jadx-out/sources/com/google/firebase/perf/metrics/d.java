package com.google.firebase.perf.metrics;

import com.google.firebase.perf.h.k;
import com.google.firebase.perf.network.h;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.v1.NetworkRequestMetric;
import com.google.firebase.perf.v1.i;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: NetworkRequestMetricBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends com.google.firebase.perf.e.b implements com.google.firebase.perf.session.c {
    private static final com.google.firebase.perf.g.a i = com.google.firebase.perf.g.a.e();
    private final List<com.google.firebase.perf.session.b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GaugeManager f4846b;
    private final k c;
    private final NetworkRequestMetric.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeakReference<com.google.firebase.perf.session.c> f4847e;
    private String f;
    private boolean g;
    private boolean h;

    private d(k kVar) {
        this(kVar, com.google.firebase.perf.e.a.b(), GaugeManager.getInstance());
    }

    public static d c(k kVar) {
        return new d(kVar);
    }

    private boolean g() {
        return this.d.J();
    }

    private boolean h() {
        return this.d.M();
    }

    private static boolean i(String str) {
        if (str.length() > 128) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt <= 31 || cCharAt > 127) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.firebase.perf.session.c
    public void a(com.google.firebase.perf.session.b bVar) {
        if (bVar == null) {
            i.j("Unable to add new SessionId to the Network Trace. Continuing without it.");
        } else {
            if (!g() || h()) {
                return;
            }
            this.a.add(bVar);
        }
    }

    public NetworkRequestMetric b() {
        SessionManager.getInstance().unregisterForSessionUpdates(this.f4847e);
        unregisterForAppState();
        i[] iVarArrB = com.google.firebase.perf.session.b.b(d());
        if (iVarArrB != null) {
            this.d.D(Arrays.asList(iVarArrB));
        }
        NetworkRequestMetric networkRequestMetricF = this.d.F();
        if (!h.c(this.f)) {
            i.a("Dropping network request from a 'User-Agent' that is not allowed");
            return networkRequestMetricF;
        }
        if (this.g) {
            if (this.h) {
                i.a("This metric has already been queued for transmission.  Please create a new HttpMetric for each request/response");
            }
            return networkRequestMetricF;
        }
        this.c.w(networkRequestMetricF, getAppState());
        this.g = true;
        return networkRequestMetricF;
    }

    List<com.google.firebase.perf.session.b> d() {
        List<com.google.firebase.perf.session.b> listUnmodifiableList;
        synchronized (this.a) {
            ArrayList arrayList = new ArrayList();
            for (com.google.firebase.perf.session.b bVar : this.a) {
                if (bVar != null) {
                    arrayList.add(bVar);
                }
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return listUnmodifiableList;
    }

    public long e() {
        return this.d.I();
    }

    public boolean f() {
        return this.d.K();
    }

    public d j(String str) {
        NetworkRequestMetric.HttpMethod httpMethod;
        if (str != null) {
            NetworkRequestMetric.HttpMethod httpMethod2 = NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN;
            switch (str.toUpperCase()) {
                case "GET":
                    httpMethod = NetworkRequestMetric.HttpMethod.GET;
                    break;
                case "PUT":
                    httpMethod = NetworkRequestMetric.HttpMethod.PUT;
                    break;
                case "POST":
                    httpMethod = NetworkRequestMetric.HttpMethod.POST;
                    break;
                case "DELETE":
                    httpMethod = NetworkRequestMetric.HttpMethod.DELETE;
                    break;
                case "HEAD":
                    httpMethod = NetworkRequestMetric.HttpMethod.HEAD;
                    break;
                case "PATCH":
                    httpMethod = NetworkRequestMetric.HttpMethod.PATCH;
                    break;
                case "OPTIONS":
                    httpMethod = NetworkRequestMetric.HttpMethod.OPTIONS;
                    break;
                case "TRACE":
                    httpMethod = NetworkRequestMetric.HttpMethod.TRACE;
                    break;
                case "CONNECT":
                    httpMethod = NetworkRequestMetric.HttpMethod.CONNECT;
                    break;
                default:
                    httpMethod = NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN;
                    break;
            }
            this.d.O(httpMethod);
        }
        return this;
    }

    public d k(int i2) {
        this.d.P(i2);
        return this;
    }

    public d l() {
        this.d.Q(NetworkRequestMetric.NetworkClientErrorReason.GENERIC_CLIENT_ERROR);
        return this;
    }

    public d m(long j) {
        this.d.R(j);
        return this;
    }

    public d n(long j) {
        com.google.firebase.perf.session.b bVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f4847e);
        this.d.N(j);
        a(bVarPerfSession);
        if (bVarPerfSession.f()) {
            this.f4846b.collectGaugeMetricOnce(bVarPerfSession.d());
        }
        return this;
    }

    public d o(String str) {
        if (str == null) {
            this.d.E();
            return this;
        }
        if (i(str)) {
            this.d.S(str);
        } else {
            i.j("The content type of the response is not a valid content-type:" + str);
        }
        return this;
    }

    public d p(long j) {
        this.d.U(j);
        return this;
    }

    public d q(long j) {
        this.d.V(j);
        return this;
    }

    public d r(long j) {
        this.d.W(j);
        if (SessionManager.getInstance().perfSession().f()) {
            this.f4846b.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().d());
        }
        return this;
    }

    public d s(long j) {
        this.d.X(j);
        return this;
    }

    public d t(String str) {
        if (str != null) {
            this.d.Y(com.google.firebase.perf.util.i.e(com.google.firebase.perf.util.i.d(str), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
        }
        return this;
    }

    public d u(String str) {
        this.f = str;
        return this;
    }

    public d(k kVar, com.google.firebase.perf.e.a aVar, GaugeManager gaugeManager) {
        super(aVar);
        this.d = NetworkRequestMetric.C0();
        this.f4847e = new WeakReference<>(this);
        this.c = kVar;
        this.f4846b = gaugeManager;
        this.a = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }
}
