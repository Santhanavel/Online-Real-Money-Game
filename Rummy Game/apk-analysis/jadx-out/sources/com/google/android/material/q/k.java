package com.google.android.material.q;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.material.R$styleable;

/* JADX INFO: compiled from: ShapeAppearanceModel.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {
    d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f4217b;
    d c;
    d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.google.android.material.q.c f4218e;
    com.google.android.material.q.c f;
    com.google.android.material.q.c g;
    com.google.android.material.q.c h;
    f i;
    f j;
    f k;
    f l;

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public interface c {
        com.google.android.material.q.c a(com.google.android.material.q.c cVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i, int i2) {
        return c(context, i, i2, 0);
    }

    private static b c(Context context, int i, int i2, int i3) {
        return d(context, i, i2, new com.google.android.material.q.a(i3));
    }

    private static b d(Context context, int i, int i2, com.google.android.material.q.c cVar) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, R$styleable.ShapeAppearance);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamily, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopLeft, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopRight, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomRight, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomLeft, i3);
            com.google.android.material.q.c cVarM = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSize, cVar);
            com.google.android.material.q.c cVarM2 = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopLeft, cVarM);
            com.google.android.material.q.c cVarM3 = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopRight, cVarM);
            com.google.android.material.q.c cVarM4 = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomRight, cVarM);
            com.google.android.material.q.c cVarM5 = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomLeft, cVarM);
            b bVar = new b();
            bVar.x(i4, cVarM2);
            bVar.B(i5, cVarM3);
            bVar.t(i6, cVarM4);
            bVar.p(i7, cVarM5);
            return bVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i, int i2) {
        return f(context, attributeSet, i, i2, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        return g(context, attributeSet, i, i2, new com.google.android.material.q.a(i3));
    }

    public static b g(Context context, AttributeSet attributeSet, int i, int i2, com.google.android.material.q.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static com.google.android.material.q.c m(TypedArray typedArray, int i, com.google.android.material.q.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i2 = typedValuePeekValue.type;
        if (i2 == 5) {
            return new com.google.android.material.q.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i2 == 6 ? new i(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public f h() {
        return this.k;
    }

    public d i() {
        return this.d;
    }

    public com.google.android.material.q.c j() {
        return this.h;
    }

    public d k() {
        return this.c;
    }

    public com.google.android.material.q.c l() {
        return this.g;
    }

    public f n() {
        return this.l;
    }

    public f o() {
        return this.j;
    }

    public f p() {
        return this.i;
    }

    public d q() {
        return this.a;
    }

    public com.google.android.material.q.c r() {
        return this.f4218e;
    }

    public d s() {
        return this.f4217b;
    }

    public com.google.android.material.q.c t() {
        return this.f;
    }

    public boolean u(RectF rectF) {
        boolean z = this.l.getClass().equals(f.class) && this.j.getClass().equals(f.class) && this.i.getClass().equals(f.class) && this.k.getClass().equals(f.class);
        float fA = this.f4218e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f4217b instanceof j) && (this.a instanceof j) && (this.c instanceof j) && (this.d instanceof j));
    }

    public b v() {
        return new b(this);
    }

    public k w(float f) {
        b bVarV = v();
        bVarV.o(f);
        return bVarV.m();
    }

    public k x(c cVar) {
        b bVarV = v();
        bVarV.A(cVar.a(r()));
        bVarV.E(cVar.a(t()));
        bVarV.s(cVar.a(j()));
        bVarV.w(cVar.a(l()));
        return bVarV.m();
    }

    private k(b bVar) {
        this.a = bVar.a;
        this.f4217b = bVar.f4219b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.f4218e = bVar.f4220e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
    }

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public static final class b {
        private d a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f4219b;
        private d c;
        private d d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.google.android.material.q.c f4220e;
        private com.google.android.material.q.c f;
        private com.google.android.material.q.c g;
        private com.google.android.material.q.c h;
        private f i;
        private f j;
        private f k;
        private f l;

        public b() {
            this.a = h.b();
            this.f4219b = h.b();
            this.c = h.b();
            this.d = h.b();
            this.f4220e = new com.google.android.material.q.a(0.0f);
            this.f = new com.google.android.material.q.a(0.0f);
            this.g = new com.google.android.material.q.a(0.0f);
            this.h = new com.google.android.material.q.a(0.0f);
            this.i = h.c();
            this.j = h.c();
            this.k = h.c();
            this.l = h.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).a;
            }
            return -1.0f;
        }

        public b A(com.google.android.material.q.c cVar) {
            this.f4220e = cVar;
            return this;
        }

        public b B(int i, com.google.android.material.q.c cVar) {
            C(h.a(i));
            E(cVar);
            return this;
        }

        public b C(d dVar) {
            this.f4219b = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                D(fN);
            }
            return this;
        }

        public b D(float f) {
            this.f = new com.google.android.material.q.a(f);
            return this;
        }

        public b E(com.google.android.material.q.c cVar) {
            this.f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f) {
            z(f);
            D(f);
            v(f);
            r(f);
            return this;
        }

        public b p(int i, com.google.android.material.q.c cVar) {
            q(h.a(i));
            s(cVar);
            return this;
        }

        public b q(d dVar) {
            this.d = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                r(fN);
            }
            return this;
        }

        public b r(float f) {
            this.h = new com.google.android.material.q.a(f);
            return this;
        }

        public b s(com.google.android.material.q.c cVar) {
            this.h = cVar;
            return this;
        }

        public b t(int i, com.google.android.material.q.c cVar) {
            u(h.a(i));
            w(cVar);
            return this;
        }

        public b u(d dVar) {
            this.c = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                v(fN);
            }
            return this;
        }

        public b v(float f) {
            this.g = new com.google.android.material.q.a(f);
            return this;
        }

        public b w(com.google.android.material.q.c cVar) {
            this.g = cVar;
            return this;
        }

        public b x(int i, com.google.android.material.q.c cVar) {
            y(h.a(i));
            A(cVar);
            return this;
        }

        public b y(d dVar) {
            this.a = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                z(fN);
            }
            return this;
        }

        public b z(float f) {
            this.f4220e = new com.google.android.material.q.a(f);
            return this;
        }

        public b(k kVar) {
            this.a = h.b();
            this.f4219b = h.b();
            this.c = h.b();
            this.d = h.b();
            this.f4220e = new com.google.android.material.q.a(0.0f);
            this.f = new com.google.android.material.q.a(0.0f);
            this.g = new com.google.android.material.q.a(0.0f);
            this.h = new com.google.android.material.q.a(0.0f);
            this.i = h.c();
            this.j = h.c();
            this.k = h.c();
            this.l = h.c();
            this.a = kVar.a;
            this.f4219b = kVar.f4217b;
            this.c = kVar.c;
            this.d = kVar.d;
            this.f4220e = kVar.f4218e;
            this.f = kVar.f;
            this.g = kVar.g;
            this.h = kVar.h;
            this.i = kVar.i;
            this.j = kVar.j;
            this.k = kVar.k;
            this.l = kVar.l;
        }
    }

    public k() {
        this.a = h.b();
        this.f4217b = h.b();
        this.c = h.b();
        this.d = h.b();
        this.f4218e = new com.google.android.material.q.a(0.0f);
        this.f = new com.google.android.material.q.a(0.0f);
        this.g = new com.google.android.material.q.a(0.0f);
        this.h = new com.google.android.material.q.a(0.0f);
        this.i = h.c();
        this.j = h.c();
        this.k = h.c();
        this.l = h.c();
    }
}
