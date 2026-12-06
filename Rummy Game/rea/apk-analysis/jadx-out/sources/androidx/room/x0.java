package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SharedSQLiteStatement.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0 {
    private final AtomicBoolean a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RoomDatabase f1614b;
    private volatile u.g.a.f c;

    public x0(RoomDatabase roomDatabase) {
        this.f1614b = roomDatabase;
    }

    private u.g.a.f c() {
        return this.f1614b.d(d());
    }

    private u.g.a.f e(boolean z) {
        if (!z) {
            return c();
        }
        if (this.c == null) {
            this.c = c();
        }
        return this.c;
    }

    public u.g.a.f a() {
        b();
        return e(this.a.compareAndSet(false, true));
    }

    protected void b() {
        this.f1614b.a();
    }

    protected abstract String d();

    public void f(u.g.a.f fVar) {
        if (fVar == this.c) {
            this.a.set(false);
        }
    }
}
