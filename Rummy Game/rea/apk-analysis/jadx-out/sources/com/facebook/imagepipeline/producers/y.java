package com.facebook.imagepipeline.producers;

import java.util.Map;

/* JADX INFO: compiled from: InternalProducerListener.java */
/* JADX INFO: loaded from: classes.dex */
public class y implements q0 {
    private final r0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q0 f2956b;

    public y(r0 r0Var, q0 q0Var) {
        this.a = r0Var;
        this.f2956b = q0Var;
    }

    @Override // com.facebook.imagepipeline.producers.q0
    public void a(o0 o0Var, String str, String str2) {
        r0 r0Var = this.a;
        if (r0Var != null) {
            r0Var.h(o0Var.a(), str, str2);
        }
        q0 q0Var = this.f2956b;
        if (q0Var != null) {
            q0Var.a(o0Var, str, str2);
        }
    }

    @Override // com.facebook.imagepipeline.producers.q0
    public void c(o0 o0Var, String str, boolean z) {
        r0 r0Var = this.a;
        if (r0Var != null) {
            r0Var.e(o0Var.a(), str, z);
        }
        q0 q0Var = this.f2956b;
        if (q0Var != null) {
            q0Var.c(o0Var, str, z);
        }
    }

    @Override // com.facebook.imagepipeline.producers.q0
    public void d(o0 o0Var, String str, Map<String, String> map) {
        r0 r0Var = this.a;
        if (r0Var != null) {
            r0Var.d(o0Var.a(), str, map);
        }
        q0 q0Var = this.f2956b;
        if (q0Var != null) {
            q0Var.d(o0Var, str, map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.q0
    public void e(o0 o0Var, String str) {
        r0 r0Var = this.a;
        if (r0Var != null) {
            r0Var.b(o0Var.a(), str);
        }
        q0 q0Var = this.f2956b;
        if (q0Var != null) {
            q0Var.e(o0Var, str);
        }
    }

    @Override // com.facebook.imagepipeline.producers.q0
    public boolean g(o0 o0Var, String str) {
        q0 q0Var;
        r0 r0Var = this.a;
        boolean zF = r0Var != null ? r0Var.f(o0Var.a()) : false;
        return (zF || (q0Var = this.f2956b) == null) ? zF : q0Var.g(o0Var, str);
    }

    @Override // com.facebook.imagepipeline.producers.q0
    public void j(o0 o0Var, String str, Map<String, String> map) {
        r0 r0Var = this.a;
        if (r0Var != null) {
            r0Var.i(o0Var.a(), str, map);
        }
        q0 q0Var = this.f2956b;
        if (q0Var != null) {
            q0Var.j(o0Var, str, map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.q0
    public void k(o0 o0Var, String str, Throwable th, Map<String, String> map) {
        r0 r0Var = this.a;
        if (r0Var != null) {
            r0Var.j(o0Var.a(), str, th, map);
        }
        q0 q0Var = this.f2956b;
        if (q0Var != null) {
            q0Var.k(o0Var, str, th, map);
        }
    }
}
