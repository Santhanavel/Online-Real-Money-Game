package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class h<ResultT> implements n<ResultT> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4421b = new Object();
    private final a<ResultT> c;

    public h(Executor executor, a<ResultT> aVar) {
        this.a = executor;
        this.c = aVar;
    }

    @Override // com.google.android.play.core.tasks.n
    public final void a(d<ResultT> dVar) {
        synchronized (this.f4421b) {
            if (this.c == null) {
                return;
            }
            this.a.execute(new g(this, dVar));
        }
    }
}
