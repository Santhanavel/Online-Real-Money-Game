package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.internal.a0;
import com.google.android.gms.common.api.internal.j1;
import com.google.android.gms.common.api.internal.k2;
import com.google.android.gms.common.api.internal.o1;
import com.google.android.gms.common.api.internal.t;
import com.google.android.gms.tasks.Task;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<O>] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c<O extends com.google.android.gms.common.api.a.d> {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3459b;
    private final com.google.android.gms.common.api.a<O> c;
    private final O d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.b<O> f3460e;
    private final Looper f;
    private final int g;

    @NotOnlyInitialized
    private final d h;
    private final com.google.android.gms.common.api.internal.r i;
    protected final com.google.android.gms.common.api.internal.g j;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a {
        public static final a c = new C0223a().a();
        public final com.google.android.gms.common.api.internal.r a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f3461b;

        /* JADX INFO: renamed from: com.google.android.gms.common.api.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
        public static class C0223a {
            private com.google.android.gms.common.api.internal.r a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f3462b;

            /* JADX WARN: Multi-variable type inference failed */
            public a a() {
                if (this.a == null) {
                    this.a = new com.google.android.gms.common.api.internal.a();
                }
                if (this.f3462b == null) {
                    this.f3462b = Looper.getMainLooper();
                }
                return new a(this.a, this.f3462b);
            }

            public C0223a b(Looper looper) {
                com.google.android.gms.common.internal.r.l(looper, "Looper must not be null.");
                this.f3462b = looper;
                return this;
            }

            public C0223a c(com.google.android.gms.common.api.internal.r rVar) {
                com.google.android.gms.common.internal.r.l(rVar, "StatusExceptionMapper must not be null.");
                this.a = rVar;
                return this;
            }
        }

        private a(com.google.android.gms.common.api.internal.r rVar, Account account, Looper looper) {
            this.a = rVar;
            this.f3461b = looper;
        }
    }

    public c(Activity activity, com.google.android.gms.common.api.a<O> aVar, O o, a aVar2) {
        this(activity, activity, aVar, o, aVar2);
    }

    private final <A extends com.google.android.gms.common.api.a.b, T extends com.google.android.gms.common.api.internal.d<? extends i, A>> T s(int i, T t2) {
        t2.m();
        this.j.G(this, i, t2);
        return t2;
    }

    private final <TResult, A extends com.google.android.gms.common.api.a.b> Task<TResult> t(int i, t<A, TResult> tVar) {
        com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        this.j.H(this, i, tVar, fVar, this.i);
        return fVar.a();
    }

    public d b() {
        return this.h;
    }

    protected com.google.android.gms.common.internal.e.a c() {
        Account accountB;
        GoogleSignInAccount googleSignInAccountA;
        GoogleSignInAccount googleSignInAccountA2;
        com.google.android.gms.common.internal.e.a aVar = new com.google.android.gms.common.internal.e.a();
        O o = this.d;
        if (!(o instanceof com.google.android.gms.common.api.a.d.b) || (googleSignInAccountA2 = ((com.google.android.gms.common.api.a.d.b) o).a()) == null) {
            O o2 = this.d;
            accountB = o2 instanceof com.google.android.gms.common.api.a.d.InterfaceC0222a ? ((com.google.android.gms.common.api.a.d.InterfaceC0222a) o2).b() : null;
        } else {
            accountB = googleSignInAccountA2.b();
        }
        aVar.d(accountB);
        O o3 = this.d;
        Set<Scope> setEmptySet = (!(o3 instanceof com.google.android.gms.common.api.a.d.b) || (googleSignInAccountA = ((com.google.android.gms.common.api.a.d.b) o3).a()) == null) ? Collections.emptySet() : googleSignInAccountA.m0();
        aVar.c(setEmptySet);
        aVar.e(this.a.getClass().getName());
        aVar.b(this.a.getPackageName());
        return aVar;
    }

    public <TResult, A extends com.google.android.gms.common.api.a.b> Task<TResult> d(t<A, TResult> tVar) {
        return t(2, tVar);
    }

    public <A extends com.google.android.gms.common.api.a.b, T extends com.google.android.gms.common.api.internal.d<? extends i, A>> T e(T t2) {
        s(0, t2);
        return t2;
    }

    public <TResult, A extends com.google.android.gms.common.api.a.b> Task<TResult> f(t<A, TResult> tVar) {
        return t(0, tVar);
    }

    public <A extends com.google.android.gms.common.api.a.b> Task<Void> g(com.google.android.gms.common.api.internal.o<A, ?> oVar) {
        com.google.android.gms.common.internal.r.k(oVar);
        com.google.android.gms.common.internal.r.l(oVar.a.b(), "Listener has already been released.");
        com.google.android.gms.common.internal.r.l(oVar.f3513b.a(), "Listener has already been released.");
        return this.j.A(this, oVar.a, oVar.f3513b, oVar.c);
    }

    public Task<Boolean> h(com.google.android.gms.common.api.internal.j.a<?> aVar) {
        return i(aVar, 0);
    }

    public Task<Boolean> i(com.google.android.gms.common.api.internal.j.a<?> aVar, int i) {
        com.google.android.gms.common.internal.r.l(aVar, "Listener key cannot be null.");
        return this.j.B(this, aVar, i);
    }

    public <A extends com.google.android.gms.common.api.a.b, T extends com.google.android.gms.common.api.internal.d<? extends i, A>> T j(T t2) {
        s(1, t2);
        return t2;
    }

    public <TResult, A extends com.google.android.gms.common.api.a.b> Task<TResult> k(t<A, TResult> tVar) {
        return t(1, tVar);
    }

    public final com.google.android.gms.common.api.internal.b<O> l() {
        return this.f3460e;
    }

    public Context m() {
        return this.a;
    }

    protected String n() {
        return this.f3459b;
    }

    public Looper o() {
        return this.f;
    }

    public final int p() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.gms.common.api.a.f q(Looper looper, j1<O> j1Var) {
        com.google.android.gms.common.internal.e eVarA = c().a();
        com.google.android.gms.common.api.a.AbstractC0221a<?, O> abstractC0221aA = this.c.a();
        com.google.android.gms.common.internal.r.k(abstractC0221aA);
        com.google.android.gms.common.api.a.f fVarC = abstractC0221aA.c(this.a, looper, eVarA, this.d, j1Var, j1Var);
        String strN = n();
        if (strN != null && (fVarC instanceof com.google.android.gms.common.internal.c)) {
            ((com.google.android.gms.common.internal.c) fVarC).T(strN);
        }
        if (strN != null && (fVarC instanceof com.google.android.gms.common.api.internal.l)) {
            ((com.google.android.gms.common.api.internal.l) fVarC).v(strN);
        }
        return fVarC;
    }

    public final k2 r(Context context, Handler handler) {
        return new k2(context, handler, c().a());
    }

    @Deprecated
    public c(Activity activity, com.google.android.gms.common.api.a<O> aVar, O o, com.google.android.gms.common.api.internal.r rVar) {
        a.C0223a c0223a = new a.C0223a();
        c0223a.c(rVar);
        c0223a.b(activity.getMainLooper());
        this(activity, (com.google.android.gms.common.api.a) aVar, (com.google.android.gms.common.api.a.d) o, c0223a.a());
    }

    private c(Context context, Activity activity, com.google.android.gms.common.api.a<O> aVar, O o, a aVar2) {
        com.google.android.gms.common.internal.r.l(context, "Null context is not permitted.");
        com.google.android.gms.common.internal.r.l(aVar, "Api must not be null.");
        com.google.android.gms.common.internal.r.l(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.a = context.getApplicationContext();
        String str = null;
        if (com.google.android.gms.common.util.m.k()) {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", new Class[0]).invoke(context, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        this.f3459b = str;
        this.c = aVar;
        this.d = o;
        this.f = aVar2.f3461b;
        this.f3460e = com.google.android.gms.common.api.internal.b.a(aVar, o, str);
        this.h = new o1(this);
        com.google.android.gms.common.api.internal.g gVarY = com.google.android.gms.common.api.internal.g.y(this.a);
        this.j = gVarY;
        this.g = gVarY.n();
        this.i = aVar2.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            a0.u(activity, this.j, this.f3460e);
        }
        this.j.c(this);
    }

    public c(Context context, com.google.android.gms.common.api.a<O> aVar, O o, a aVar2) {
        this(context, null, aVar, o, aVar2);
    }

    @Deprecated
    public c(Context context, com.google.android.gms.common.api.a<O> aVar, O o, com.google.android.gms.common.api.internal.r rVar) {
        a.C0223a c0223a = new a.C0223a();
        c0223a.c(rVar);
        this(context, aVar, o, c0223a.a());
    }
}
