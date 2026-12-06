package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Processor.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements b, androidx.work.impl.foreground.a {
    private static final String l = m.f("Processor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1781b;
    private androidx.work.a c;
    private androidx.work.impl.utils.p.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WorkDatabase f1782e;
    private List<e> h;
    private Map<String, k> g = new HashMap();
    private Map<String, k> f = new HashMap();
    private Set<String> i = new HashSet();
    private final List<b> j = new ArrayList();
    private PowerManager.WakeLock a = null;
    private final Object k = new Object();

    /* JADX INFO: compiled from: Processor.java */
    private static class a implements Runnable {
        private b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1783b;
        private p1.c.b.a.a.a<Boolean> c;

        a(b bVar, String str, p1.c.b.a.a.a<Boolean> aVar) {
            this.a = bVar;
            this.f1783b = str;
            this.c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = this.c.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.a.d(this.f1783b, zBooleanValue);
        }
    }

    public d(Context context, androidx.work.a aVar, androidx.work.impl.utils.p.a aVar2, WorkDatabase workDatabase, List<e> list) {
        this.f1781b = context;
        this.c = aVar;
        this.d = aVar2;
        this.f1782e = workDatabase;
        this.h = list;
    }

    private static boolean e(String str, k kVar) {
        if (kVar == null) {
            m.c().a(l, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        kVar.d();
        m.c().a(l, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    private void m() {
        synchronized (this.k) {
            if (!(!this.f.isEmpty())) {
                try {
                    this.f1781b.startService(androidx.work.impl.foreground.b.e(this.f1781b));
                } catch (Throwable th) {
                    m.c().b(l, "Unable to stop foreground service", th);
                }
                if (this.a != null) {
                    this.a.release();
                    this.a = null;
                }
            }
        }
    }

    @Override // androidx.work.impl.foreground.a
    public void a(String str, androidx.work.e eVar) {
        synchronized (this.k) {
            m.c().d(l, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
            k kVarRemove = this.g.remove(str);
            if (kVarRemove != null) {
                if (this.a == null) {
                    PowerManager.WakeLock wakeLockB = androidx.work.impl.utils.k.b(this.f1781b, "ProcessorForegroundLck");
                    this.a = wakeLockB;
                    wakeLockB.acquire();
                }
                this.f.put(str, kVarRemove);
                androidx.core.content.b.l(this.f1781b, androidx.work.impl.foreground.b.c(this.f1781b, str, eVar));
            }
        }
    }

    @Override // androidx.work.impl.foreground.a
    public void b(String str) {
        synchronized (this.k) {
            this.f.remove(str);
            m();
        }
    }

    public void c(b bVar) {
        synchronized (this.k) {
            this.j.add(bVar);
        }
    }

    @Override // androidx.work.impl.b
    public void d(String str, boolean z) {
        synchronized (this.k) {
            this.g.remove(str);
            m.c().a(l, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z)), new Throwable[0]);
            Iterator<b> it = this.j.iterator();
            while (it.hasNext()) {
                it.next().d(str, z);
            }
        }
    }

    public boolean f(String str) {
        boolean zContains;
        synchronized (this.k) {
            zContains = this.i.contains(str);
        }
        return zContains;
    }

    public boolean g(String str) {
        boolean z;
        synchronized (this.k) {
            z = this.g.containsKey(str) || this.f.containsKey(str);
        }
        return z;
    }

    public boolean h(String str) {
        boolean zContainsKey;
        synchronized (this.k) {
            zContainsKey = this.f.containsKey(str);
        }
        return zContainsKey;
    }

    public void i(b bVar) {
        synchronized (this.k) {
            this.j.remove(bVar);
        }
    }

    public boolean j(String str) {
        return k(str, null);
    }

    public boolean k(String str, WorkerParameters.a aVar) {
        synchronized (this.k) {
            if (g(str)) {
                m.c().a(l, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                return false;
            }
            k.c cVar = new k.c(this.f1781b, this.c, this.d, this, this.f1782e, str);
            cVar.c(this.h);
            cVar.b(aVar);
            k kVarA = cVar.a();
            p1.c.b.a.a.a<Boolean> aVarB = kVarA.b();
            aVarB.e(new a(this, str, aVarB), this.d.a());
            this.g.put(str, kVarA);
            this.d.c().execute(kVarA);
            m.c().a(l, String.format("%s: processing %s", d.class.getSimpleName(), str), new Throwable[0]);
            return true;
        }
    }

    public boolean l(String str) {
        boolean zE;
        synchronized (this.k) {
            boolean z = true;
            m.c().a(l, String.format("Processor cancelling %s", str), new Throwable[0]);
            this.i.add(str);
            k kVarRemove = this.f.remove(str);
            if (kVarRemove == null) {
                z = false;
            }
            if (kVarRemove == null) {
                kVarRemove = this.g.remove(str);
            }
            zE = e(str, kVarRemove);
            if (z) {
                m();
            }
        }
        return zE;
    }

    public boolean n(String str) {
        boolean zE;
        synchronized (this.k) {
            m.c().a(l, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zE = e(str, this.f.remove(str));
        }
        return zE;
    }

    public boolean o(String str) {
        boolean zE;
        synchronized (this.k) {
            m.c().a(l, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zE = e(str, this.g.remove(str));
        }
        return zE;
    }
}
