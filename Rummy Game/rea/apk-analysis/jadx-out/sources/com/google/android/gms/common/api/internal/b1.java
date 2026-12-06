package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 implements s1, k3 {
    private final Lock a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Condition f3470b;
    private final Context c;
    private final com.google.android.gms.common.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a1 f3471e;
    final Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> f;
    final Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.b> g = new HashMap();
    final com.google.android.gms.common.internal.e h;
    final Map<com.google.android.gms.common.api.a<?>, Boolean> i;
    final com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> j;

    @NotOnlyInitialized
    private volatile y0 k;
    private com.google.android.gms.common.b l;
    int m;
    final x0 n;
    final q1 o;

    public b1(Context context, x0 x0Var, Lock lock, Looper looper, com.google.android.gms.common.f fVar, Map<com.google.android.gms.common.api.a.c<?>, com.google.android.gms.common.api.a.f> map, com.google.android.gms.common.internal.e eVar, Map<com.google.android.gms.common.api.a<?>, Boolean> map2, com.google.android.gms.common.api.a.AbstractC0221a<? extends p1.c.a.c.e.g, p1.c.a.c.e.a> abstractC0221a, ArrayList<j3> arrayList, q1 q1Var) {
        this.c = context;
        this.a = lock;
        this.d = fVar;
        this.f = map;
        this.h = eVar;
        this.i = map2;
        this.j = abstractC0221a;
        this.n = x0Var;
        this.o = q1Var;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).a(this);
        }
        this.f3471e = new a1(this, looper);
        this.f3470b = lock.newCondition();
        this.k = new t0(this);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void a() {
        this.k.b();
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.i, T extends d<R, A>> T b(T t2) {
        t2.m();
        this.k.f(t2);
        return t2;
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean c() {
        return this.k instanceof f0;
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.i, A>> T d(T t2) {
        t2.m();
        return (T) this.k.h(t2);
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void e() {
        if (this.k instanceof f0) {
            ((f0) this.k).j();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void f() {
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void g() {
        if (this.k.g()) {
            this.g.clear();
        }
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final boolean h(q qVar) {
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.s1
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String strConcat = String.valueOf(str).concat("  ");
        printWriter.append((CharSequence) str).append("mState=").println(this.k);
        for (com.google.android.gms.common.api.a<?> aVar : this.i.keySet()) {
            printWriter.append((CharSequence) str).append((CharSequence) aVar.d()).println(Constants.COLON_SEPARATOR);
            com.google.android.gms.common.api.a.f fVar = this.f.get(aVar.b());
            com.google.android.gms.common.internal.r.k(fVar);
            fVar.j(strConcat, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void j(int i) {
        this.a.lock();
        try {
            this.k.d(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void m(Bundle bundle) {
        this.a.lock();
        try {
            this.k.a(bundle);
        } finally {
            this.a.unlock();
        }
    }

    final void n() {
        this.a.lock();
        try {
            this.n.y();
            this.k = new f0(this);
            this.k.e();
            this.f3470b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    final void o() {
        this.a.lock();
        try {
            this.k = new s0(this, this.h, this.i, this.d, this.j, this.a, this.c);
            this.k.e();
            this.f3470b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    final void p(com.google.android.gms.common.b bVar) {
        this.a.lock();
        try {
            this.l = bVar;
            this.k = new t0(this);
            this.k.e();
            this.f3470b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    final void q(z0 z0Var) {
        this.f3471e.sendMessage(this.f3471e.obtainMessage(1, z0Var));
    }

    final void r(RuntimeException runtimeException) {
        this.f3471e.sendMessage(this.f3471e.obtainMessage(2, runtimeException));
    }

    @Override // com.google.android.gms.common.api.internal.k3
    public final void x(com.google.android.gms.common.b bVar, com.google.android.gms.common.api.a<?> aVar, boolean z) {
        this.a.lock();
        try {
            this.k.c(bVar, aVar, z);
        } finally {
            this.a.unlock();
        }
    }
}
