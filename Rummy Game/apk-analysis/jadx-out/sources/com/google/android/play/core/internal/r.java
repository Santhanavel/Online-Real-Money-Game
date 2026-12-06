package com.google.android.play.core.internal;

import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class r implements Runnable {
    final /* synthetic */ List a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.splitinstall.d f4393b;
    final /* synthetic */ s c;

    r(s sVar, List list, com.google.android.play.core.splitinstall.d dVar) {
        this.c = sVar;
        this.a = list;
        this.f4393b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.c.c.b(this.a)) {
                s.c(this.c, this.f4393b);
            } else {
                s.d(this.c, this.a, this.f4393b);
            }
        } catch (Exception e2) {
            Log.e("SplitCompat", "Error checking verified files.", e2);
            this.f4393b.a(-11);
        }
    }
}
