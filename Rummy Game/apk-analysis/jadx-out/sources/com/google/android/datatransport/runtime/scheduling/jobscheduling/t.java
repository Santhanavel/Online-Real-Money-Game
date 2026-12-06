package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.z.j.i0;
import com.google.android.datatransport.runtime.z.j.j0;
import com.google.android.datatransport.runtime.z.j.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes2.dex */
public class t {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.backends.e f3366b;
    private final j0 c;
    private final x d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f3367e;
    private final com.google.android.datatransport.runtime.synchronization.a f;
    private final com.google.android.datatransport.runtime.a0.a g;
    private final com.google.android.datatransport.runtime.a0.a h;
    private final i0 i;

    public t(Context context, com.google.android.datatransport.runtime.backends.e eVar, j0 j0Var, x xVar, Executor executor, com.google.android.datatransport.runtime.synchronization.a aVar, com.google.android.datatransport.runtime.a0.a aVar2, com.google.android.datatransport.runtime.a0.a aVar3, i0 i0Var) {
        this.a = context;
        this.f3366b = eVar;
        this.c = j0Var;
        this.d = xVar;
        this.f3367e = executor;
        this.f = aVar;
        this.g = aVar2;
        this.h = aVar3;
        this.i = i0Var;
    }

    public com.google.android.datatransport.runtime.j a(com.google.android.datatransport.runtime.backends.l lVar) {
        com.google.android.datatransport.runtime.synchronization.a aVar = this.f;
        final i0 i0Var = this.i;
        Objects.requireNonNull(i0Var);
        com.google.android.datatransport.runtime.firebase.transport.a aVar2 = (com.google.android.datatransport.runtime.firebase.transport.a) aVar.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.a
            @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
            public final Object G() {
                return i0Var.c();
            }
        });
        com.google.android.datatransport.runtime.j.a aVarA = com.google.android.datatransport.runtime.j.a();
        aVarA.i(this.g.a());
        aVarA.k(this.h.a());
        aVarA.j("GDT_CLIENT_METRICS");
        aVarA.h(new com.google.android.datatransport.runtime.i(com.google.android.datatransport.b.b("proto"), aVar2.f()));
        return lVar.b(aVarA.d());
    }

    boolean b() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public /* synthetic */ Boolean c(com.google.android.datatransport.runtime.p pVar) {
        return Boolean.valueOf(this.c.w0(pVar));
    }

    public /* synthetic */ Iterable d(com.google.android.datatransport.runtime.p pVar) {
        return this.c.v(pVar);
    }

    public /* synthetic */ Object e(Iterable iterable, com.google.android.datatransport.runtime.p pVar, long j) {
        this.c.B0(iterable);
        this.c.B(pVar, this.g.a() + j);
        return null;
    }

    public /* synthetic */ Object f(Iterable iterable) {
        this.c.n(iterable);
        return null;
    }

    public /* synthetic */ Object g() {
        this.i.a();
        return null;
    }

    public /* synthetic */ Object h(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.i.f(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public /* synthetic */ Object i(com.google.android.datatransport.runtime.p pVar, long j) {
        this.c.B(pVar, this.g.a() + j);
        return null;
    }

    public /* synthetic */ Object j(com.google.android.datatransport.runtime.p pVar, int i) {
        this.d.a(pVar, i + 1);
        return null;
    }

    public /* synthetic */ void k(final com.google.android.datatransport.runtime.p pVar, final int i, Runnable runnable) {
        try {
            try {
                com.google.android.datatransport.runtime.synchronization.a aVar = this.f;
                final j0 j0Var = this.c;
                Objects.requireNonNull(j0Var);
                aVar.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.b
                    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
                    public final Object G() {
                        return Integer.valueOf(j0Var.h());
                    }
                });
                if (b()) {
                    l(pVar, i);
                } else {
                    this.f.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.e
                        @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
                        public final Object G() {
                            return this.a.j(pVar, i);
                        }
                    });
                }
            } catch (SynchronizationException unused) {
                this.d.a(pVar, i + 1);
            }
        } finally {
            runnable.run();
        }
    }

    BackendResponse l(final com.google.android.datatransport.runtime.p pVar, int i) {
        BackendResponse backendResponseA;
        com.google.android.datatransport.runtime.backends.l lVarA = this.f3366b.a(pVar.b());
        long jMax = 0;
        BackendResponse backendResponseE = BackendResponse.e(0L);
        while (true) {
            final long j = jMax;
            while (true) {
                if (!((Boolean) this.f.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.f
                    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
                    public final Object G() {
                        return this.a.c(pVar);
                    }
                })).booleanValue()) {
                    this.f.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.i
                        @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
                        public final Object G() {
                            return this.a.i(pVar, j);
                        }
                    });
                    return backendResponseE;
                }
                final Iterable iterable = (Iterable) this.f.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.m
                    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
                    public final Object G() {
                        return this.a.d(pVar);
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return backendResponseE;
                }
                if (lVarA == null) {
                    com.google.android.datatransport.runtime.x.a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", pVar);
                    backendResponseA = BackendResponse.a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((q0) it.next()).b());
                    }
                    if (pVar.e()) {
                        arrayList.add(a(lVarA));
                    }
                    com.google.android.datatransport.runtime.backends.f.a aVarA = com.google.android.datatransport.runtime.backends.f.a();
                    aVarA.b(arrayList);
                    aVarA.c(pVar.c());
                    backendResponseA = lVarA.a(aVarA.a());
                }
                backendResponseE = backendResponseA;
                if (backendResponseE.c() == BackendResponse.Status.TRANSIENT_ERROR) {
                    this.f.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.h
                        @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
                        public final Object G() {
                            return this.a.e(iterable, pVar, j);
                        }
                    });
                    this.d.b(pVar, i + 1, true);
                    return backendResponseE;
                }
                this.f.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.j
                    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
                    public final Object G() {
                        return this.a.f(iterable);
                    }
                });
                if (backendResponseE.c() == BackendResponse.Status.OK) {
                    break;
                }
                if (backendResponseE.c() == BackendResponse.Status.INVALID_PAYLOAD) {
                    final HashMap map = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String strJ = ((q0) it2.next()).b().j();
                        if (map.containsKey(strJ)) {
                            map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                        } else {
                            map.put(strJ, 1);
                        }
                    }
                    this.f.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.g
                        @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
                        public final Object G() {
                            return this.a.h(map);
                        }
                    });
                }
            }
            jMax = Math.max(j, backendResponseE.b());
            if (pVar.e()) {
                this.f.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.l
                    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
                    public final Object G() {
                        return this.a.g();
                    }
                });
            }
        }
    }

    public void m(final com.google.android.datatransport.runtime.p pVar, final int i, final Runnable runnable) {
        this.f3367e.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.k(pVar, i, runnable);
            }
        });
    }
}
