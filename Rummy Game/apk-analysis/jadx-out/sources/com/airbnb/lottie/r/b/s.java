package com.airbnb.lottie.r.b;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TrimPathContent.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements c, com.airbnb.lottie.r.c.a.b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2110b;
    private final List<com.airbnb.lottie.r.c.a.b> c = new ArrayList();
    private final ShapeTrimPath.Type d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.r.c.a<?, Float> f2111e;
    private final com.airbnb.lottie.r.c.a<?, Float> f;
    private final com.airbnb.lottie.r.c.a<?, Float> g;

    public s(com.airbnb.lottie.model.layer.a aVar, ShapeTrimPath shapeTrimPath) {
        this.a = shapeTrimPath.c();
        this.f2110b = shapeTrimPath.g();
        this.d = shapeTrimPath.f();
        this.f2111e = shapeTrimPath.e().a();
        this.f = shapeTrimPath.b().a();
        this.g = shapeTrimPath.d().a();
        aVar.i(this.f2111e);
        aVar.i(this.f);
        aVar.i(this.g);
        this.f2111e.a(this);
        this.f.a(this);
        this.g.a(this);
    }

    @Override // com.airbnb.lottie.r.c.a.b
    public void a() {
        for (int i = 0; i < this.c.size(); i++) {
            this.c.get(i).a();
        }
    }

    @Override // com.airbnb.lottie.r.b.c
    public void b(List<c> list, List<c> list2) {
    }

    void c(com.airbnb.lottie.r.c.a.b bVar) {
        this.c.add(bVar);
    }

    public com.airbnb.lottie.r.c.a<?, Float> e() {
        return this.f;
    }

    public com.airbnb.lottie.r.c.a<?, Float> g() {
        return this.g;
    }

    @Override // com.airbnb.lottie.r.b.c
    public String getName() {
        return this.a;
    }

    public com.airbnb.lottie.r.c.a<?, Float> h() {
        return this.f2111e;
    }

    ShapeTrimPath.Type i() {
        return this.d;
    }

    public boolean j() {
        return this.f2110b;
    }
}
