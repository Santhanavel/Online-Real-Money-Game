package org.greenrobot.eventbus;

/* JADX INFO: compiled from: Subscription.java */
/* JADX INFO: loaded from: classes4.dex */
final class p {
    final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n f6790b;
    volatile boolean c = true;

    p(Object obj, n nVar) {
        this.a = obj;
        this.f6790b = nVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.a == pVar.a && this.f6790b.equals(pVar.f6790b);
    }

    public int hashCode() {
        return this.a.hashCode() + this.f6790b.f.hashCode();
    }
}
