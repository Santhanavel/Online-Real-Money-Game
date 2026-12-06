package com.facebook.drawee.backends.pipeline.i;

import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: ImagePerfState.java */
/* JADX INFO: loaded from: classes.dex */
public class i {
    private String A;
    private com.facebook.fresco.ui.common.c B;
    private com.facebook.fresco.ui.common.b.a C;
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2713b;
    private ImageRequest c;
    private Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.facebook.imagepipeline.image.f f2714e;
    private ImageRequest f;
    private ImageRequest g;
    private ImageRequest[] h;
    private String q;
    private boolean r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Throwable f2716u;
    private long i = -1;
    private long j = -1;
    private long k = -1;
    private long l = -1;
    private long m = -1;
    private long n = -1;
    private long o = -1;
    private int p = 1;
    private int s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2715t = -1;
    private int v = -1;
    private int w = -1;
    private long x = -1;
    private long y = -1;
    private long z = -1;

    public void A(boolean z) {
        this.w = z ? 1 : 2;
    }

    public e B() {
        return new e(this.a, this.f2713b, this.c, this.d, this.f2714e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.f2715t, this.f2716u, this.w, this.x, this.y, this.A, this.z, this.B, this.C);
    }

    public int a() {
        return this.v;
    }

    public void b() {
        this.f2713b = null;
        this.c = null;
        this.d = null;
        this.f2714e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.p = 1;
        this.q = null;
        this.r = false;
        this.s = -1;
        this.f2715t = -1;
        this.f2716u = null;
        this.v = -1;
        this.w = -1;
        this.A = null;
        this.B = null;
        this.C = null;
        c();
    }

    public void c() {
        this.n = -1L;
        this.o = -1L;
        this.i = -1L;
        this.k = -1L;
        this.l = -1L;
        this.m = -1L;
        this.x = -1L;
        this.y = -1L;
        this.z = -1L;
    }

    public void d(Object obj) {
        this.d = obj;
    }

    public void e(long j) {
        this.m = j;
    }

    public void f(long j) {
        this.l = j;
    }

    public void g(long j) {
        this.k = j;
    }

    public void h(String str) {
        this.a = str;
    }

    public void i(ImageRequest imageRequest, ImageRequest imageRequest2, ImageRequest[] imageRequestArr) {
        this.f = imageRequest;
        this.g = imageRequest2;
        this.h = imageRequestArr;
    }

    public void j(long j) {
        this.j = j;
    }

    public void k(long j) {
        this.i = j;
    }

    public void l(Throwable th) {
        this.f2716u = th;
    }

    public void m(com.facebook.fresco.ui.common.b.a aVar) {
        this.C = aVar;
    }

    public void n(com.facebook.imagepipeline.image.f fVar) {
        this.f2714e = fVar;
    }

    public void o(int i) {
        this.v = i;
    }

    public void p(int i) {
        this.p = i;
    }

    public void q(ImageRequest imageRequest) {
        this.c = imageRequest;
    }

    public void r(long j) {
        this.o = j;
    }

    public void s(long j) {
        this.n = j;
    }

    public void t(long j) {
        this.y = j;
    }

    public void u(int i) {
        this.f2715t = i;
    }

    public void v(int i) {
        this.s = i;
    }

    public void w(boolean z) {
        this.r = z;
    }

    public void x(String str) {
        this.f2713b = str;
    }

    public void y(String str) {
        this.q = str;
    }

    public void z(long j) {
        this.x = j;
    }
}
