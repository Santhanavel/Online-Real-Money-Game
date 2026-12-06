package androidx.room;

import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: QueryInterceptorDatabase.java */
/* JADX INFO: loaded from: classes.dex */
final class m0 implements u.g.a.b {
    private final u.g.a.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RoomDatabase.e f1600b;
    private final Executor c;

    m0(u.g.a.b bVar, RoomDatabase.e eVar, Executor executor) {
        this.a = bVar;
        this.f1600b = eVar;
        this.c = executor;
    }

    @Override // u.g.a.b
    public Cursor M(final u.g.a.e eVar, CancellationSignal cancellationSignal) {
        final p0 p0Var = new p0();
        eVar.b(p0Var);
        this.c.execute(new Runnable() { // from class: androidx.room.j
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p(eVar, p0Var);
            }
        });
        return this.a.l0(eVar);
    }

    public /* synthetic */ void a() {
        this.f1600b.a("BEGIN EXCLUSIVE TRANSACTION", Collections.emptyList());
    }

    public /* synthetic */ void b() {
        this.f1600b.a("BEGIN DEFERRED TRANSACTION", Collections.emptyList());
    }

    @Override // u.g.a.b
    public Cursor b0(final String str) {
        this.c.execute(new Runnable() { // from class: androidx.room.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.l(str);
            }
        });
        return this.a.b0(str);
    }

    @Override // u.g.a.b
    public void beginTransaction() {
        this.c.execute(new Runnable() { // from class: androidx.room.q
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        });
        this.a.beginTransaction();
    }

    @Override // u.g.a.b
    public void beginTransactionNonExclusive() {
        this.c.execute(new Runnable() { // from class: androidx.room.p
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        });
        this.a.beginTransactionNonExclusive();
    }

    public /* synthetic */ void c() {
        this.f1600b.a("END TRANSACTION", Collections.emptyList());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // u.g.a.b
    public void endTransaction() {
        this.c.execute(new Runnable() { // from class: androidx.room.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        });
        this.a.endTransaction();
    }

    @Override // u.g.a.b
    public void execSQL(final String str) throws SQLException {
        this.c.execute(new Runnable() { // from class: androidx.room.l
            @Override // java.lang.Runnable
            public final void run() {
                this.a.f(str);
            }
        });
        this.a.execSQL(str);
    }

    public /* synthetic */ void f(String str) {
        this.f1600b.a(str, new ArrayList(0));
    }

    public /* synthetic */ void g(String str, List list) {
        this.f1600b.a(str, list);
    }

    @Override // u.g.a.b
    public List<Pair<String, String>> getAttachedDbs() {
        return this.a.getAttachedDbs();
    }

    @Override // u.g.a.b
    public String getPath() {
        return this.a.getPath();
    }

    @Override // u.g.a.b
    public boolean inTransaction() {
        return this.a.inTransaction();
    }

    @Override // u.g.a.b
    public boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // u.g.a.b
    public boolean isWriteAheadLoggingEnabled() {
        return this.a.isWriteAheadLoggingEnabled();
    }

    public /* synthetic */ void l(String str) {
        this.f1600b.a(str, Collections.emptyList());
    }

    @Override // u.g.a.b
    public Cursor l0(final u.g.a.e eVar) {
        final p0 p0Var = new p0();
        eVar.b(p0Var);
        this.c.execute(new Runnable() { // from class: androidx.room.m
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m(eVar, p0Var);
            }
        });
        return this.a.l0(eVar);
    }

    public /* synthetic */ void m(u.g.a.e eVar, p0 p0Var) {
        this.f1600b.a(eVar.a(), p0Var.a());
    }

    public /* synthetic */ void p(u.g.a.e eVar, p0 p0Var) {
        this.f1600b.a(eVar.a(), p0Var.a());
    }

    public /* synthetic */ void s() {
        this.f1600b.a("TRANSACTION SUCCESSFUL", Collections.emptyList());
    }

    @Override // u.g.a.b
    public void setTransactionSuccessful() {
        this.c.execute(new Runnable() { // from class: androidx.room.r
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s();
            }
        });
        this.a.setTransactionSuccessful();
    }

    @Override // u.g.a.b
    public u.g.a.f t(String str) {
        return new q0(this.a.t(str), this.f1600b, str, this.c);
    }

    @Override // u.g.a.b
    public void execSQL(final String str, Object[] objArr) throws SQLException {
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(objArr));
        this.c.execute(new Runnable() { // from class: androidx.room.n
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g(str, arrayList);
            }
        });
        this.a.execSQL(str, arrayList.toArray());
    }
}
