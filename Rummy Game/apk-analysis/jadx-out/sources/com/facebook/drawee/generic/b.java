package com.facebook.drawee.generic;

import android.R;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import com.facebook.drawee.drawable.p;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p1.b.d.c.k;

/* JADX INFO: compiled from: GenericDraweeHierarchyBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final p.b s = p.b.f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p.b f2764t = p.b.g;
    private Resources a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2765b;
    private float c;
    private Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p.b f2766e;
    private Drawable f;
    private p.b g;
    private Drawable h;
    private p.b i;
    private Drawable j;
    private p.b k;
    private p.b l;
    private PointF m;
    private ColorFilter n;
    private Drawable o;
    private List<Drawable> p;
    private Drawable q;
    private RoundingParams r;

    public b(Resources resources) {
        this.a = resources;
        t();
    }

    private void K() {
        List<Drawable> list = this.p;
        if (list != null) {
            Iterator<Drawable> it = list.iterator();
            while (it.hasNext()) {
                k.g(it.next());
            }
        }
    }

    private void t() {
        this.f2765b = 300;
        this.c = 0.0f;
        this.d = null;
        p.b bVar = s;
        this.f2766e = bVar;
        this.f = null;
        this.g = bVar;
        this.h = null;
        this.i = bVar;
        this.j = null;
        this.k = bVar;
        this.l = f2764t;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
    }

    public static b u(Resources resources) {
        return new b(resources);
    }

    public b A(p.b bVar) {
        this.i = bVar;
        return this;
    }

    public b B(Drawable drawable) {
        if (drawable == null) {
            this.p = null;
        } else {
            this.p = Arrays.asList(drawable);
        }
        return this;
    }

    public b C(Drawable drawable) {
        this.d = drawable;
        return this;
    }

    public b D(p.b bVar) {
        this.f2766e = bVar;
        return this;
    }

    public b E(Drawable drawable) {
        if (drawable == null) {
            this.q = null;
        } else {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable);
            this.q = stateListDrawable;
        }
        return this;
    }

    public b F(Drawable drawable) {
        this.j = drawable;
        return this;
    }

    public b G(p.b bVar) {
        this.k = bVar;
        return this;
    }

    public b H(Drawable drawable) {
        this.f = drawable;
        return this;
    }

    public b I(p.b bVar) {
        this.g = bVar;
        return this;
    }

    public b J(RoundingParams roundingParams) {
        this.r = roundingParams;
        return this;
    }

    public a a() {
        K();
        return new a(this);
    }

    public ColorFilter b() {
        return this.n;
    }

    public PointF c() {
        return this.m;
    }

    public p.b d() {
        return this.l;
    }

    public Drawable e() {
        return this.o;
    }

    public float f() {
        return this.c;
    }

    public int g() {
        return this.f2765b;
    }

    public Drawable h() {
        return this.h;
    }

    public p.b i() {
        return this.i;
    }

    public List<Drawable> j() {
        return this.p;
    }

    public Drawable k() {
        return this.d;
    }

    public p.b l() {
        return this.f2766e;
    }

    public Drawable m() {
        return this.q;
    }

    public Drawable n() {
        return this.j;
    }

    public p.b o() {
        return this.k;
    }

    public Resources p() {
        return this.a;
    }

    public Drawable q() {
        return this.f;
    }

    public p.b r() {
        return this.g;
    }

    public RoundingParams s() {
        return this.r;
    }

    public b v(p.b bVar) {
        this.l = bVar;
        return this;
    }

    public b w(Drawable drawable) {
        this.o = drawable;
        return this;
    }

    public b x(float f) {
        this.c = f;
        return this;
    }

    public b y(int i) {
        this.f2765b = i;
        return this;
    }

    public b z(Drawable drawable) {
        this.h = drawable;
        return this;
    }
}
