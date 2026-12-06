package com.google.android.play.core.splitcompat;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class o implements Runnable {
    final /* synthetic */ a a;

    o(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.a.a();
        } catch (Exception e2) {
            Log.e("SplitCompat", "Failed to cleanup splitcompat storage", e2);
        }
    }
}
