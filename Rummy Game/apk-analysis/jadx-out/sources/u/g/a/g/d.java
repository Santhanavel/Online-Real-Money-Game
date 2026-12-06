package u.g.a.g;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: FrameworkSQLiteProgram.java */
/* JADX INFO: loaded from: classes.dex */
class d implements u.g.a.d {
    private final SQLiteProgram a;

    d(SQLiteProgram sQLiteProgram) {
        this.a = sQLiteProgram;
    }

    @Override // u.g.a.d
    public void bindBlob(int i, byte[] bArr) {
        this.a.bindBlob(i, bArr);
    }

    @Override // u.g.a.d
    public void bindDouble(int i, double d) {
        this.a.bindDouble(i, d);
    }

    @Override // u.g.a.d
    public void bindLong(int i, long j) {
        this.a.bindLong(i, j);
    }

    @Override // u.g.a.d
    public void bindNull(int i) {
        this.a.bindNull(i);
    }

    @Override // u.g.a.d
    public void bindString(int i, String str) {
        this.a.bindString(i, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }
}
