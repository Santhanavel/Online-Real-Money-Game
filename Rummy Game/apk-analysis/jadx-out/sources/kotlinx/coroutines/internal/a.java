package kotlinx.coroutines.internal;

/* JADX INFO: compiled from: ArrayQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
public class a<T> {
    private Object[] a = new Object[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6006b;
    private int c;

    private final void b() {
        Object[] objArr = this.a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        kotlin.collections.f.f(objArr, objArr2, 0, this.f6006b, 0, 10, null);
        Object[] objArr3 = this.a;
        int length2 = objArr3.length;
        int i = this.f6006b;
        kotlin.collections.f.f(objArr3, objArr2, length2 - i, 0, i, 4, null);
        this.a = objArr2;
        this.f6006b = 0;
        this.c = length;
    }

    public final void a(T t2) {
        Object[] objArr = this.a;
        int i = this.c;
        objArr[i] = t2;
        int length = (objArr.length - 1) & (i + 1);
        this.c = length;
        if (length == this.f6006b) {
            b();
        }
    }

    public final boolean c() {
        return this.f6006b == this.c;
    }

    public final T d() {
        int i = this.f6006b;
        if (i == this.c) {
            return null;
        }
        Object[] objArr = this.a;
        T t2 = (T) objArr[i];
        objArr[i] = null;
        this.f6006b = (i + 1) & (objArr.length - 1);
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
    }
}
