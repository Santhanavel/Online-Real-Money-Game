package u.g.a.g;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import java.io.File;

/* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.java */
/* JADX INFO: loaded from: classes.dex */
class b implements u.g.a.c {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7050b;
    private final u.g.a.c.a c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f7051e = new Object();
    private a f;
    private boolean g;

    /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.java */
    static class a extends SQLiteOpenHelper {
        final u.g.a.g.a[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final u.g.a.c.a f7052b;
        private boolean c;

        /* JADX INFO: renamed from: u.g.a.g.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.java */
        class C0437a implements DatabaseErrorHandler {
            final /* synthetic */ u.g.a.c.a a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ u.g.a.g.a[] f7053b;

            C0437a(u.g.a.c.a aVar, u.g.a.g.a[] aVarArr) {
                this.a = aVar;
                this.f7053b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                this.a.c(a.c(this.f7053b, sQLiteDatabase));
            }
        }

        a(Context context, String str, u.g.a.g.a[] aVarArr, u.g.a.c.a aVar) {
            super(context, str, null, aVar.a, new C0437a(aVar, aVarArr));
            this.f7052b = aVar;
            this.a = aVarArr;
        }

        static u.g.a.g.a c(u.g.a.g.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            u.g.a.g.a aVar = aVarArr[0];
            if (aVar == null || !aVar.a(sQLiteDatabase)) {
                aVarArr[0] = new u.g.a.g.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }

        synchronized u.g.a.b a() {
            this.c = false;
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            if (!this.c) {
                return b(readableDatabase);
            }
            close();
            return a();
        }

        u.g.a.g.a b(SQLiteDatabase sQLiteDatabase) {
            return c(this.a, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.a[0] = null;
        }

        synchronized u.g.a.b f() {
            this.c = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (!this.c) {
                return b(writableDatabase);
            }
            close();
            return f();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f7052b.b(b(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f7052b.d(b(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.c = true;
            this.f7052b.e(b(sQLiteDatabase), i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.c) {
                return;
            }
            this.f7052b.f(b(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            this.c = true;
            this.f7052b.g(b(sQLiteDatabase), i, i2);
        }
    }

    b(Context context, String str, u.g.a.c.a aVar, boolean z) {
        this.a = context;
        this.f7050b = str;
        this.c = aVar;
        this.d = z;
    }

    private a a() {
        a aVar;
        synchronized (this.f7051e) {
            if (this.f == null) {
                u.g.a.g.a[] aVarArr = new u.g.a.g.a[1];
                if (Build.VERSION.SDK_INT < 23 || this.f7050b == null || !this.d) {
                    this.f = new a(this.a, this.f7050b, aVarArr, this.c);
                } else {
                    this.f = new a(this.a, new File(this.a.getNoBackupFilesDir(), this.f7050b).getAbsolutePath(), aVarArr, this.c);
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    this.f.setWriteAheadLoggingEnabled(this.g);
                }
            }
            aVar = this.f;
        }
        return aVar;
    }

    @Override // u.g.a.c
    public u.g.a.b V() {
        return a().a();
    }

    @Override // u.g.a.c
    public u.g.a.b Z() {
        return a().f();
    }

    @Override // u.g.a.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // u.g.a.c
    public String getDatabaseName() {
        return this.f7050b;
    }

    @Override // u.g.a.c
    public void setWriteAheadLoggingEnabled(boolean z) {
        synchronized (this.f7051e) {
            if (this.f != null) {
                this.f.setWriteAheadLoggingEnabled(z);
            }
            this.g = z;
        }
    }
}
