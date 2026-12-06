package org.webrtc;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: Predicate.java */
/* JADX INFO: loaded from: classes4.dex */
class k1<T> implements l1<T> {
    final /* synthetic */ l1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l1 f6870b;

    k1(l1 l1Var, l1 l1Var2) {
        this.f6870b = l1Var;
        this.a = l1Var2;
    }

    @Override // org.webrtc.l1
    public /* synthetic */ l1<T> a(l1<? super T> l1Var) {
        return j1.a(this, l1Var);
    }

    @Override // org.webrtc.l1
    public boolean test(T t2) {
        return this.f6870b.test(t2) && this.a.test(t2);
    }
}
