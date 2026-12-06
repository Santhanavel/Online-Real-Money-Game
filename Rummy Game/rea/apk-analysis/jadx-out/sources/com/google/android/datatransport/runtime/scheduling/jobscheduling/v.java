package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.z.j.j0;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WorkInitializer.java */
/* JADX INFO: loaded from: classes2.dex */
public class v {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j0 f3370b;
    private final x c;
    private final com.google.android.datatransport.runtime.synchronization.a d;

    v(Executor executor, j0 j0Var, x xVar, com.google.android.datatransport.runtime.synchronization.a aVar) {
        this.a = executor;
        this.f3370b = j0Var;
        this.c = xVar;
        this.d = aVar;
    }

    public void a() {
        this.a.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.n
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        });
    }

    public /* synthetic */ Object b() {
        Iterator<com.google.android.datatransport.runtime.p> it = this.f3370b.O().iterator();
        while (it.hasNext()) {
            this.c.a(it.next(), 1);
        }
        return null;
    }

    public /* synthetic */ void c() {
        this.d.b(new com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.o
            @Override // com.google.android.datatransport.runtime.synchronization.a.InterfaceC0218a
            public final Object G() {
                return this.a.b();
            }
        });
    }
}
