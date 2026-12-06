package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class cb extends Thread {
    final /* synthetic */ ca a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cb(ca caVar, String str) {
        super(str);
        this.a = caVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.a.a.m225a();
        } catch (Exception e2) {
            this.a.c(9, e2);
        }
    }
}
