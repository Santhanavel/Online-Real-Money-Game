package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class ag implements Runnable {
    final /* synthetic */ ae.b a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ae f96a;

    ag(ae aeVar, ae.b bVar) {
        this.f96a = aeVar;
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f96a.a(this.a);
    }
}
