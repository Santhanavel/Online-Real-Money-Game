package androidx.room;

/* JADX INFO: compiled from: EntityDeletionOrUpdateAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0<T> extends x0 {
    public f0(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    protected abstract void g(u.g.a.f fVar, T t2);

    public final int h(T t2) {
        u.g.a.f fVarA = a();
        try {
            g(fVarA, t2);
            return fVarA.executeUpdateDelete();
        } finally {
            f(fVarA);
        }
    }
}
