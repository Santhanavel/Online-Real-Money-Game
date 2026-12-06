package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
final class dh extends ae.b {
    final /* synthetic */ Runnable a;

    dh(Runnable runnable) {
        this.a = runnable;
    }

    @Override // com.xiaomi.push.ae.b
    public void b() {
        this.a.run();
    }
}
