package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class cn implements Runnable {
    final /* synthetic */ ck a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f272a;

    cn(ck ckVar, String str) {
        this.a = ckVar;
        this.f272a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ax.a().a(this.f272a, true);
    }
}
