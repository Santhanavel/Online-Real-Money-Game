package androidx.core.util;

/* JADX INFO: loaded from: classes.dex */
public class Pools$SimplePool<T> implements e<T> {
    private final Object[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1254b;

    public Pools$SimplePool(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.a = new Object[i];
    }

    private boolean c(T t2) {
        for (int i = 0; i < this.f1254b; i++) {
            if (this.a[i] == t2) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.util.e
    public boolean a(T t2) {
        if (c(t2)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i = this.f1254b;
        Object[] objArr = this.a;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t2;
        this.f1254b = i + 1;
        return true;
    }

    @Override // androidx.core.util.e
    public T b() {
        int i = this.f1254b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.a;
        T t2 = (T) objArr[i2];
        objArr[i2] = null;
        this.f1254b = i - 1;
        return t2;
    }
}
