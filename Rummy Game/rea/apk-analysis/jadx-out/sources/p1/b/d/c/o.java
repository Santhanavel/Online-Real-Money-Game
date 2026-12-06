package p1.b.d.c;

/* JADX INFO: compiled from: Suppliers.java */
/* JADX INFO: loaded from: classes.dex */
public class o {
    public static final n<Boolean> a = new b();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Suppliers.java */
    static class a<T> implements n<T> {
        final /* synthetic */ Object a;

        a(Object obj) {
            this.a = obj;
        }

        @Override // p1.b.d.c.n
        public T get() {
            return (T) this.a;
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    static class b implements n<Boolean> {
        b() {
        }

        @Override // p1.b.d.c.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.FALSE;
        }
    }

    public static <T> n<T> a(T t2) {
        return new a(t2);
    }
}
