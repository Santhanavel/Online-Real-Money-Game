package androidx.work.impl.n;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.g0;
import androidx.room.u0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WorkNameDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class l implements k {
    private final RoomDatabase a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0<j> f1827b;

    /* JADX INFO: compiled from: WorkNameDao_Impl.java */
    class a extends g0<j> {
        a(l lVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // androidx.room.g0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(u.g.a.f fVar, j jVar) {
            String str = jVar.a;
            if (str == null) {
                fVar.bindNull(1);
            } else {
                fVar.bindString(1, str);
            }
            String str2 = jVar.f1826b;
            if (str2 == null) {
                fVar.bindNull(2);
            } else {
                fVar.bindString(2, str2);
            }
        }
    }

    public l(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f1827b = new a(this, roomDatabase);
    }

    @Override // androidx.work.impl.n.k
    public void a(j jVar) {
        this.a.b();
        this.a.c();
        try {
            this.f1827b.h(jVar);
            this.a.y();
        } finally {
            this.a.g();
        }
    }

    @Override // androidx.work.impl.n.k
    public List<String> b(String str) {
        u0 u0VarC = u0.c("SELECT name FROM workname WHERE work_spec_id=?", 1);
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
}
