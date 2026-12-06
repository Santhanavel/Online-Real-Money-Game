package com.airbnb.lottie.t;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: KeyframeParser.java */
/* JADX INFO: loaded from: classes.dex */
class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static u.b.h<WeakReference<Interpolator>> f2131b;
    private static final Interpolator a = new LinearInterpolator();
    static JsonReader.a c = JsonReader.a.a("t", "s", "e", "o", "i", "h", "to", "ti");

    q() {
    }

    private static WeakReference<Interpolator> a(int i) {
        WeakReference<Interpolator> weakReferenceE;
        synchronized (q.class) {
            weakReferenceE = e().e(i);
        }
        return weakReferenceE;
    }

    static <T> com.airbnb.lottie.v.a<T> b(JsonReader jsonReader, com.airbnb.lottie.e eVar, float f, j0<T> j0Var, boolean z) throws IOException {
        return z ? c(eVar, jsonReader, f, j0Var) : d(jsonReader, f, j0Var);
    }

    private static <T> com.airbnb.lottie.v.a<T> c(com.airbnb.lottie.e eVar, JsonReader jsonReader, float f, j0<T> j0Var) throws IOException {
        Interpolator interpolator;
        T t2;
        Interpolator interpolatorA;
        jsonReader.c();
        PointF pointFE = null;
        PointF pointFE2 = null;
        T tA = null;
        T tA2 = null;
        PointF pointFE3 = null;
        PointF pointFE4 = null;
        boolean z = false;
        float fP = 0.0f;
        while (jsonReader.l()) {
            switch (jsonReader.E(c)) {
                case 0:
                    fP = (float) jsonReader.p();
                    break;
                case 1:
                    tA2 = j0Var.a(jsonReader, f);
                    break;
                case 2:
                    tA = j0Var.a(jsonReader, f);
                    break;
                case 3:
                    pointFE = p.e(jsonReader, f);
                    break;
                case 4:
                    pointFE2 = p.e(jsonReader, f);
                    break;
                case 5:
                    z = jsonReader.s() == 1;
                    break;
                case 6:
                    pointFE4 = p.e(jsonReader, f);
                    break;
                case 7:
                    pointFE3 = p.e(jsonReader, f);
                    break;
                default:
                    jsonReader.G();
                    break;
            }
        }
        jsonReader.g();
        if (z) {
            interpolator = a;
            t2 = tA2;
        } else {
            if (pointFE == null || pointFE2 == null) {
                interpolator = a;
            } else {
                float f3 = -f;
                pointFE.x = com.airbnb.lottie.u.g.b(pointFE.x, f3, f);
                pointFE.y = com.airbnb.lottie.u.g.b(pointFE.y, -100.0f, 100.0f);
                pointFE2.x = com.airbnb.lottie.u.g.b(pointFE2.x, f3, f);
                float fB = com.airbnb.lottie.u.g.b(pointFE2.y, -100.0f, 100.0f);
                pointFE2.y = fB;
                int i = com.airbnb.lottie.u.h.i(pointFE.x, pointFE.y, pointFE2.x, fB);
                WeakReference<Interpolator> weakReferenceA = a(i);
                Interpolator interpolator2 = weakReferenceA != null ? weakReferenceA.get() : null;
                if (weakReferenceA == null || interpolator2 == null) {
                    pointFE.x /= f;
                    pointFE.y /= f;
                    float f4 = pointFE2.x / f;
                    pointFE2.x = f4;
                    float f5 = pointFE2.y / f;
                    pointFE2.y = f5;
                    try {
                        interpolatorA = androidx.core.view.j0.b.a(pointFE.x, pointFE.y, f4, f5);
                    } catch (IllegalArgumentException e2) {
                        interpolatorA = e2.getMessage().equals("The Path cannot loop back on itself.") ? androidx.core.view.j0.b.a(Math.min(pointFE.x, 1.0f), pointFE.y, Math.max(pointFE2.x, 0.0f), pointFE2.y) : new LinearInterpolator();
                    }
                    interpolator2 = interpolatorA;
                    try {
                        f(i, new WeakReference(interpolator2));
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                }
                interpolator = interpolator2;
            }
            t2 = tA;
        }
        com.airbnb.lottie.v.a<T> aVar = new com.airbnb.lottie.v.a<>(eVar, tA2, t2, interpolator, fP, null);
        aVar.m = pointFE4;
        aVar.n = pointFE3;
        return aVar;
    }

    private static <T> com.airbnb.lottie.v.a<T> d(JsonReader jsonReader, float f, j0<T> j0Var) throws IOException {
        return new com.airbnb.lottie.v.a<>(j0Var.a(jsonReader, f));
    }

    private static u.b.h<WeakReference<Interpolator>> e() {
        if (f2131b == null) {
            f2131b = new u.b.h<>();
        }
        return f2131b;
    }

    private static void f(int i, WeakReference<Interpolator> weakReference) {
        synchronized (q.class) {
            f2131b.i(i, weakReference);
        }
    }
}
