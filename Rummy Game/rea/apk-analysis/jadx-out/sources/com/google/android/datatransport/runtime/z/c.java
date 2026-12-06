package com.google.android.datatransport.runtime.z;

import com.google.android.datatransport.runtime.backends.l;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.p;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.x;
import com.google.android.datatransport.runtime.t;
import com.google.android.datatransport.runtime.z.j.j0;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: DefaultScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements e {
    private static final Logger f = Logger.getLogger(t.class.getName());
    private final x a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f3378b;
    private final com.google.android.datatransport.runtime.backends.e c;
    private final j0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.synchronization.a f3379e;

    public c(Executor executor, com.google.android.datatransport.runtime.backends.e eVar, x xVar, j0 j0Var, com.google.android.datatransport.runtime.synchronization.a aVar) {
        this.f3378b = executor;
        this.c = eVar;
        this.a = xVar;
        this.d = j0Var;
        this.f3379e = aVar;
    }

    @Override // com.google.android.datatransport.runtime.z.e
    public void a(final p pVar, final j jVar, final com.google.android.datatransport.g gVar) {
        this.f3378b.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.z.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c(pVar, gVar, jVar);
            }
        });
    }

    public /* synthetic */ Object b(p pVar, j jVar) {
        this.d.p0(pVar, jVar);
        this.a.a(pVar, 1);
        return null;
    }

    public /* synthetic */ void c(final p pVar, com.google.android.datatransport.g gVar, j jVar) {
        try {
            l lVarA = this.c.a(pVar.b());
            if (lVarA == null) {
                String str = String.format("Transport backend '%s' is not registered", pVar.b());
                f.warning(str);
                gVar.a(new IllegalArgumentException(str));
            } else {
                final j jVarB = lVarA.b(jVar);
                this.f3379e.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.z.b
                    @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
                    public final Object G() {
                        return this.a.b(pVar, jVarB);
                    }
                });
                gVar.a(null);
            }
        } catch (Exception e2) {
            f.warning("Error scheduling event " + e2.getMessage());
            gVar.a(e2);
        }
    }
}
