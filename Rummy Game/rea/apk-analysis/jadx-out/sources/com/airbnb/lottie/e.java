package com.airbnb.lottie;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LottieComposition.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private Map<String, List<Layer>> c;
    private Map<String, h> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, com.airbnb.lottie.model.b> f2004e;
    private List<com.airbnb.lottie.model.g> f;
    private u.b.h<com.airbnb.lottie.model.c> g;
    private u.b.d<Layer> h;
    private List<Layer> i;
    private Rect j;
    private float k;
    private float l;
    private float m;
    private boolean n;
    private final o a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<String> f2003b = new HashSet<>();
    private int o = 0;

    public void a(String str) {
        com.airbnb.lottie.u.d.c(str);
        this.f2003b.add(str);
    }

    public Rect b() {
        return this.j;
    }

    public u.b.h<com.airbnb.lottie.model.c> c() {
        return this.g;
    }

    public float d() {
        return (long) ((e() / this.m) * 1000.0f);
    }

    public float e() {
        return this.l - this.k;
    }

    public float f() {
        return this.l;
    }

    public Map<String, com.airbnb.lottie.model.b> g() {
        return this.f2004e;
    }

    public float h() {
        return this.m;
    }

    public Map<String, h> i() {
        return this.d;
    }

    public List<Layer> j() {
        return this.i;
    }

    public com.airbnb.lottie.model.g k(String str) {
        this.f.size();
        for (int i = 0; i < this.f.size(); i++) {
            com.airbnb.lottie.model.g gVar = this.f.get(i);
            if (gVar.a(str)) {
                return gVar;
            }
        }
        return null;
    }

    public int l() {
        return this.o;
    }

    public o m() {
        return this.a;
    }

    public List<Layer> n(String str) {
        return this.c.get(str);
    }

    public float o() {
        return this.k;
    }

    public boolean p() {
        return this.n;
    }

    public void q(int i) {
        this.o += i;
    }

    public void r(Rect rect, float f, float f3, float f4, List<Layer> list, u.b.d<Layer> dVar, Map<String, List<Layer>> map, Map<String, h> map2, u.b.h<com.airbnb.lottie.model.c> hVar, Map<String, com.airbnb.lottie.model.b> map3, List<com.airbnb.lottie.model.g> list2) {
        this.j = rect;
        this.k = f;
        this.l = f3;
        this.m = f4;
        this.i = list;
        this.h = dVar;
        this.c = map;
        this.d = map2;
        this.g = hVar;
        this.f2004e = map3;
        this.f = list2;
    }

    public Layer s(long j) {
        return this.h.f(j);
    }

    public void t(boolean z) {
        this.n = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<Layer> it = this.i.iterator();
        while (it.hasNext()) {
            sb.append(it.next().w("\t"));
        }
        return sb.toString();
    }

    public void u(boolean z) {
        this.a.b(z);
    }
}
