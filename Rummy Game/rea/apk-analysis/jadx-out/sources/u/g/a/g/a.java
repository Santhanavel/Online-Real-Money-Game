package u.g.a.g;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.IOException;
import java.util.List;
import u.g.a.f;

/* JADX INFO: compiled from: FrameworkSQLiteDatabase.java */
/* JADX INFO: loaded from: classes.dex */
class a implements u.g.a.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f7049b = new String[0];
    private final SQLiteDatabase a;

    /* JADX INFO: renamed from: u.g.a.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FrameworkSQLiteDatabase.java */
    class C0436a implements SQLiteDatabase.CursorFactory {
        final /* synthetic */ u.g.a.e a;

        C0436a(a aVar, u.g.a.e eVar) {
            this.a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.a.b(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* JADX INFO: compiled from: FrameworkSQLiteDatabase.java */
    class b implements SQLiteDatabase.CursorFactory {
        final /* synthetic */ u.g.a.e a;

        b(a aVar, u.g.a.e eVar) {
            this.a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.a.b(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    a(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    @Override // u.g.a.b
    public Cursor M(u.g.a.e eVar, CancellationSignal cancellationSignal) {
        return this.a.rawQueryWithFactory(new b(this, eVar), eVar.a(), f7049b, null, cancellationSignal);
    }

    boolean a(SQLiteDatabase sQLiteDatabase) {
        return this.a == sQLiteDatabase;
    }

    @Override // u.g.a.b
    public Cursor b0(String str) {
        return l0(new u.g.a.a(str));
    }

    @Override // u.g.a.b
    public void beginTransaction() {
        this.a.beginTransaction();
    }

    @Override // u.g.a.b
    public void beginTransactionNonExclusive() {
        this.a.beginTransactionNonExclusive();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // u.g.a.b
    public void endTransaction() {
        this.a.endTransaction();
    }

    @Override // u.g.a.b
    public void execSQL(String str) throws SQLException {
        this.a.execSQL(str);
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

    @Override // u.g.a.b
    public Cursor l0(u.g.a.e eVar) {
        return this.a.rawQueryWithFactory(new C0436a(this, eVar), eVar.a(), f7049b, null);
    }

    @Override // u.g.a.b
    public void setTransactionSuccessful() {
        this.a.setTransactionSuccessful();
    }

    @Override // u.g.a.b
    public f t(String str) {
        return new e(this.a.compileStatement(str));
    }

    @Override // u.g.a.b
    public void execSQL(String str, Object[] objArr) throws SQLException {
        this.a.execSQL(str, objArr);
    }
}
