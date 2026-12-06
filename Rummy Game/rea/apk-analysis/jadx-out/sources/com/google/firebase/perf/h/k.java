package com.google.firebase.perf.h;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.firebase.perf.BuildConfig;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Constants$CounterNames;
import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.NetworkRequestMetric;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: TransportManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class k implements com.google.firebase.perf.e.a.b {
    private static final com.google.firebase.perf.g.a r = com.google.firebase.perf.g.a.e();
    private static final k s = new k();
    private final Map<String, Integer> a;
    private com.google.firebase.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.firebase.perf.b f4839e;
    private com.google.firebase.installations.h f;
    private com.google.firebase.m.b<com.google.android.datatransport.f> g;
    private h h;
    private Context j;
    private com.google.firebase.perf.config.d k;
    private j l;
    private com.google.firebase.perf.e.a m;
    private com.google.firebase.perf.v1.c.b n;
    private String o;
    private String p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentLinkedQueue<i> f4838b = new ConcurrentLinkedQueue<>();
    private final AtomicBoolean c = new AtomicBoolean(false);
    private boolean q = false;
    private ExecutorService i = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    private k() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.a = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        this.a.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        this.a.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    private void A(com.google.firebase.perf.v1.g.b bVar, ApplicationProcessState applicationProcessState) {
        if (!o()) {
            if (m(bVar)) {
                r.b("Transport is not initialized yet, %s will be queued for to be dispatched later", h(bVar));
                this.f4838b.add(new i(bVar, applicationProcessState));
                return;
            }
            return;
        }
        com.google.firebase.perf.v1.g gVarY = y(bVar, applicationProcessState);
        if (n(gVarY)) {
            a(gVarY);
            SessionManager.getInstance().updatePerfSessionIfExpired();
        }
    }

    private void B() {
        if (this.k.J()) {
            if (!this.n.D() || this.q) {
                String str = null;
                try {
                    str = (String) com.google.android.gms.tasks.h.b(this.f.a(), 60000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e2) {
                    r.d("Task to retrieve Installation Id is interrupted: %s", e2.getMessage());
                } catch (ExecutionException e3) {
                    r.d("Unable to retrieve Installation Id: %s", e3.getMessage());
                } catch (TimeoutException e4) {
                    r.d("Task to retrieve Installation Id is timed out: %s", e4.getMessage());
                }
                if (TextUtils.isEmpty(str)) {
                    r.j("Firebase Installation Id is empty, contact Firebase Support for debugging.");
                } else {
                    this.n.J(str);
                }
            }
        }
    }

    private void C() {
        if (this.f4839e == null && o()) {
            this.f4839e = com.google.firebase.perf.b.c();
        }
    }

    private void a(com.google.firebase.perf.v1.g gVar) {
        if (gVar.e()) {
            r.g("Logging %s. In a minute, visit the Firebase console to view your data: %s", h(gVar), c(gVar.f()));
        } else {
            r.g("Logging %s", h(gVar));
        }
        this.h.b(gVar);
    }

    private void b() {
        this.m.k(new WeakReference<>(s));
        com.google.firebase.perf.v1.c.b bVarD0 = com.google.firebase.perf.v1.c.d0();
        this.n = bVarD0;
        bVarD0.M(this.d.o().c());
        com.google.firebase.perf.v1.a.b bVarW = com.google.firebase.perf.v1.a.W();
        bVarW.D(this.o);
        bVarW.E(BuildConfig.FIREPERF_VERSION_NAME);
        bVarW.I(j(this.j));
        bVarD0.I(bVarW);
        this.c.set(true);
        while (!this.f4838b.isEmpty()) {
            final i iVarPoll = this.f4838b.poll();
            if (iVarPoll != null) {
                this.i.execute(new Runnable() { // from class: com.google.firebase.perf.h.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.q(iVarPoll);
                    }
                });
            }
        }
    }

    private String c(com.google.firebase.perf.v1.j jVar) {
        String strP0 = jVar.p0();
        return strP0.startsWith("_st_") ? com.google.firebase.perf.g.b.c(this.p, this.o, strP0) : com.google.firebase.perf.g.b.a(this.p, this.o, strP0);
    }

    private Map<String, String> d() {
        C();
        com.google.firebase.perf.b bVar = this.f4839e;
        return bVar != null ? bVar.b() : Collections.emptyMap();
    }

    public static k e() {
        return s;
    }

    private static String f(com.google.firebase.perf.v1.f fVar) {
        return String.format(Locale.ENGLISH, "gauges (hasMetadata: %b, cpuGaugeCount: %d, memoryGaugeCount: %d)", Boolean.valueOf(fVar.c0()), Integer.valueOf(fVar.Z()), Integer.valueOf(fVar.Y()));
    }

    private static String g(NetworkRequestMetric networkRequestMetric) {
        return String.format(Locale.ENGLISH, "network request trace: %s (responseCode: %s, responseTime: %sms)", networkRequestMetric.t0(), networkRequestMetric.w0() ? String.valueOf(networkRequestMetric.k0()) : "UNKNOWN", new DecimalFormat("#.####").format((networkRequestMetric.A0() ? networkRequestMetric.r0() : 0L) / 1000.0d));
    }

    private static String h(com.google.firebase.perf.v1.h hVar) {
        if (hVar.e()) {
            return i(hVar.f());
        }
        if (hVar.h()) {
            return g(hVar.i());
        }
        return hVar.a() ? f(hVar.k()) : "log";
    }

    private static String i(com.google.firebase.perf.v1.j jVar) {
        return String.format(Locale.ENGLISH, "trace metric: %s (duration: %sms)", jVar.p0(), new DecimalFormat("#.####").format(jVar.l0() / 1000.0d));
    }

    private static String j(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return packageInfo.versionName == null ? "" : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    private void k(com.google.firebase.perf.v1.g gVar) {
        if (gVar.e()) {
            this.m.d(Constants$CounterNames.TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        } else if (gVar.h()) {
            this.m.d(Constants$CounterNames.NETWORK_TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        }
    }

    private boolean m(com.google.firebase.perf.v1.h hVar) {
        int iIntValue = this.a.get("KEY_AVAILABLE_TRACES_FOR_CACHING").intValue();
        int iIntValue2 = this.a.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING").intValue();
        int iIntValue3 = this.a.get("KEY_AVAILABLE_GAUGES_FOR_CACHING").intValue();
        if (hVar.e() && iIntValue > 0) {
            this.a.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(iIntValue - 1));
            return true;
        }
        if (hVar.h() && iIntValue2 > 0) {
            this.a.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(iIntValue2 - 1));
            return true;
        }
        if (!hVar.a() || iIntValue3 <= 0) {
            r.b("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", h(hVar), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3));
            return false;
        }
        this.a.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(iIntValue3 - 1));
        return true;
    }

    private boolean n(com.google.firebase.perf.v1.g gVar) {
        if (!this.k.J()) {
            r.g("Performance collection is not enabled, dropping %s", h(gVar));
            return false;
        }
        if (!gVar.U().Z()) {
            r.k("App Instance ID is null or empty, dropping %s", h(gVar));
            return false;
        }
        if (!com.google.firebase.perf.metrics.f.e.b(gVar, this.j)) {
            r.k("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", h(gVar));
            return false;
        }
        if (!this.l.h(gVar)) {
            k(gVar);
            r.g("Event dropped due to device sampling - %s", h(gVar));
            return false;
        }
        if (!this.l.g(gVar)) {
            return true;
        }
        k(gVar);
        r.g("Rate limited (per device) - %s", h(gVar));
        return false;
    }

    private com.google.firebase.perf.v1.g y(com.google.firebase.perf.v1.g.b bVar, ApplicationProcessState applicationProcessState) {
        B();
        com.google.firebase.perf.v1.c.b bVarClone = this.n;
        bVarClone.K(applicationProcessState);
        if (bVar.e() || bVar.h()) {
            bVarClone = bVarClone.clone();
            bVarClone.E(d());
        }
        bVar.D(bVarClone);
        return bVar.F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        Context contextJ = this.d.j();
        this.j = contextJ;
        this.o = contextJ.getPackageName();
        this.k = com.google.firebase.perf.config.d.g();
        this.l = new j(this.j, new com.google.firebase.perf.util.d(100L, 1L, TimeUnit.MINUTES), 500L);
        this.m = com.google.firebase.perf.e.a.b();
        this.h = new h(this.g, this.k.a());
        b();
    }

    public void l(com.google.firebase.h hVar, com.google.firebase.installations.h hVar2, com.google.firebase.m.b<com.google.android.datatransport.f> bVar) {
        this.d = hVar;
        this.p = hVar.o().g();
        this.f = hVar2;
        this.g = bVar;
        this.i.execute(new Runnable() { // from class: com.google.firebase.perf.h.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.z();
            }
        });
    }

    public boolean o() {
        return this.c.get();
    }

    @Override // com.google.firebase.perf.e.a.b
    public void onUpdateAppState(ApplicationProcessState applicationProcessState) {
        this.q = applicationProcessState == ApplicationProcessState.FOREGROUND;
        if (o()) {
            this.i.execute(new Runnable() { // from class: com.google.firebase.perf.h.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.u();
                }
            });
        }
    }

    public /* synthetic */ void q(i iVar) {
        A(iVar.a, iVar.f4833b);
    }

    public /* synthetic */ void r(com.google.firebase.perf.v1.j jVar, ApplicationProcessState applicationProcessState) {
        A(com.google.firebase.perf.v1.g.W().J(jVar), applicationProcessState);
    }

    public /* synthetic */ void s(NetworkRequestMetric networkRequestMetric, ApplicationProcessState applicationProcessState) {
        A(com.google.firebase.perf.v1.g.W().I(networkRequestMetric), applicationProcessState);
    }

    public /* synthetic */ void t(com.google.firebase.perf.v1.f fVar, ApplicationProcessState applicationProcessState) {
        A(com.google.firebase.perf.v1.g.W().E(fVar), applicationProcessState);
    }

    public /* synthetic */ void u() {
        this.l.a(this.q);
    }

    public void v(final com.google.firebase.perf.v1.f fVar, final ApplicationProcessState applicationProcessState) {
        this.i.execute(new Runnable() { // from class: com.google.firebase.perf.h.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t(fVar, applicationProcessState);
            }
        });
    }

    public void w(final NetworkRequestMetric networkRequestMetric, final ApplicationProcessState applicationProcessState) {
        this.i.execute(new Runnable() { // from class: com.google.firebase.perf.h.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s(networkRequestMetric, applicationProcessState);
            }
        });
    }

    public void x(final com.google.firebase.perf.v1.j jVar, final ApplicationProcessState applicationProcessState) {
        this.i.execute(new Runnable() { // from class: com.google.firebase.perf.h.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r(jVar, applicationProcessState);
            }
        });
    }
}
