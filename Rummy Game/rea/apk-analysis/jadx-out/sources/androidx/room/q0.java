package androidx.room;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: QueryInterceptorStatement.java */
/* JADX INFO: loaded from: classes.dex */
final class q0 implements u.g.a.f {
    private final u.g.a.f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RoomDatabase.e f1604b;
    private final String c;
    private final List<Object> d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f1605e;

    q0(u.g.a.f fVar, RoomDatabase.e eVar, String str, Executor executor) {
        this.a = fVar;
        this.f1604b = eVar;
        this.c = str;
        this.f1605e = executor;
    }

    private void c(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= this.d.size()) {
            for (int size = this.d.size(); size <= i2; size++) {
                this.d.add(null);
            }
        }
        this.d.set(i2, obj);
    }

    public /* synthetic */ void a() {
        this.f1604b.a(this.c, this.d);
    }

    public /* synthetic */ void b() {
        this.f1604b.a(this.c, this.d);
    }

    @Override // u.g.a.d
    public void bindBlob(int i, byte[] bArr) {
        c(i, bArr);
        this.a.bindBlob(i, bArr);
    }

    @Override // u.g.a.d
    public void bindDouble(int i, double d) {
        c(i, Double.valueOf(d));
        this.a.bindDouble(i, d);
    }

    @Override // u.g.a.d
    public void bindLong(int i, long j) {
        c(i, Long.valueOf(j));
        this.a.bindLong(i, j);
    }

    @Override // u.g.a.d
    public void bindNull(int i) {
        c(i, this.d.toArray());
        this.a.bindNull(i);
    }

    @Override // u.g.a.d
    public void bindString(int i, String str) {
        c(i, str);
        this.a.bindString(i, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // u.g.a.f
    public long executeInsert() {
        this.f1605e.execute(new Runnable() { // from class: androidx.room.s
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        });
        return this.a.executeInsert();
    }

    @Override // u.g.a.f
    public int executeUpdateDelete() {
        this.f1605e.execute(new Runnable() { // from class: androidx.room.t
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        });
        return this.a.executeUpdateDelete();
    }
}
