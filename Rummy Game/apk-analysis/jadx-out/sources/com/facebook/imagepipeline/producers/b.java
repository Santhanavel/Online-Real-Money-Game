package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: BaseConsumer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements l<T> {
    private boolean a = false;

    public static boolean d(int i) {
        return (i & 1) == 1;
    }

    public static boolean e(int i) {
        return !d(i);
    }

    public static int k(boolean z) {
        return z ? 1 : 0;
    }

    public static boolean l(int i, int i2) {
        return (i & i2) != 0;
    }

    public static boolean m(int i, int i2) {
        return (i & i2) == i2;
    }

    public static int n(int i, int i2) {
        return i & (~i2);
    }

    @Override // com.facebook.imagepipeline.producers.l
    public synchronized void a() {
        if (this.a) {
            return;
        }
        this.a = true;
        try {
            f();
        } catch (Exception e2) {
            j(e2);
        }
    }

    @Override // com.facebook.imagepipeline.producers.l
    public synchronized void b(float f) {
        if (this.a) {
            return;
        }
        try {
            i(f);
        } catch (Exception e2) {
            j(e2);
        }
    }

    @Override // com.facebook.imagepipeline.producers.l
    public synchronized void c(T t2, int i) {
        if (this.a) {
            return;
        }
        this.a = d(i);
        try {
            h(t2, i);
        } catch (Exception e2) {
            j(e2);
        }
    }

    protected abstract void f();

    protected abstract void g(Throwable th);

    protected abstract void h(T t2, int i);

    protected abstract void i(float f);

    protected void j(Exception exc) {
        p1.b.d.d.a.J(getClass(), "unhandled exception", exc);
    }

    @Override // com.facebook.imagepipeline.producers.l
    public synchronized void onFailure(Throwable th) {
        if (this.a) {
            return;
        }
        this.a = true;
        try {
            g(th);
        } catch (Exception e2) {
            j(e2);
        }
    }
}
