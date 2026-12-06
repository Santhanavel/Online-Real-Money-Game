package com.google.firebase.crash;

/* JADX INFO: loaded from: classes2.dex */
final class d implements Runnable {
    private final /* synthetic */ FirebaseCrash a;

    d(FirebaseCrash firebaseCrash) {
        this.a = firebaseCrash;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.i();
    }
}
