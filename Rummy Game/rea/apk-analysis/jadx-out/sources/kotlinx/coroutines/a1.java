package kotlinx.coroutines;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a1<T> extends kotlinx.coroutines.scheduling.g {
    public int c;

    public a1(int i) {
        this.c = i;
    }

    public void a(Object obj, Throwable th) {
    }

    public abstract kotlin.t.d<T> b();

    public Throwable c(Object obj) {
        b0 b0Var = obj instanceof b0 ? (b0) obj : null;
        if (b0Var == null) {
            return null;
        }
        return b0Var.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T e(Object obj) {
        return obj;
    }

    public final void f(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            kotlin.b.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.u.d.l.c(th);
        l0.a(b().getContext(), new q0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object g();

    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Object objA2;
        if (r0.a()) {
            if (!(this.c != -1)) {
                throw new AssertionError();
            }
        }
        kotlinx.coroutines.scheduling.h hVar = this.f6045b;
        try {
            kotlinx.coroutines.internal.i iVar = (kotlinx.coroutines.internal.i) b();
            kotlin.t.d<T> dVar = iVar.f6008e;
            Object obj = iVar.g;
            kotlin.t.g context = dVar.getContext();
            Object objC = kotlinx.coroutines.internal.i0.c(context, obj);
            b3<?> b3VarE = objC != kotlinx.coroutines.internal.i0.a ? h0.e(dVar, context, objC) : null;
            try {
                kotlin.t.g context2 = dVar.getContext();
                Object objG = g();
                Throwable thC = c(objG);
                z1 z1Var = (thC == null && b1.b(this.c)) ? (z1) context2.get(z1.Q) : null;
                if (z1Var != null && !z1Var.a()) {
                    Throwable thP = z1Var.p();
                    a(objG, thP);
                    kotlin.l.a aVar = kotlin.l.a;
                    if (r0.d() && (dVar instanceof kotlin.t.j.a.e)) {
                        thP = kotlinx.coroutines.internal.d0.j(thP, (kotlin.t.j.a.e) dVar);
                    }
                    Object objA3 = kotlin.m.a(thP);
                    kotlin.l.a(objA3);
                    dVar.resumeWith(objA3);
                } else if (thC != null) {
                    kotlin.l.a aVar2 = kotlin.l.a;
                    Object objA4 = kotlin.m.a(thC);
                    kotlin.l.a(objA4);
                    dVar.resumeWith(objA4);
                } else {
                    T tE = e(objG);
                    kotlin.l.a aVar3 = kotlin.l.a;
                    kotlin.l.a(tE);
                    dVar.resumeWith(tE);
                }
                kotlin.q qVar = kotlin.q.a;
                if (b3VarE == null || b3VarE.R0()) {
                    kotlinx.coroutines.internal.i0.a(context, objC);
                }
                try {
                    kotlin.l.a aVar4 = kotlin.l.a;
                    hVar.a();
                    objA2 = kotlin.q.a;
                    kotlin.l.a(objA2);
                } catch (Throwable th) {
                    kotlin.l.a aVar5 = kotlin.l.a;
                    objA2 = kotlin.m.a(th);
                    kotlin.l.a(objA2);
                }
                f(null, kotlin.l.b(objA2));
            } catch (Throwable th2) {
                if (b3VarE == null || b3VarE.R0()) {
                    kotlinx.coroutines.internal.i0.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                kotlin.l.a aVar6 = kotlin.l.a;
                hVar.a();
                objA = kotlin.q.a;
                kotlin.l.a(objA);
            } catch (Throwable th4) {
                kotlin.l.a aVar7 = kotlin.l.a;
                objA = kotlin.m.a(th4);
                kotlin.l.a(objA);
            }
            f(th3, kotlin.l.b(objA));
        }
    }
}
