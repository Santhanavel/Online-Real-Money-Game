package com.google.android.play.core.splitcompat;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class n implements Runnable {
    final /* synthetic */ Context a;

    n(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.play.core.splitinstall.o.f(this.a).c(true);
    }
}
