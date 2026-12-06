package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class w implements s1 {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x0 f3535b;
    private final Looper c;
    private final b1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b1 f3536e;
    private final Map<com.google.android.gms.common.api.a.c<?>, b1> f;
    private final com.google.android.gms.common.api.a.f h;
    private Bundle i;
    private final Lock m;
    private final Set<q> g = Collections.newSetFromMap(new WeakHashMap());
    private com.google.android.gms.common.b j = null;
    private com.google.android.gms.common.b k = null;
    private boolean l = false;
    private int n = 0;

    private w(Context context, x0 x0Var, Lock lock, Looper looper, com.google.android.gms.common.f fVar, Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> map, Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> map2, com.google.android.gms.common.internal.e eVar, com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> abstractC0221a, com.google.android.gms.common.api.a.f fVar2, ArrayList<j3> arrayList, ArrayList<j3> arrayList2, Map<com.google.android.gms.common.api.a<?>, Boolean> map3, Map<com.google.android.gms.common.api.a<?>, Boolean> map4) {
        this.a = context;
        this.f3535b = x0Var;
        this.m = lock;
        this.c = looper;
        this.h = fVar2;
        this.d = new b1(context, x0Var, lock, looper, fVar, map2, null, map4, null, arrayList2, new n3(this, null));
        this.f3536e = new b1(context, this.f3535b, lock, looper, fVar, map, eVar, map3, abstractC0221a, arrayList, new p3(this, null));
        u.b.a aVar = new u.b.a();
        Iterator<com.google.android.gms.common.api.a.c<?>> it = map2.keySet().iterator();
        while (it.hasNext()) {
            aVar.put(it.next(), this.d);
        }
        Iterator<com.google.android.gms.common.api.a.c<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            aVar.put(it2.next(), this.f3536e);
        }
        this.f = Collections.unmodifiableMap(aVar);
    }

    private final PendingIntent B() {
        if (this.h == null) {
            return null;
        }
        return p1.c.a.c.b.d.e.a(this.a, System.identityHashCode(this.f3535b), this.h.r(), p1.c.a.c.b.d.e.a | 134217728);
    }

    private final void j(com.google.android.gms.common.b bVar) {
        int i = this.n;
        if (i == 1) {
            k();
        } else if (i != 2) {
            Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        } else {
            this.f3535b.c(bVar);
            k();
        }
        this.n = 0;
    }

    private final void k() {
        Iterator<q> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.g.clear();
    }

    private final boolean l() {
        com.google.android.gms.common.b bVar = this.k;
        return bVar != null && bVar.G() == 4;
    }

    private final boolean m(d<? extends com.google.android.gms.common.api.i, ? extends com.google.android.gms.common.api.a.b> dVar) {
        b1 b1Var = this.f.get(dVar.s());
        com.google.android.gms.common.internal.r.l(b1Var, "GoogleApiClient is not configured to use the API required for this call.");
        return b1Var.equals(this.f3536e);
    }

    private static boolean n(com.google.android.gms.common.b bVar) {
        return bVar != null && bVar.a0();
    }

    public static w p(Context context, x0 x0Var, Lock lock, Looper looper, com.google.android.gms.common.f fVar, Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> map, com.google.android.gms.common.internal.e eVar, Map<com.google.android.gms.common.api.a<?>, Boolean> map2, com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> abstractC0221a, ArrayList<j3> arrayList) {
        u.b.a aVar = new u.b.a();
        u.b.a aVar2 = new u.b.a();
        com.google.android.gms.common.api.a.f fVar2 = null;
        for (Map.Entry<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> entry : map.entrySet()) {
            com.google.android.gms.common.api.a.f value = entry.getValue();
            if (true == value.a()) {
                fVar2 = value;
            }
            if (value.s()) {
                aVar.put(entry.getKey(), value);
            } else {
                aVar2.put(entry.getKey(), value);
            }
        }
        com.google.android.gms.common.internal.r.o(!aVar.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        u.b.a aVar3 = new u.b.a();
        u.b.a aVar4 = new u.b.a();
        for (com.google.android.gms.common.api.a<?> aVar5 : map2.keySet()) {
            com.google.android.gms.common.api.a.c<?> cVarB = aVar5.b();
            if (aVar.containsKey(cVarB)) {
                aVar3.put(aVar5, map2.get(aVar5));
            } else {
                if (!aVar2.containsKey(cVarB)) {
                    throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                }
                aVar4.put(aVar5, map2.get(aVar5));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j3 j3Var = arrayList.get(i);
            if (aVar3.containsKey(j3Var.a)) {
                arrayList2.add(j3Var);
            } else {
                if (!aVar4.containsKey(j3Var.a)) {
                    throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                }
                arrayList3.add(j3Var);
            }
        }
        return new w(context, x0Var, lock, looper, fVar, aVar, aVar2, eVar, abstractC0221a, fVar2, arrayList2, arrayList3, aVar3, aVar4);
    }

    static /* bridge */ /* synthetic */ void w(w wVar, int i, boolean z) {
        wVar.f3535b.b(i, z);
        wVar.k = null;
        wVar.j = null;
    }

    static /* bridge */ /* synthetic */ void x(w wVar, Bundle bundle) {
        Bundle bundle2 = wVar.i;
        if (bundle2 == null) {
            wVar.i = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    static /* bridge */ /* synthetic */ void y(w wVar) {
        com.google.android.gms.common.b bVar;
        if (!n(wVar.j)) {
            if (wVar.j != null && n(wVar.k)) {
                wVar.f3536e.g();
                com.google.android.gms.common.b bVar2 = wVar.j;
                com.google.android.gms.common.internal.r.k(bVar2);
                wVar.j(bVar2);
                return;
            }
            com.google.android.gms.common.b bVar3 = wVar.j;
            if (bVar3 == null || (bVar = wVar.k) == null) {
                return;
            }
            if (wVar.f3536e.m < wVar.d.m) {
                bVar3 = bVar;
            }
            wVar.j(bVar3);
            return;
        }
        if (!n(wVar.k) && !wVar.l()) {
            com.google.android.gms.common.b bVar4 = wVar.k;
            if (bVar4 != null) {
                if (wVar.n == 1) {
                    wVar.k();
                    return;
                } else {
                    wVar.j(bVar4);
                    wVar.d.g();
                    return;
                }
            }
            return;
        }
        int i = wVar.n;
        if (i == 1) {
            wVar.k();
        } else if (i != 2) {
            Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
        } else {
            x0 x0Var = wVar.f3535b;
            com.google.android.gms.common.internal.r.k(x0Var);
            x0Var.a(wVar.i);
            wVar.k();
        }
        wVar.n = 0;
    }

    public final boolean A() {
        this.m.lock();
        try {
            return this.n == 2;
        } finally {
            this.m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void a() {
        this.n = 2;
        this.l = false;
        this.k = null;
        this.j = null;
        this.d.a();
        this.f3536e.a();
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.i, T extends d<R, A>> T b(T t2) {
        if (!m(t2)) {
            this.d.b(t2);
            return t2;
        }
        if (l()) {
            t2.w(new Status(4, (String) null, B()));
            return t2;
        }
        this.f3536e.b(t2);
        return t2;
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean c() {
        this.m.lock();
        try {
            boolean z = false;
            if (this.d.c() && (this.f3536e.c() || l() || this.n == 1)) {
                z = true;
            }
            return z;
        } finally {
            this.m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.i, A>> T d(T t2) {
        if (!m(t2)) {
            return (T) this.d.d(t2);
        }
        if (!l()) {
            return (T) this.f3536e.d(t2);
        }
        t2.w(new Status(4, (String) null, B()));
        return t2;
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void e() {
        this.d.e();
        this.f3536e.e();
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void f() {
        this.m.lock();
        try {
            boolean zA = A();
            this.f3536e.g();
            this.k = new com.google.android.gms.common.b(4);
            if (zA) {
                new p1.c.a.c.b.d.j(this.c).post(new l3(this));
            } else {
                k();
            }
        } finally {
            this.m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void g() {
        this.k = null;
        this.j = null;
        this.n = 0;
        this.d.g();
        this.f3536e.g();
        k();
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean h(q qVar) {
        this.m.lock();
        try {
            if ((!A() && !c()) || this.f3536e.c()) {
                return false;
            }
            this.g.add(qVar);
            if (this.n == 0) {
                this.n = 1;
            }
            this.k = null;
            this.f3536e.a();
            return true;
        } finally {
            this.m.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(Constants.COLON_SEPARATOR);
        this.f3536e.i(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(Constants.COLON_SEPARATOR);
        this.d.i(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }
}
