package com.google.android.play.core.internal;

/* JADX INFO: loaded from: classes2.dex */
final class k extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f4386b;

    k(q qVar) {
        this.f4386b = qVar;
    }

    @Override // com.google.android.play.core.internal.h
    public final void a() {
        if (this.f4386b.k != null) {
            this.f4386b.f4391b.d("Unbind from service.", new Object[0]);
            this.f4386b.a.unbindService(this.f4386b.j);
            this.f4386b.f4392e = false;
            this.f4386b.k = null;
            this.f4386b.j = null;
        }
    }
}
