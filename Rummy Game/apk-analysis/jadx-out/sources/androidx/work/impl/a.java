package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.work.r;

/* JADX INFO: compiled from: DefaultRunnableScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements r {
    private final Handler a = androidx.core.os.d.a(Looper.getMainLooper());

    @Override // androidx.work.r
    public void a(long j, Runnable runnable) {
        this.a.postDelayed(runnable, j);
    }

    @Override // androidx.work.r
    public void b(Runnable runnable) {
        this.a.removeCallbacks(runnable);
    }
}
