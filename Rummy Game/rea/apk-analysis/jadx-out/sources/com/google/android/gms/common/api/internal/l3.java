package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class l3 implements Runnable {
    final /* synthetic */ w a;

    l3(w wVar) {
        this.a = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.m.lock();
        try {
            w.y(this.a);
        } finally {
            this.a.m.unlock();
        }
    }
}
