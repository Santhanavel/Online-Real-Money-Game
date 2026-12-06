package p1.b.b.a;

/* JADX INFO: compiled from: DefaultEntryEvictionComparatorSupplier.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements h {

    /* JADX INFO: compiled from: DefaultEntryEvictionComparatorSupplier.java */
    class a implements g {
        a(b bVar) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d.a aVar, d.a aVar2) {
            long jC = aVar.c();
            long jC2 = aVar2.c();
            if (jC < jC2) {
                return -1;
            }
            return jC2 == jC ? 0 : 1;
        }
    }

    @Override // p1.b.b.a.h
    public g get() {
        return new a(this);
    }
}
