package com.facebook.imagepipeline.c;

import android.content.ContentResolver;
import android.net.Uri;
import com.facebook.imagepipeline.producers.c1;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.q;
import com.facebook.imagepipeline.producers.r;
import com.facebook.imagepipeline.producers.t;
import com.facebook.imagepipeline.producers.y0;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ProducerSequenceFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class p {
    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> A;
    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> B;
    Map<n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>>, n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>>> C = new HashMap();
    Map<n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>>, n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>>> D;
    private final ContentResolver a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f2807b;
    private final j0 c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2808e;
    private final boolean f;
    private final y0 g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final com.facebook.imagepipeline.k.d k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> p;
    n0<com.facebook.imagepipeline.image.d> q;
    n0<com.facebook.imagepipeline.image.d> r;
    n0<Void> s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    n0<Void> f2809t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private n0<com.facebook.imagepipeline.image.d> f2810u;
    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> v;
    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> w;
    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> x;
    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> y;
    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> z;

    public p(ContentResolver contentResolver, o oVar, j0 j0Var, boolean z, boolean z2, y0 y0Var, boolean z3, boolean z4, boolean z5, boolean z6, com.facebook.imagepipeline.k.d dVar, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.a = contentResolver;
        this.f2807b = oVar;
        this.c = j0Var;
        this.d = z;
        this.f2808e = z2;
        this.n = z9;
        new HashMap();
        this.D = new HashMap();
        this.g = y0Var;
        this.h = z3;
        this.i = z4;
        this.f = z5;
        this.j = z6;
        this.k = dVar;
        this.l = z7;
        this.m = z8;
        this.o = z10;
    }

    private n0<com.facebook.imagepipeline.image.d> A(c1<com.facebook.imagepipeline.image.d>[] c1VarArr) {
        return this.f2807b.D(this.f2807b.G(c1VarArr), true, this.k);
    }

    private n0<com.facebook.imagepipeline.image.d> B(n0<com.facebook.imagepipeline.image.d> n0Var, c1<com.facebook.imagepipeline.image.d>[] c1VarArr) {
        return o.h(A(c1VarArr), this.f2807b.F(this.f2807b.D(o.a(n0Var), true, this.k)));
    }

    private static void C(ImageRequest imageRequest) {
        p1.b.d.c.k.g(imageRequest);
        p1.b.d.c.k.b(Boolean.valueOf(imageRequest.g().getValue() <= ImageRequest.RequestLevel.ENCODED_MEMORY_CACHE.getValue()));
    }

    private synchronized n0<com.facebook.imagepipeline.image.d> a() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence");
        }
        if (this.q == null) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence:init");
            }
            this.q = this.f2807b.b(z(this.f2807b.v()), this.g);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return this.q;
    }

    private synchronized n0<com.facebook.imagepipeline.image.d> b() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence");
        }
        if (this.r == null) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence:init");
            }
            this.r = this.f2807b.b(e(), this.g);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return this.r;
    }

    private n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> c(ImageRequest imageRequest) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getBasicDecodedImageSequence");
            }
            p1.b.d.c.k.g(imageRequest);
            Uri uriR = imageRequest.r();
            p1.b.d.c.k.h(uriR, "Uri is null.");
            int iS = imageRequest.s();
            if (iS == 0) {
                n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarP = p();
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
                return n0VarP;
            }
            switch (iS) {
                case 2:
                    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarO = o();
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                    return n0VarO;
                case 3:
                    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarM = m();
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                    return n0VarM;
                case 4:
                    if (p1.b.d.e.a.c(this.a.getType(uriR))) {
                        n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarO2 = o();
                        if (com.facebook.imagepipeline.j.b.d()) {
                            com.facebook.imagepipeline.j.b.b();
                        }
                        return n0VarO2;
                    }
                    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarK = k();
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                    return n0VarK;
                case 5:
                    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarJ = j();
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                    return n0VarJ;
                case 6:
                    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarN = n();
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                    return n0VarN;
                case 7:
                    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarF = f();
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                    return n0VarF;
                case 8:
                    n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarS = s();
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                    return n0VarS;
                default:
                    throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + t(uriR));
            }
        } catch (Throwable th) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
            throw th;
        }
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> d(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarF;
        n0VarF = this.D.get(n0Var);
        if (n0VarF == null) {
            n0VarF = this.f2807b.f(n0Var);
            this.D.put(n0Var, n0VarF);
        }
        return n0VarF;
    }

    private synchronized n0<com.facebook.imagepipeline.image.d> e() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence");
        }
        if (this.f2810u == null) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence:init");
            }
            n0<com.facebook.imagepipeline.image.d> n0VarI = this.n ? this.f2807b.i(this.c) : z(this.f2807b.y(this.c));
            p1.b.d.c.k.g(n0VarI);
            com.facebook.imagepipeline.producers.a aVarA = o.a(n0VarI);
            this.f2810u = aVarA;
            this.f2810u = this.f2807b.D(aVarA, this.d && !this.h, this.k);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return this.f2810u;
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> f() {
        if (this.A == null) {
            n0<com.facebook.imagepipeline.image.d> n0VarJ = this.f2807b.j();
            if (p1.b.d.g.c.a && (!this.f2808e || p1.b.d.g.c.f6934b == null)) {
                n0VarJ = this.f2807b.H(n0VarJ);
            }
            this.A = v(this.f2807b.D(o.a(n0VarJ), true, this.k));
        }
        return this.A;
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> h(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        return this.f2807b.l(n0Var);
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> j() {
        if (this.z == null) {
            this.z = w(this.f2807b.r());
        }
        return this.z;
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> k() {
        if (this.x == null) {
            this.x = x(this.f2807b.s(), new c1[]{this.f2807b.t(), this.f2807b.u()});
        }
        return this.x;
    }

    private synchronized n0<Void> l() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence");
        }
        if (this.s == null) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence:init");
            }
            this.s = this.f2807b.E(a());
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return this.s;
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> m() {
        if (this.v == null) {
            this.v = w(this.f2807b.v());
        }
        return this.v;
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n() {
        if (this.y == null) {
            this.y = w(this.f2807b.w());
        }
        return this.y;
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> o() {
        if (this.w == null) {
            this.w = u(this.f2807b.x());
        }
        return this.w;
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> p() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getNetworkFetchSequence");
        }
        if (this.p == null) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getNetworkFetchSequence:init");
            }
            this.p = v(e());
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return this.p;
    }

    private synchronized n0<Void> q() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence");
        }
        if (this.f2809t == null) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence:init");
            }
            this.f2809t = this.f2807b.E(b());
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return this.f2809t;
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> r(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarA;
        n0VarA = this.C.get(n0Var);
        if (n0VarA == null) {
            n0VarA = this.f2807b.A(this.f2807b.B(n0Var));
            this.C.put(n0Var, n0VarA);
        }
        return n0VarA;
    }

    private synchronized n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> s() {
        if (this.B == null) {
            this.B = w(this.f2807b.C());
        }
        return this.B;
    }

    private static String t(Uri uri) {
        String strValueOf = String.valueOf(uri);
        if (strValueOf.length() <= 30) {
            return strValueOf;
        }
        return strValueOf.substring(0, 30) + "...";
    }

    private n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> u(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarB = this.f2807b.b(this.f2807b.d(this.f2807b.e(n0Var)), this.g);
        if (!this.l && !this.m) {
            return this.f2807b.c(n0VarB);
        }
        return this.f2807b.g(this.f2807b.c(n0VarB));
    }

    private n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> v(n0<com.facebook.imagepipeline.image.d> n0Var) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        }
        n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarU = u(this.f2807b.k(n0Var));
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return n0VarU;
    }

    private n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> w(n0<com.facebook.imagepipeline.image.d> n0Var) {
        return x(n0Var, new c1[]{this.f2807b.u()});
    }

    private n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> x(n0<com.facebook.imagepipeline.image.d> n0Var, c1<com.facebook.imagepipeline.image.d>[] c1VarArr) {
        return v(B(z(n0Var), c1VarArr));
    }

    private n0<com.facebook.imagepipeline.image.d> y(n0<com.facebook.imagepipeline.image.d> n0Var) {
        r rVarN;
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#newDiskCacheSequence");
        }
        if (this.f) {
            rVarN = this.f2807b.n(this.f2807b.z(n0Var));
        } else {
            rVarN = this.f2807b.n(n0Var);
        }
        q qVarM = this.f2807b.m(rVarN);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return qVarM;
    }

    private n0<com.facebook.imagepipeline.image.d> z(n0<com.facebook.imagepipeline.image.d> n0Var) {
        if (p1.b.d.g.c.a && (!this.f2808e || p1.b.d.g.c.f6934b == null)) {
            n0Var = this.f2807b.H(n0Var);
        }
        if (this.j) {
            n0Var = y(n0Var);
        }
        t tVarP = this.f2807b.p(n0Var);
        if (!this.m) {
            return this.f2807b.o(tVarP);
        }
        return this.f2807b.o(this.f2807b.q(tVarP));
    }

    public n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> g(ImageRequest imageRequest) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("ProducerSequenceFactory#getDecodedImageProducerSequence");
        }
        n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0VarC = c(imageRequest);
        if (imageRequest.h() != null) {
            n0VarC = r(n0VarC);
        }
        if (this.i) {
            n0VarC = d(n0VarC);
        }
        if (this.o && imageRequest.d() > 0) {
            n0VarC = h(n0VarC);
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return n0VarC;
    }

    public n0<Void> i(ImageRequest imageRequest) {
        C(imageRequest);
        int iS = imageRequest.s();
        if (iS == 0) {
            return q();
        }
        if (iS == 2 || iS == 3) {
            return l();
        }
        throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + t(imageRequest.r()));
    }
}
