package com.google.android.play.core.tasks;

/* JADX INFO: loaded from: classes2.dex */
public final class p<ResultT> {
    private final s<ResultT> a = new s<>();

    public final void a(ResultT resultt) {
        this.a.h(resultt);
    }

    public final void b(Exception exc) {
        this.a.j(exc);
    }

    public final d<ResultT> c() {
        return this.a;
    }

    public final void d(Exception exc) {
        this.a.k(exc);
    }

    public final void e(ResultT resultt) {
        this.a.i(resultt);
    }
}
