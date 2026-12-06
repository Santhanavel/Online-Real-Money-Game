package androidx.core.util;

/* JADX INFO: compiled from: Pools.java */
/* JADX INFO: loaded from: classes.dex */
public class f<T> extends Pools$SimplePool<T> {
    private final Object c;

    public f(int i) {
        super(i);
        this.c = new Object();
    }

    @Override // androidx.core.util.Pools$SimplePool, androidx.core.util.e
    public boolean a(T t2) {
        boolean zA;
        synchronized (this.c) {
            zA = super.a(t2);
        }
        return zA;
    }

    @Override // androidx.core.util.Pools$SimplePool, androidx.core.util.e
    public T b() {
        T t2;
        synchronized (this.c) {
            t2 = (T) super.b();
        }
        return t2;
    }
}
