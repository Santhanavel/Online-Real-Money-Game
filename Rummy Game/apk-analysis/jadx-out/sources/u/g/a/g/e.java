package u.g.a.g;

import android.database.sqlite.SQLiteStatement;
import u.g.a.f;

/* JADX INFO: compiled from: FrameworkSQLiteStatement.java */
/* JADX INFO: loaded from: classes.dex */
class e extends d implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteStatement f7054b;

    e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f7054b = sQLiteStatement;
    }

    @Override // u.g.a.f
    public long executeInsert() {
        return this.f7054b.executeInsert();
    }

    @Override // u.g.a.f
    public int executeUpdateDelete() {
        return this.f7054b.executeUpdateDelete();
    }
}
