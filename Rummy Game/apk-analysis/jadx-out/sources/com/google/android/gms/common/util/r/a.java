package com.google.android.gms.common.util.r;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p1.c.a.c.b.f.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Executor {
    private final Handler a;

    public a(Looper looper) {
        this.a = new e(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.post(runnable);
    }
}
