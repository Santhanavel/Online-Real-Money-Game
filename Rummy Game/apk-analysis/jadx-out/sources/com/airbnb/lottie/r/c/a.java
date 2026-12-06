package com.airbnb.lottie.r.c;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<K, A> {
    private final d<K> c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.airbnb.lottie.v.c<A> f2113e;
    final List<b> a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2112b = false;
    protected float d = 0.0f;
    private A f = null;
    private float g = -1.0f;
    private float h = -1.0f;

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class c<T> implements d<T> {
        private c() {
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public boolean a(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public com.airbnb.lottie.v.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public boolean c(float f) {
            return false;
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public float d() {
            return 1.0f;
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public float e() {
            return 0.0f;
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private interface d<T> {
        boolean a(float f);

        com.airbnb.lottie.v.a<T> b();

        boolean c(float f);

        float d();

        float e();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class e<T> implements d<T> {
        private final List<? extends com.airbnb.lottie.v.a<T>> a;
        private com.airbnb.lottie.v.a<T> c = null;
        private float d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.airbnb.lottie.v.a<T> f2114b = f(0.0f);

        e(List<? extends com.airbnb.lottie.v.a<T>> list) {
            this.a = list;
        }

        private com.airbnb.lottie.v.a<T> f(float f) {
            List<? extends com.airbnb.lottie.v.a<T>> list = this.a;
            com.airbnb.lottie.v.a<T> aVar = list.get(list.size() - 1);
            if (f >= aVar.e()) {
                return aVar;
            }
            for (int size = this.a.size() - 2; size >= 1; size--) {
                com.airbnb.lottie.v.a<T> aVar2 = this.a.get(size);
                if (this.f2114b != aVar2 && aVar2.a(f)) {
                    return aVar2;
                }
            }
            return this.a.get(0);
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public boolean a(float f) {
            if (this.c == this.f2114b && this.d == f) {
                return true;
            }
            this.c = this.f2114b;
            this.d = f;
            return false;
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public com.airbnb.lottie.v.a<T> b() {
            return this.f2114b;
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public boolean c(float f) {
            if (this.f2114b.a(f)) {
                return !this.f2114b.h();
            }
            this.f2114b = f(f);
            return true;
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public float d() {
            List<? extends com.airbnb.lottie.v.a<T>> list = this.a;
            return list.get(list.size() - 1).b();
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public float e() {
            return this.a.get(0).e();
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class f<T> implements d<T> {
        private final com.airbnb.lottie.v.a<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f2115b = -1.0f;

        f(List<? extends com.airbnb.lottie.v.a<T>> list) {
            this.a = list.get(0);
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public boolean a(float f) {
            if (this.f2115b == f) {
                return true;
            }
            this.f2115b = f;
            return false;
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public com.airbnb.lottie.v.a<T> b() {
            return this.a;
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public boolean c(float f) {
            return !this.a.h();
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public float d() {
            return this.a.b();
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public float e() {
            return this.a.e();
        }

        @Override // com.airbnb.lottie.r.c.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    a(List<? extends com.airbnb.lottie.v.a<K>> list) {
        this.c = n(list);
    }

    private float g() {
        if (this.g == -1.0f) {
            this.g = this.c.e();
        }
        return this.g;
    }

    private static <T> d<T> n(List<? extends com.airbnb.lottie.v.a<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.a.add(bVar);
    }

    protected com.airbnb.lottie.v.a<K> b() {
        com.airbnb.lottie.c.a("BaseKeyframeAnimation#getCurrentKeyframe");
        com.airbnb.lottie.v.a<K> aVarB = this.c.b();
        com.airbnb.lottie.c.b("BaseKeyframeAnimation#getCurrentKeyframe");
        return aVarB;
    }

    float c() {
        if (this.h == -1.0f) {
            this.h = this.c.d();
        }
        return this.h;
    }

    protected float d() {
        com.airbnb.lottie.v.a<K> aVarB = b();
        if (aVarB.h()) {
            return 0.0f;
        }
        return aVarB.d.getInterpolation(e());
    }

    float e() {
        if (this.f2112b) {
            return 0.0f;
        }
        com.airbnb.lottie.v.a<K> aVarB = b();
        if (aVarB.h()) {
            return 0.0f;
        }
        return (this.d - aVarB.e()) / (aVarB.b() - aVarB.e());
    }

    public float f() {
        return this.d;
    }

    public A h() {
        float fD = d();
        if (this.f2113e == null && this.c.a(fD)) {
            return this.f;
        }
        A aI = i(b(), fD);
        this.f = aI;
        return aI;
    }

    abstract A i(com.airbnb.lottie.v.a<K> aVar, float f3);

    public void j() {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).a();
        }
    }

    public void k() {
        this.f2112b = true;
    }

    public void l(float f3) {
        if (this.c.isEmpty()) {
            return;
        }
        if (f3 < g()) {
            f3 = g();
        } else if (f3 > c()) {
            f3 = c();
        }
        if (f3 == this.d) {
            return;
        }
        this.d = f3;
        if (this.c.c(f3)) {
            j();
        }
    }

    public void m(com.airbnb.lottie.v.c<A> cVar) {
        com.airbnb.lottie.v.c<A> cVar2 = this.f2113e;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f2113e = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
