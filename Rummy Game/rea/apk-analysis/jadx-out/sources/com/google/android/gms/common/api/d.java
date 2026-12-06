package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.common.api.internal.a3;
import com.google.android.gms.common.api.internal.j3;
import com.google.android.gms.common.api.internal.r2;
import com.google.android.gms.common.api.internal.x0;
import com.google.android.gms.common.internal.e0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class d {
    private static final Set<d> a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    @Deprecated
    public static final class a {
        private Account a;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f3464e;
        private String f;
        private String g;
        private final Context i;
        private com.google.android.gms.common.api.internal.h k;
        private c m;
        private Looper n;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<Scope> f3463b = new HashSet();
        private final Set<Scope> c = new HashSet();
        private final Map<com.google.android.gms.common.api.a<?>, e0> h = new u.b.a();
        private final Map<com.google.android.gms.common.api.a<?>, com.google.android.gms.common.api.a.d> j = new u.b.a();
        private int l = -1;
        private com.google.android.gms.common.e o = com.google.android.gms.common.e.r();
        private com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> p = p1.c.a.c.e.f.c;
        private final ArrayList<b> q = new ArrayList<>();
        private final ArrayList<c> r = new ArrayList<>();

        public a(Context context) {
            this.i = context;
            this.n = context.getMainLooper();
            this.f = context.getPackageName();
            this.g = context.getClass().getName();
        }

        public a a(com.google.android.gms.common.api.a<? extends Object> aVar) {
            com.google.android.gms.common.internal.r.l(aVar, "Api must not be null");
            this.j.put(aVar, null);
            com.google.android.gms.common.api.a.e eVarC = aVar.c();
            com.google.android.gms.common.internal.r.l(eVarC, "Base client builder must not be null");
            List<Scope> listA = eVarC.a(null);
            this.c.addAll(listA);
            this.f3463b.addAll(listA);
            return this;
        }

        public a b(b bVar) {
            com.google.android.gms.common.internal.r.l(bVar, "Listener must not be null");
            this.q.add(bVar);
            return this;
        }

        public d c() {
            com.google.android.gms.common.internal.r.b(!this.j.isEmpty(), "must call addApi() to add at least one API");
            com.google.android.gms.common.internal.e eVarD = d();
            Map<com.google.android.gms.common.api.a<?>, e0> mapK = eVarD.k();
            u.b.a aVar = new u.b.a();
            u.b.a aVar2 = new u.b.a();
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.common.api.a<?> aVar3 = null;
            boolean z = false;
            for (com.google.android.gms.common.api.a<?> aVar4 : this.j.keySet()) {
                com.google.android.gms.common.api.a.d dVar = this.j.get(aVar4);
                boolean z2 = mapK.get(aVar4) != null;
                aVar.put(aVar4, Boolean.valueOf(z2));
                j3 j3Var = new j3(aVar4, z2);
                arrayList.add(j3Var);
                com.google.android.gms.common.api.a.AbstractC0221a abstractC0221aA = aVar4.a();
                com.google.android.gms.common.internal.r.k(abstractC0221aA);
                com.google.android.gms.common.api.a.AbstractC0221a abstractC0221a = abstractC0221aA;
                com.google.android.gms.common.api.a.f fVarC = abstractC0221a.c(this.i, this.n, eVarD, dVar, j3Var, j3Var);
                aVar2.put(aVar4.b(), fVarC);
                if (abstractC0221a.b() == 1) {
                    z = dVar != null;
                }
                if (fVarC.a()) {
                    if (aVar3 != null) {
                        String strD = aVar4.d();
                        String strD2 = aVar3.d();
                        StringBuilder sb = new StringBuilder(String.valueOf(strD).length() + 21 + String.valueOf(strD2).length());
                        sb.append(strD);
                        sb.append(" cannot be used with ");
                        sb.append(strD2);
                        throw new IllegalStateException(sb.toString());
                    }
                    aVar3 = aVar4;
                }
            }
            if (aVar3 != null) {
                if (z) {
                    String strD3 = aVar3.d();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strD3).length() + 82);
                    sb2.append("With using ");
                    sb2.append(strD3);
                    sb2.append(", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                    throw new IllegalStateException(sb2.toString());
                }
                com.google.android.gms.common.internal.r.p(this.a == null, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", aVar3.d());
                com.google.android.gms.common.internal.r.p(this.f3463b.equals(this.c), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", aVar3.d());
            }
            x0 x0Var = new x0(this.i, new ReentrantLock(), this.n, eVarD, this.o, this.p, aVar, this.q, this.r, aVar2, this.l, x0.t(aVar2.values(), true), arrayList);
            synchronized (d.a) {
                d.a.add(x0Var);
            }
            if (this.l >= 0) {
                a3.t(this.k).u(this.l, x0Var, this.m);
            }
            return x0Var;
        }

        public final com.google.android.gms.common.internal.e d() {
            p1.c.a.c.e.a aVar = p1.c.a.c.e.a.j;
            if (this.j.containsKey(p1.c.a.c.e.f.f6988e)) {
                aVar = (p1.c.a.c.e.a) this.j.get(p1.c.a.c.e.f.f6988e);
            }
            return new com.google.android.gms.common.internal.e(this.a, this.f3463b, this.h, this.d, this.f3464e, this.f, this.g, aVar, false);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    @Deprecated
    public interface b extends com.google.android.gms.common.api.internal.f {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    @Deprecated
    public interface c extends com.google.android.gms.common.api.internal.m {
    }

    public static Set<d> i() {
        Set<d> set;
        synchronized (a) {
            set = a;
        }
        return set;
    }

    public abstract void d();

    public abstract void e();

    public abstract void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public <A extends com.google.android.gms.common.api.a.b, R extends i, T extends com.google.android.gms.common.api.internal.d<R, A>> T g(T t2) {
        throw new UnsupportedOperationException();
    }

    public <A extends com.google.android.gms.common.api.a.b, T extends com.google.android.gms.common.api.internal.d<? extends i, A>> T h(T t2) {
        throw new UnsupportedOperationException();
    }

    public <C extends com.google.android.gms.common.api.a.f> C j(com.google.android.gms.common.api.a.c<C> cVar) {
        throw new UnsupportedOperationException();
    }

    public Context k() {
        throw new UnsupportedOperationException();
    }

    public Looper l() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean m();

    public boolean n(com.google.android.gms.common.api.internal.q qVar) {
        throw new UnsupportedOperationException();
    }

    public void o() {
        throw new UnsupportedOperationException();
    }

    public abstract void p(c cVar);

    public abstract void q(c cVar);

    public void r(r2 r2Var) {
        throw new UnsupportedOperationException();
    }
}
