package com.google.android.play.core.splitcompat;

import android.util.Log;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class p implements Runnable {
    final /* synthetic */ Set a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f4412b;

    p(a aVar, Set set) {
        this.f4412b = aVar;
        this.a = set;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                this.f4412b.a.n((String) it.next());
            }
        } catch (Exception e2) {
            Log.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e2);
        }
    }
}
