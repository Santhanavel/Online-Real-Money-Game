package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class k<ResultT> implements n<ResultT> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4423b = new Object();
    private final b c;

    public k(Executor executor, b bVar) {
        this.a = executor;
        this.c = bVar;
    }

    @Override // com.google.android.play.core.tasks.n
    public final void a(d<ResultT> dVar) {
        if (dVar.g()) {
            return;
        }
        synchronized (this.f4423b) {
            if (this.c == null) {
                return;
            }
            this.a.execute(new i(this, dVar));
        }
    }
}
