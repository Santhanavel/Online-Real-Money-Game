package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.i.j;
import com.airbnb.lottie.model.i.k;
import com.airbnb.lottie.model.i.l;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class Layer {
    private final List<com.airbnb.lottie.model.content.b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.airbnb.lottie.e f2071b;
    private final String c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LayerType f2072e;
    private final long f;
    private final String g;
    private final List<Mask> h;
    private final l i;
    private final int j;
    private final int k;
    private final int l;
    private final float m;
    private final float n;
    private final int o;
    private final int p;
    private final j q;
    private final k r;
    private final com.airbnb.lottie.model.i.b s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<com.airbnb.lottie.v.a<Float>> f2073t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final MatteType f2074u;
    private final boolean v;

    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        UNKNOWN
    }

    public Layer(List<com.airbnb.lottie.model.content.b> list, com.airbnb.lottie.e eVar, String str, long j, LayerType layerType, long j2, String str2, List<Mask> list2, l lVar, int i, int i2, int i3, float f, float f3, int i4, int i5, j jVar, k kVar, List<com.airbnb.lottie.v.a<Float>> list3, MatteType matteType, com.airbnb.lottie.model.i.b bVar, boolean z) {
        this.a = list;
        this.f2071b = eVar;
        this.c = str;
        this.d = j;
        this.f2072e = layerType;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = lVar;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f3;
        this.o = i4;
        this.p = i5;
        this.q = jVar;
        this.r = kVar;
        this.f2073t = list3;
        this.f2074u = matteType;
        this.s = bVar;
        this.v = z;
    }

    com.airbnb.lottie.e a() {
        return this.f2071b;
    }

    public long b() {
        return this.d;
    }

    List<com.airbnb.lottie.v.a<Float>> c() {
        return this.f2073t;
    }

    public LayerType d() {
        return this.f2072e;
    }

    List<Mask> e() {
        return this.h;
    }

    MatteType f() {
        return this.f2074u;
    }

    String g() {
        return this.c;
    }

    long h() {
        return this.f;
    }

    int i() {
        return this.p;
    }

    int j() {
        return this.o;
    }

    String k() {
        return this.g;
    }

    List<com.airbnb.lottie.model.content.b> l() {
        return this.a;
    }

    int m() {
        return this.l;
    }

    int n() {
        return this.k;
    }

    int o() {
        return this.j;
    }

    float p() {
        return this.n / this.f2071b.e();
    }

    j q() {
        return this.q;
    }

    k r() {
        return this.r;
    }

    com.airbnb.lottie.model.i.b s() {
        return this.s;
    }

    float t() {
        return this.m;
    }

    public String toString() {
        return w("");
    }

    l u() {
        return this.i;
    }

    public boolean v() {
        return this.v;
    }

    public String w(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(g());
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        Layer layerS = this.f2071b.s(h());
        if (layerS != null) {
            sb.append("\t\tParents: ");
            sb.append(layerS.g());
            Layer layerS2 = this.f2071b.s(layerS.h());
            while (layerS2 != null) {
                sb.append("->");
                sb.append(layerS2.g());
                layerS2 = this.f2071b.s(layerS2.h());
            }
            sb.append(str);
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        if (!e().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(e().size());
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        if (o() != 0 && n() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(o()), Integer.valueOf(n()), Integer.valueOf(m())));
        }
        if (!this.a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (com.airbnb.lottie.model.content.b bVar : this.a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(bVar);
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
        }
        return sb.toString();
    }
}
