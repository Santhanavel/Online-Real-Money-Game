package androidx.room;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: QueryInterceptorOpenHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class n0 implements u.g.a.c, e0 {
    private final u.g.a.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RoomDatabase.e f1602b;
    private final Executor c;

    n0(u.g.a.c cVar, RoomDatabase.e eVar, Executor executor) {
        this.a = cVar;
        this.f1602b = eVar;
        this.c = executor;
    }

    @Override // u.g.a.c
    public u.g.a.b V() {
        return new m0(this.a.V(), this.f1602b, this.c);
    }

    @Override // u.g.a.c
    public u.g.a.b Z() {
        return new m0(this.a.Z(), this.f1602b, this.c);
    }

    @Override // androidx.room.e0
    public u.g.a.c a() {
        return this.a;
    }

    @Override // u.g.a.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // u.g.a.c
    public String getDatabaseName() {
        return this.a.getDatabaseName();
    }

    @Override // u.g.a.c
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.a.setWriteAheadLoggingEnabled(z);
    }
}
