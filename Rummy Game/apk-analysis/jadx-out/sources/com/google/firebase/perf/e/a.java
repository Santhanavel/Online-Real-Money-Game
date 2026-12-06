package com.google.firebase.perf.e;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.perf.h.k;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Constants$CounterNames;
import com.google.firebase.perf.util.Constants$TraceNames;
import com.google.firebase.perf.util.e;
import com.google.firebase.perf.util.f;
import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.j;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: AppStateMonitor.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Application.ActivityLifecycleCallbacks {
    private static final com.google.firebase.perf.g.a r = com.google.firebase.perf.g.a.e();
    private static volatile a s;
    private final WeakHashMap<Activity, Boolean> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakHashMap<Activity, d> f4818b;
    private final WeakHashMap<Activity, c> c;
    private final WeakHashMap<Activity, Trace> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Long> f4819e;
    private final Set<WeakReference<b>> f;
    private Set<InterfaceC0281a> g;
    private final AtomicInteger h;
    private final k i;
    private final com.google.firebase.perf.config.d j;
    private final com.google.firebase.perf.util.a k;
    private final boolean l;
    private f m;
    private f n;
    private ApplicationProcessState o;
    private boolean p;
    private boolean q;

    /* JADX INFO: renamed from: com.google.firebase.perf.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppStateMonitor.java */
    public interface InterfaceC0281a {
        void a();
    }

    /* JADX INFO: compiled from: AppStateMonitor.java */
    public interface b {
        void onUpdateAppState(ApplicationProcessState applicationProcessState);
    }

    a(k kVar, com.google.firebase.perf.util.a aVar) {
        this(kVar, aVar, com.google.firebase.perf.config.d.g(), g());
    }

    public static a b() {
        if (s == null) {
            synchronized (a.class) {
                if (s == null) {
                    s = new a(k.e(), new com.google.firebase.perf.util.a());
                }
            }
        }
        return s;
    }

    public static String c(Activity activity) {
        return "_st_" + activity.getClass().getSimpleName();
    }

    private static boolean g() {
        return d.a();
    }

    private void l() {
        synchronized (this.f) {
            for (InterfaceC0281a interfaceC0281a : this.g) {
                if (interfaceC0281a != null) {
                    interfaceC0281a.a();
                }
            }
        }
    }

    private void m(Activity activity) {
        Trace trace = this.d.get(activity);
        if (trace == null) {
            return;
        }
        this.d.remove(activity);
        com.google.firebase.perf.util.c<com.google.firebase.perf.metrics.c.a> cVarE = this.f4818b.get(activity).e();
        if (!cVarE.d()) {
            r.k("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        } else {
            e.a(trace, cVarE.c());
            trace.stop();
        }
    }

    private void n(String str, f fVar, f fVar2) {
        if (this.j.J()) {
            j.b bVarX0 = j.x0();
            bVarX0.Q(str);
            bVarX0.O(fVar.d());
            bVarX0.P(fVar.c(fVar2));
            bVarX0.I(SessionManager.getInstance().perfSession().a());
            int andSet = this.h.getAndSet(0);
            synchronized (this.f4819e) {
                bVarX0.K(this.f4819e);
                if (andSet != 0) {
                    bVarX0.N(Constants$CounterNames.TRACE_STARTED_NOT_STOPPED.toString(), andSet);
                }
                this.f4819e.clear();
            }
            this.i.x(bVarX0.F(), ApplicationProcessState.FOREGROUND_BACKGROUND);
        }
    }

    private void o(Activity activity) {
        if (h() && this.j.J()) {
            d dVar = new d(activity);
            this.f4818b.put(activity, dVar);
            if (activity instanceof FragmentActivity) {
                c cVar = new c(this.k, this.i, this, dVar);
                this.c.put(activity, cVar);
                ((FragmentActivity) activity).getSupportFragmentManager().d1(cVar, true);
            }
        }
    }

    private void q(ApplicationProcessState applicationProcessState) {
        this.o = applicationProcessState;
        synchronized (this.f) {
            Iterator<WeakReference<b>> it = this.f.iterator();
            while (it.hasNext()) {
                b bVar = it.next().get();
                if (bVar != null) {
                    bVar.onUpdateAppState(this.o);
                } else {
                    it.remove();
                }
            }
        }
    }

    public ApplicationProcessState a() {
        return this.o;
    }

    public void d(String str, long j) {
        synchronized (this.f4819e) {
            Long l = this.f4819e.get(str);
            if (l == null) {
                this.f4819e.put(str, Long.valueOf(j));
            } else {
                this.f4819e.put(str, Long.valueOf(l.longValue() + j));
            }
        }
    }

    public void e(int i) {
        this.h.addAndGet(i);
    }

    public boolean f() {
        return this.q;
    }

    protected boolean h() {
        return this.l;
    }

    public synchronized void i(Context context) {
        if (this.p) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.p = true;
        }
    }

    public void j(InterfaceC0281a interfaceC0281a) {
        synchronized (this.f) {
            this.g.add(interfaceC0281a);
        }
    }

    public void k(WeakReference<b> weakReference) {
        synchronized (this.f) {
            this.f.add(weakReference);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f4818b.remove(activity);
        if (this.c.containsKey(activity)) {
            ((FragmentActivity) activity).getSupportFragmentManager().u1(this.c.remove(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        if (this.a.isEmpty()) {
            this.m = this.k.a();
            this.a.put(activity, Boolean.TRUE);
            if (this.q) {
                q(ApplicationProcessState.FOREGROUND);
                l();
                this.q = false;
            } else {
                n(Constants$TraceNames.BACKGROUND_TRACE_NAME.toString(), this.n, this.m);
                q(ApplicationProcessState.FOREGROUND);
            }
        } else {
            this.a.put(activity, Boolean.TRUE);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (h() && this.j.J()) {
            if (!this.f4818b.containsKey(activity)) {
                o(activity);
            }
            this.f4818b.get(activity).c();
            Trace trace = new Trace(c(activity), this.i, this.k, this);
            trace.start();
            this.d.put(activity, trace);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        if (h()) {
            m(activity);
        }
        if (this.a.containsKey(activity)) {
            this.a.remove(activity);
            if (this.a.isEmpty()) {
                this.n = this.k.a();
                n(Constants$TraceNames.FOREGROUND_TRACE_NAME.toString(), this.m, this.n);
                q(ApplicationProcessState.BACKGROUND);
            }
        }
    }

    public void p(WeakReference<b> weakReference) {
        synchronized (this.f) {
            this.f.remove(weakReference);
        }
    }

    a(k kVar, com.google.firebase.perf.util.a aVar, com.google.firebase.perf.config.d dVar, boolean z) {
        this.a = new WeakHashMap<>();
        this.f4818b = new WeakHashMap<>();
        this.c = new WeakHashMap<>();
        this.d = new WeakHashMap<>();
        this.f4819e = new HashMap();
        this.f = new HashSet();
        this.g = new HashSet();
        this.h = new AtomicInteger(0);
        this.o = ApplicationProcessState.BACKGROUND;
        this.p = false;
        this.q = true;
        this.i = kVar;
        this.k = aVar;
        this.j = dVar;
        this.l = z;
    }
}
