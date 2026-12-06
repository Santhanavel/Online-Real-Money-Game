package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: InternalRequestListener.java */
/* JADX INFO: loaded from: classes.dex */
public class z extends y implements com.facebook.imagepipeline.h.d {
    private final com.facebook.imagepipeline.h.e c;
    private final com.facebook.imagepipeline.h.d d;

    public z(com.facebook.imagepipeline.h.e eVar, com.facebook.imagepipeline.h.d dVar) {
        super(eVar, dVar);
        this.c = eVar;
        this.d = dVar;
    }

    @Override // com.facebook.imagepipeline.h.d
    public void b(o0 o0Var) {
        com.facebook.imagepipeline.h.e eVar = this.c;
        if (eVar != null) {
            eVar.a(o0Var.e(), o0Var.b(), o0Var.a(), o0Var.k());
        }
        com.facebook.imagepipeline.h.d dVar = this.d;
        if (dVar != null) {
            dVar.b(o0Var);
        }
    }

    @Override // com.facebook.imagepipeline.h.d
    public void f(o0 o0Var) {
        com.facebook.imagepipeline.h.e eVar = this.c;
        if (eVar != null) {
            eVar.c(o0Var.e(), o0Var.a(), o0Var.k());
        }
        com.facebook.imagepipeline.h.d dVar = this.d;
        if (dVar != null) {
            dVar.f(o0Var);
        }
    }

    @Override // com.facebook.imagepipeline.h.d
    public void h(o0 o0Var, Throwable th) {
        com.facebook.imagepipeline.h.e eVar = this.c;
        if (eVar != null) {
            eVar.g(o0Var.e(), o0Var.a(), th, o0Var.k());
        }
        com.facebook.imagepipeline.h.d dVar = this.d;
        if (dVar != null) {
            dVar.h(o0Var, th);
        }
    }

    @Override // com.facebook.imagepipeline.h.d
    public void i(o0 o0Var) {
        com.facebook.imagepipeline.h.e eVar = this.c;
        if (eVar != null) {
            eVar.k(o0Var.a());
        }
        com.facebook.imagepipeline.h.d dVar = this.d;
        if (dVar != null) {
            dVar.i(o0Var);
        }
    }
}
