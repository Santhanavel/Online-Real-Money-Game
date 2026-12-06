package com.facebook.imagepipeline.producers;

import android.net.Uri;

/* JADX INFO: compiled from: FetchState.java */
/* JADX INFO: loaded from: classes.dex */
public class w {
    private final l<com.facebook.imagepipeline.image.d> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0 f2948b;
    private long c = 0;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.facebook.imagepipeline.common.a f2949e;

    public w(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        this.a = lVar;
        this.f2948b = o0Var;
    }

    public l<com.facebook.imagepipeline.image.d> a() {
        return this.a;
    }

    public o0 b() {
        return this.f2948b;
    }

    public long c() {
        return this.c;
    }

    public q0 d() {
        return this.f2948b.o();
    }

    public int e() {
        return this.d;
    }

    public com.facebook.imagepipeline.common.a f() {
        return this.f2949e;
    }

    public Uri g() {
        return this.f2948b.e().r();
    }

    public void h(long j) {
        this.c = j;
    }

    public void i(int i) {
        this.d = i;
    }

    public void j(com.facebook.imagepipeline.common.a aVar) {
        this.f2949e = aVar;
    }
}
