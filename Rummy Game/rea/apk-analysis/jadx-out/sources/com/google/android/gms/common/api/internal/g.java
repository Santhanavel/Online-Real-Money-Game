package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class g implements Handler.Callback {
    public static final Status r = new Status(4, "Sign-out occurred while this API call was in progress.");
    private static final Status s = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f3487t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static g f3488u;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.gms.common.internal.v f3490e;
    private com.google.android.gms.common.internal.x f;
    private final Context g;
    private final com.google.android.gms.common.e h;
    private final com.google.android.gms.common.internal.o0 i;

    @NotOnlyInitialized
    private final Handler p;
    private volatile boolean q;
    private long a = 5000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3489b = 120000;
    private long c = 10000;
    private boolean d = false;
    private final AtomicInteger j = new AtomicInteger(1);
    private final AtomicInteger k = new AtomicInteger(0);
    private final Map<b<?>, j1<?>> l = new ConcurrentHashMap(5, 0.75f, 1);
    private a0 m = null;
    private final Set<b<?>> n = new u.b.b();
    private final Set<b<?>> o = new u.b.b();

    private g(Context context, Looper looper, com.google.android.gms.common.e eVar) {
        this.q = true;
        this.g = context;
        this.p = new p1.c.a.c.b.d.j(looper, this);
        this.h = eVar;
        this.i = new com.google.android.gms.common.internal.o0(eVar);
        if (com.google.android.gms.common.util.j.a(context)) {
            this.q = false;
        }
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(6));
    }

    public static void a() {
        synchronized (f3487t) {
            g gVar = f3488u;
            if (gVar != null) {
                gVar.k.incrementAndGet();
                Handler handler = gVar.p;
                handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status i(b<?> bVar, com.google.android.gms.common.b bVar2) {
        String strB = bVar.b();
        String strValueOf = String.valueOf(bVar2);
        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 63 + String.valueOf(strValueOf).length());
        sb.append("API: ");
        sb.append(strB);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(strValueOf);
        return new Status(bVar2, sb.toString());
    }

    private final j1<?> j(com.google.android.gms.common.api.c<?> cVar) {
        Object objL = cVar.l();
        j1<?> j1Var = this.l.get(objL);
        if (j1Var == null) {
            j1Var = new j1<>(this, cVar);
            this.l.put((b<?>) objL, j1Var);
        }
        if (j1Var.Q()) {
            this.o.add((b<?>) objL);
        }
        j1Var.F();
        return j1Var;
    }

    private final com.google.android.gms.common.internal.x k() {
        if (this.f == null) {
            this.f = com.google.android.gms.common.internal.w.a(this.g);
        }
        return this.f;
    }

    private final void l() {
        com.google.android.gms.common.internal.v vVar = this.f3490e;
        if (vVar != null) {
            if (vVar.G() > 0 || g()) {
                k().a(vVar);
            }
            this.f3490e = null;
        }
    }

    private final <T> void m(com.google.android.gms.tasks.f<T> fVar, int i, com.google.android.gms.common.api.c cVar) {
        v1 v1VarA;
        if (i == 0 || (v1VarA = v1.a(this, i, cVar.l())) == null) {
            return;
        }
        Task<T> taskA = fVar.a();
        final Handler handler = this.p;
        handler.getClass();
        taskA.c(new Executor() { // from class: com.google.android.gms.common.api.internal.d1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, v1VarA);
    }

    public static g y(Context context) {
        g gVar;
        synchronized (f3487t) {
            if (f3488u == null) {
                f3488u = new g(context.getApplicationContext(), com.google.android.gms.common.internal.i.c().getLooper(), com.google.android.gms.common.e.r());
            }
            gVar = f3488u;
        }
        return gVar;
    }

    public final <O extends com.google.android.gms.common.api.a.d> Task<Void> A(com.google.android.gms.common.api.c<O> cVar, n<com.google.android.gms.common.api.a.b, ?> nVar, v<com.google.android.gms.common.api.a.b, ?> vVar, Runnable runnable) {
        com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        m(fVar, nVar.e(), cVar);
        v2 v2Var = new v2(new a2(nVar, vVar, runnable), fVar);
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(8, new z1(v2Var, this.k.get(), cVar)));
        return fVar.a();
    }

    public final <O extends com.google.android.gms.common.api.a.d> Task<Boolean> B(com.google.android.gms.common.api.c<O> cVar, j.a aVar, int i) {
        com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        m(fVar, i, cVar);
        x2 x2Var = new x2(aVar, fVar);
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(13, new z1(x2Var, this.k.get(), cVar)));
        return fVar.a();
    }

    public final <O extends com.google.android.gms.common.api.a.d> void G(com.google.android.gms.common.api.c<O> cVar, int i, d<? extends com.google.android.gms.common.api.i, com.google.android.gms.common.api.a.b> dVar) {
        u2 u2Var = new u2(i, dVar);
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(4, new z1(u2Var, this.k.get(), cVar)));
    }

    public final <O extends com.google.android.gms.common.api.a.d, ResultT> void H(com.google.android.gms.common.api.c<O> cVar, int i, t<com.google.android.gms.common.api.a.b, ResultT> tVar, com.google.android.gms.tasks.f<ResultT> fVar, r rVar) {
        m(fVar, tVar.d(), cVar);
        w2 w2Var = new w2(i, tVar, fVar, rVar);
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(4, new z1(w2Var, this.k.get(), cVar)));
    }

    final void I(com.google.android.gms.common.internal.o oVar, int i, long j, int i2) {
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(18, new w1(oVar, i, j, i2)));
    }

    public final void J(com.google.android.gms.common.b bVar, int i) {
        if (h(bVar, i)) {
            return;
        }
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(5, i, 0, bVar));
    }

    public final void b() {
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void c(com.google.android.gms.common.api.c<?> cVar) {
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(7, cVar));
    }

    public final void d(a0 a0Var) {
        synchronized (f3487t) {
            if (this.m != a0Var) {
                this.m = a0Var;
                this.n.clear();
            }
            this.n.addAll(a0Var.t());
        }
    }

    final void e(a0 a0Var) {
        synchronized (f3487t) {
            if (this.m == a0Var) {
                this.m = null;
                this.n.clear();
            }
        }
    }

    final boolean g() {
        if (this.d) {
            return false;
        }
        com.google.android.gms.common.internal.t tVarA = com.google.android.gms.common.internal.s.b().a();
        if (tVarA != null && !tVarA.L()) {
            return false;
        }
        int iA = this.i.a(this.g, 203400000);
        return iA == -1 || iA == 0;
    }

    final boolean h(com.google.android.gms.common.b bVar, int i) {
        return this.h.C(this.g, bVar, i);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:66:0x0235  */
    /* JADX WARN: Code duplicated, block: B:67:0x0242  */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        long j = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        j1<?> j1Var = null;
        switch (i) {
            case 1:
                if (true == ((Boolean) message.obj).booleanValue()) {
                    j = 10000;
                }
                this.c = j;
                this.p.removeMessages(12);
                for (b<?> bVar : this.l.keySet()) {
                    Handler handler = this.p;
                    handler.sendMessageDelayed(handler.obtainMessage(12, bVar), this.c);
                }
                return true;
            case 2:
                b3 b3Var = (b3) message.obj;
                for (b<?> bVar2 : b3Var.a()) {
                    j1<?> j1Var2 = this.l.get(bVar2);
                    if (j1Var2 == null) {
                        b3Var.b(bVar2, new com.google.android.gms.common.b(13), null);
                        return true;
                    }
                    if (j1Var2.P()) {
                        b3Var.b(bVar2, com.google.android.gms.common.b.f3550e, j1Var2.v().g());
                    } else {
                        com.google.android.gms.common.b bVarT = j1Var2.t();
                        if (bVarT != null) {
                            b3Var.b(bVar2, bVarT, null);
                        } else {
                            j1Var2.K(b3Var);
                            j1Var2.F();
                        }
                    }
                }
                return true;
            case 3:
                for (j1<?> j1Var3 : this.l.values()) {
                    j1Var3.E();
                    j1Var3.F();
                }
                return true;
            case 4:
            case 8:
            case 13:
                z1 z1Var = (z1) message.obj;
                j1<?> j1VarJ = this.l.get(z1Var.c.l());
                if (j1VarJ == null) {
                    j1VarJ = j(z1Var.c);
                }
                if (!j1VarJ.Q() || this.k.get() == z1Var.f3547b) {
                    j1VarJ.G(z1Var.a);
                } else {
                    z1Var.a.a(r);
                    j1VarJ.M();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                com.google.android.gms.common.b bVar3 = (com.google.android.gms.common.b) message.obj;
                for (j1<?> j1Var4 : this.l.values()) {
                    if (j1Var4.r() == i2) {
                        j1Var = j1Var4;
                        if (j1Var != null) {
                            StringBuilder sb = new StringBuilder(76);
                            sb.append("Could not find API instance ");
                            sb.append(i2);
                            sb.append(" while trying to fail enqueued calls.");
                            Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                        } else if (bVar3.G() == 13) {
                            String strG = this.h.g(bVar3.G());
                            String strH = bVar3.H();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(strG).length() + 69 + String.valueOf(strH).length());
                            sb2.append("Error resolution was canceled by the user, original error message: ");
                            sb2.append(strG);
                            sb2.append(": ");
                            sb2.append(strH);
                            j1Var.d(new Status(17, sb2.toString()));
                        } else {
                            j1Var.d(i(((j1) j1Var).c, bVar3));
                        }
                        return true;
                    }
                }
                if (j1Var != null) {
                    StringBuilder sb3 = new StringBuilder(76);
                    sb3.append("Could not find API instance ");
                    sb3.append(i2);
                    sb3.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb3.toString(), new Exception());
                } else if (bVar3.G() == 13) {
                    String strG2 = this.h.g(bVar3.G());
                    String strH2 = bVar3.H();
                    StringBuilder sb4 = new StringBuilder(String.valueOf(strG2).length() + 69 + String.valueOf(strH2).length());
                    sb4.append("Error resolution was canceled by the user, original error message: ");
                    sb4.append(strG2);
                    sb4.append(": ");
                    sb4.append(strH2);
                    j1Var.d(new Status(17, sb4.toString()));
                } else {
                    j1Var.d(i(((j1) j1Var).c, bVar3));
                }
                return true;
            case 6:
                if (this.g.getApplicationContext() instanceof Application) {
                    c.c((Application) this.g.getApplicationContext());
                    c.b().a(new e1(this));
                    if (!c.b().e(true)) {
                        this.c = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                    }
                }
                return true;
            case 7:
                j((com.google.android.gms.common.api.c) message.obj);
                return true;
            case 9:
                if (this.l.containsKey(message.obj)) {
                    this.l.get(message.obj).L();
                }
                return true;
            case 10:
                Iterator<b<?>> it = this.o.iterator();
                while (it.hasNext()) {
                    j1<?> j1VarRemove = this.l.remove(it.next());
                    if (j1VarRemove != null) {
                        j1VarRemove.M();
                    }
                }
                this.o.clear();
                return true;
            case 11:
                if (this.l.containsKey(message.obj)) {
                    this.l.get(message.obj).N();
                }
                return true;
            case 12:
                if (this.l.containsKey(message.obj)) {
                    this.l.get(message.obj).a();
                }
                return true;
            case 14:
                b0 b0Var = (b0) message.obj;
                b<?> bVarA = b0Var.a();
                if (this.l.containsKey(bVarA)) {
                    b0Var.b().c(Boolean.valueOf(this.l.get(bVarA).q(false)));
                } else {
                    b0Var.b().c(Boolean.FALSE);
                }
                return true;
            case 15:
                l1 l1Var = (l1) message.obj;
                if (this.l.containsKey(l1Var.a)) {
                    j1.C(this.l.get(l1Var.a), l1Var);
                }
                return true;
            case 16:
                l1 l1Var2 = (l1) message.obj;
                if (this.l.containsKey(l1Var2.a)) {
                    j1.D(this.l.get(l1Var2.a), l1Var2);
                }
                return true;
            case 17:
                l();
                return true;
            case 18:
                w1 w1Var = (w1) message.obj;
                if (w1Var.c == 0) {
                    k().a(new com.google.android.gms.common.internal.v(w1Var.f3537b, Arrays.asList(w1Var.a)));
                } else {
                    com.google.android.gms.common.internal.v vVar = this.f3490e;
                    if (vVar != null) {
                        List<com.google.android.gms.common.internal.o> listH = vVar.H();
                        if (vVar.G() != w1Var.f3537b || (listH != null && listH.size() >= w1Var.d)) {
                            this.p.removeMessages(17);
                            l();
                        } else {
                            this.f3490e.L(w1Var.a);
                        }
                    }
                    if (this.f3490e == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(w1Var.a);
                        this.f3490e = new com.google.android.gms.common.internal.v(w1Var.f3537b, arrayList);
                        Handler handler2 = this.p;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), w1Var.c);
                    }
                }
                return true;
            case 19:
                this.d = false;
                return true;
            default:
                StringBuilder sb5 = new StringBuilder(31);
                sb5.append("Unknown message id: ");
                sb5.append(i);
                Log.w("GoogleApiManager", sb5.toString());
                return false;
        }
    }

    public final int n() {
        return this.j.getAndIncrement();
    }

    final j1 x(b<?> bVar) {
        return this.l.get(bVar);
    }
}
