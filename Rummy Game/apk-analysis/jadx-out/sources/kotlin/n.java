package kotlin;

import java.io.Serializable;

/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
final class n<T> implements f<T>, Serializable {
    private kotlin.u.c.a<? extends T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f5837b;
    private final Object c;

    public n(kotlin.u.c.a<? extends T> aVar, Object obj) {
        kotlin.u.d.l.e(aVar, "initializer");
        this.a = aVar;
        this.f5837b = p.a;
        this.c = obj == null ? this : obj;
    }

    public boolean a() {
        return this.f5837b != p.a;
    }

    @Override // kotlin.f
    public T getValue() {
        T tC;
        T t2 = (T) this.f5837b;
        if (t2 != p.a) {
            return t2;
        }
        synchronized (this.c) {
            tC = (T) this.f5837b;
            if (tC == p.a) {
                kotlin.u.c.a<? extends T> aVar = this.a;
                kotlin.u.d.l.c(aVar);
                tC = aVar.c();
                this.f5837b = tC;
                this.a = null;
            }
        }
        return tC;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ n(kotlin.u.c.a aVar, Object obj, int i, kotlin.u.d.g gVar) {
        this(aVar, (i & 2) != 0 ? null : obj);
    }
}
