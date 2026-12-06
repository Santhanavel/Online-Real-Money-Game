package androidx.room;

/* JADX INFO: compiled from: EntityInsertionAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0<T> extends x0 {
    public g0(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    protected abstract void g(u.g.a.f fVar, T t2);

    public final void h(T t2) {
        u.g.a.f fVarA = a();
        try {
            g(fVarA, t2);
            fVarA.executeInsert();
        } finally {
            f(fVarA);
        }
    }
}
