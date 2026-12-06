package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 {
    final u3 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    v4 f3666b;
    final c c;
    private final ff d;

    public b1() {
        u3 u3Var = new u3();
        this.a = u3Var;
        this.f3666b = u3Var.f3782b.a();
        this.c = new c();
        this.d = new ff();
        u3 u3Var2 = this.a;
        u3Var2.d.a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b();
            }
        });
        u3 u3Var3 = this.a;
        u3Var3.d.a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.b0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new t8(this.a.c);
            }
        });
    }

    public final c a() {
        return this.c;
    }

    final /* synthetic */ j b() throws Exception {
        return new bf(this.d);
    }

    public final void c(o5 o5Var) throws zzd {
        j jVar;
        try {
            this.f3666b = this.a.f3782b.a();
            if (this.a.a(this.f3666b, (s5[]) o5Var.z().toArray(new s5[0])) instanceof h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (m5 m5Var : o5Var.x().A()) {
                List listZ = m5Var.z();
                String strY = m5Var.y();
                Iterator it = listZ.iterator();
                while (it.hasNext()) {
                    q qVarA = this.a.a(this.f3666b, (s5) it.next());
                    if (!(qVarA instanceof n)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    v4 v4Var = this.f3666b;
                    if (v4Var.h(strY)) {
                        q qVarD = v4Var.d(strY);
                        if (!(qVarD instanceof j)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strY)));
                        }
                        jVar = (j) qVarD;
                    } else {
                        jVar = null;
                    }
                    if (jVar == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strY)));
                    }
                    jVar.c(this.f3666b, Collections.singletonList(qVarA));
                }
            }
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    public final void d(String str, Callable callable) {
        this.a.d.a(str, callable);
    }

    public final boolean e(b bVar) throws zzd {
        try {
            this.c.d(bVar);
            this.a.c.g("runtime.counter", new i(Double.valueOf(0.0d)));
            this.d.b(this.f3666b.a(), this.c);
            return g() || f();
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    public final boolean f() {
        return !this.c.c().isEmpty();
    }

    public final boolean g() {
        c cVar = this.c;
        return !cVar.b().equals(cVar.a());
    }
}
