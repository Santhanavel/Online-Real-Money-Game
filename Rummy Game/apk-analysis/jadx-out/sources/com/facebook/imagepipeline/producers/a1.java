package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ThrottlingProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class a1<T> implements n0<T> {
    private final n0<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2890b;
    private int c;
    private final ConcurrentLinkedQueue<Pair<l<T>, o0>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f2891e;

    /* JADX INFO: compiled from: ThrottlingProducer.java */
    private class b extends p<T, T> {

        /* JADX INFO: compiled from: ThrottlingProducer.java */
        class a implements Runnable {
            final /* synthetic */ Pair a;

            a(Pair pair) {
                this.a = pair;
            }

            @Override // java.lang.Runnable
            public void run() {
                a1 a1Var = a1.this;
                Pair pair = this.a;
                a1Var.f((l) pair.first, (o0) pair.second);
            }
        }

        private void p() {
            Pair pair;
            synchronized (a1.this) {
                pair = (Pair) a1.this.d.poll();
                if (pair == null) {
                    a1.d(a1.this);
                }
            }
            if (pair != null) {
                a1.this.f2891e.execute(new a(pair));
            }
        }

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        protected void f() {
            o().a();
            p();
        }

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        protected void g(Throwable th) {
            o().onFailure(th);
            p();
        }

        @Override // com.facebook.imagepipeline.producers.b
        protected void h(T t2, int i) {
            o().c(t2, i);
            if (com.facebook.imagepipeline.producers.b.d(i)) {
                p();
            }
        }

        private b(l<T> lVar) {
            super(lVar);
        }
    }

    public a1(int i, Executor executor, n0<T> n0Var) {
        this.f2890b = i;
        p1.b.d.c.k.g(executor);
        this.f2891e = executor;
        p1.b.d.c.k.g(n0Var);
        this.a = n0Var;
        this.d = new ConcurrentLinkedQueue<>();
        this.c = 0;
    }

    static /* synthetic */ int d(a1 a1Var) {
        int i = a1Var.c;
        a1Var.c = i - 1;
        return i;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<T> lVar, o0 o0Var) {
        boolean z;
        o0Var.o().e(o0Var, "ThrottlingProducer");
        synchronized (this) {
            z = true;
            if (this.c >= this.f2890b) {
                this.d.add(Pair.create(lVar, o0Var));
            } else {
                this.c++;
                z = false;
            }
        }
        if (z) {
            return;
        }
        f(lVar, o0Var);
    }

    void f(l<T> lVar, o0 o0Var) {
        o0Var.o().j(o0Var, "ThrottlingProducer", null);
        this.a.b(new b(lVar), o0Var);
    }
}
