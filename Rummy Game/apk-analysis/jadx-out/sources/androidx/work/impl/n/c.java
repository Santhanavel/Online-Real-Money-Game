package androidx.work.impl.n;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.g0;
import androidx.room.u0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DependencyDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {
    private final RoomDatabase a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0<androidx.work.impl.n.a> f1821b;

    /* JADX INFO: compiled from: DependencyDao_Impl.java */
    class a extends g0<androidx.work.impl.n.a> {
        a(c cVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // androidx.room.g0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(u.g.a.f fVar, androidx.work.impl.n.a aVar) {
            String str = aVar.a;
            if (str == null) {
                fVar.bindNull(1);
            } else {
                fVar.bindString(1, str);
            }
            String str2 = aVar.f1820b;
            if (str2 == null) {
                fVar.bindNull(2);
            } else {
                fVar.bindString(2, str2);
            }
        }
    }

    public c(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f1821b = new a(this, roomDatabase);
    }

    @Override // androidx.work.impl.n.b
    public void a(androidx.work.impl.n.a aVar) {
        this.a.b();
        this.a.c();
        try {
            this.f1821b.h(aVar);
            this.a.y();
        } finally {
            this.a.g();
        }
    }

    @Override // androidx.work.impl.n.b
    public List<String> b(String str) {
        u0 u0VarC = u0.c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            u0VarC.bindNull(1);
        } else {
            u0VarC.bindString(1, str);
        }
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                arrayList.add(cursorC.getString(0));
            }
            cursorC.close();
            u0VarC.l();
            return arrayList;
        } catch (Throwable th) {
            cursorC.close();
            u0VarC.l();
            throw th;
        }
    }

    @Override // androidx.work.impl.n.b
    public boolean c(String str) {
        u0 u0VarC = u0.c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            u0VarC.bindNull(1);
        } else {
            u0VarC.bindString(1, str);
        }
        this.a.b();
        boolean z = false;
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            if (cursorC.moveToFirst()) {
                z = cursorC.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorC.close();
            u0VarC.l();
        }
    }

    @Override // androidx.work.impl.n.b
    public boolean d(String str) {
        u0 u0VarC = u0.c("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            u0VarC.bindNull(1);
        } else {
            u0VarC.bindString(1, str);
        }
        this.a.b();
        boolean z = false;
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            if (cursorC.moveToFirst()) {
                z = cursorC.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorC.close();
            u0VarC.l();
        }
    }
}
