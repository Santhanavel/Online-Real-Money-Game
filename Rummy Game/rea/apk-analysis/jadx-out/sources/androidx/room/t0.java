package androidx.room;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: RoomOpenHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class t0 extends u.g.a.c.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d0 f1606b;
    private final a c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f1607e;

    /* JADX INFO: compiled from: RoomOpenHelper.java */
    public static abstract class a {
        public final int a;

        public a(int i) {
            this.a = i;
        }

        protected abstract void a(u.g.a.b bVar);

        protected abstract void b(u.g.a.b bVar);

        protected abstract void c(u.g.a.b bVar);

        protected abstract void d(u.g.a.b bVar);

        protected abstract void e(u.g.a.b bVar);

        protected abstract void f(u.g.a.b bVar);

        protected abstract b g(u.g.a.b bVar);
    }

    /* JADX INFO: compiled from: RoomOpenHelper.java */
    public static class b {
        public final boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1608b;

        public b(boolean z, String str) {
            this.a = z;
            this.f1608b = str;
        }
    }

    public t0(d0 d0Var, a aVar, String str, String str2) {
        super(aVar.a);
        this.f1606b = d0Var;
        this.c = aVar;
        this.d = str;
        this.f1607e = str2;
    }

    private void h(u.g.a.b bVar) {
        if (!k(bVar)) {
            b bVarG = this.c.g(bVar);
            if (bVarG.a) {
                this.c.e(bVar);
                l(bVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarG.f1608b);
            }
        }
        Cursor cursorL0 = bVar.l0(new u.g.a.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorL0.moveToFirst() ? cursorL0.getString(0) : null;
            cursorL0.close();
            if (!this.d.equals(string) && !this.f1607e.equals(string)) {
                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
            }
        } catch (Throwable th) {
            cursorL0.close();
            throw th;
        }
    }

    private void i(u.g.a.b bVar) {
        bVar.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private static boolean j(u.g.a.b bVar) {
        Cursor cursorB0 = bVar.b0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (cursorB0.moveToFirst() && cursorB0.getInt(0) == 0) {
                z = true;
            }
            return z;
        } finally {
            cursorB0.close();
        }
    }

    private static boolean k(u.g.a.b bVar) {
        Cursor cursorB0 = bVar.b0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (cursorB0.moveToFirst() && cursorB0.getInt(0) != 0) {
                z = true;
            }
            return z;
        } finally {
            cursorB0.close();
        }
    }

    private void l(u.g.a.b bVar) {
        i(bVar);
        bVar.execSQL(s0.a(this.d));
    }

    @Override // u.g.a.c.a
    public void b(u.g.a.b bVar) {
        super.b(bVar);
    }

    @Override // u.g.a.c.a
    public void d(u.g.a.b bVar) {
        boolean zJ = j(bVar);
        this.c.a(bVar);
        if (!zJ) {
            b bVarG = this.c.g(bVar);
            if (!bVarG.a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarG.f1608b);
            }
        }
        l(bVar);
        this.c.c(bVar);
    }

    @Override // u.g.a.c.a
    public void e(u.g.a.b bVar, int i, int i2) {
        g(bVar, i, i2);
    }

    @Override // u.g.a.c.a
    public void f(u.g.a.b bVar) {
        super.f(bVar);
        h(bVar);
        this.c.d(bVar);
        this.f1606b = null;
    }

    @Override // u.g.a.c.a
    public void g(u.g.a.b bVar, int i, int i2) {
        boolean z;
        List<androidx.room.a1.a> listC;
        d0 d0Var = this.f1606b;
        if (d0Var == null || (listC = d0Var.d.c(i, i2)) == null) {
            z = false;
        } else {
            this.c.f(bVar);
            Iterator<androidx.room.a1.a> it = listC.iterator();
            while (it.hasNext()) {
                it.next().a(bVar);
            }
            b bVarG = this.c.g(bVar);
            if (!bVarG.a) {
                throw new IllegalStateException("Migration didn't properly handle: " + bVarG.f1608b);
            }
            this.c.e(bVar);
            l(bVar);
            z = true;
        }
        if (z) {
            return;
        }
        d0 d0Var2 = this.f1606b;
        if (d0Var2 != null && !d0Var2.a(i, i2)) {
            this.c.b(bVar);
            this.c.a(bVar);
            return;
        }
        throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }
}
