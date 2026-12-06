package com.facebook.imagepipeline.producers;

import java.util.Map;

/* JADX INFO: compiled from: StatefulProducerRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class v0<T> extends p1.b.d.b.e<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l<T> f2946b;
    private final q0 c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o0 f2947e;

    public v0(l<T> lVar, q0 q0Var, o0 o0Var, String str) {
        this.f2946b = lVar;
        this.c = q0Var;
        this.d = str;
        this.f2947e = o0Var;
        q0Var.e(o0Var, str);
    }

    @Override // p1.b.d.b.e
    protected void d() {
        q0 q0Var = this.c;
        o0 o0Var = this.f2947e;
        String str = this.d;
        q0Var.d(o0Var, str, q0Var.g(o0Var, str) ? g() : null);
        this.f2946b.a();
    }

    @Override // p1.b.d.b.e
    protected void e(Exception exc) {
        q0 q0Var = this.c;
        o0 o0Var = this.f2947e;
        String str = this.d;
        q0Var.k(o0Var, str, exc, q0Var.g(o0Var, str) ? h(exc) : null);
        this.f2946b.onFailure(exc);
    }

    @Override // p1.b.d.b.e
    protected void f(T t2) {
        q0 q0Var = this.c;
        o0 o0Var = this.f2947e;
        String str = this.d;
        q0Var.j(o0Var, str, q0Var.g(o0Var, str) ? i(t2) : null);
        this.f2946b.c(t2, 1);
    }

    protected Map<String, String> g() {
        return null;
    }

    protected Map<String, String> h(Exception exc) {
        return null;
    }

    protected Map<String, String> i(T t2) {
        return null;
    }
}
