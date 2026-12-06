package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class m<ResultT> implements n<ResultT> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4425b = new Object();
    private final c<? super ResultT> c;

    public m(Executor executor, c<? super ResultT> cVar) {
        this.a = executor;
        this.c = cVar;
    }

    @Override // com.google.android.play.core.tasks.n
    public final void a(d<ResultT> dVar) {
        if (dVar.g()) {
            synchronized (this.f4425b) {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new l(this, dVar));
            }
        }
    }
}
