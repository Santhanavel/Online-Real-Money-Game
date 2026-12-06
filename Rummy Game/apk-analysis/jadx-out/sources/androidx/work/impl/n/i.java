package androidx.work.impl.n;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.g0;
import androidx.room.u0;
import androidx.room.x0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements h {
    private final RoomDatabase a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0<g> f1825b;
    private final x0 c;

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    class a extends g0<g> {
        a(i iVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // androidx.room.g0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(u.g.a.f fVar, g gVar) {
            String str = gVar.a;
            if (str == null) {
                fVar.bindNull(1);
            } else {
                fVar.bindString(1, str);
            }
            fVar.bindLong(2, gVar.f1824b);
        }
    }

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    class b extends x0 {
        b(i iVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public i(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f1825b = new a(this, roomDatabase);
        this.c = new b(this, roomDatabase);
    }

    @Override // androidx.work.impl.n.h
    public List<String> a() {
        u0 u0VarC = u0.c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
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

    @Override // androidx.work.impl.n.h
    public void b(g gVar) {
        this.a.b();
        this.a.c();
        try {
            this.f1825b.h(gVar);
            this.a.y();
        } finally {
            this.a.g();
        }
    }

    @Override // androidx.work.impl.n.h
    public g c(String str) {
        u0 u0VarC = u0.c("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            u0VarC.bindNull(1);
        } else {
            u0VarC.bindString(1, str);
        }
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            return cursorC.moveToFirst() ? new g(cursorC.getString(androidx.room.b1.b.e(cursorC, "work_spec_id")), cursorC.getInt(androidx.room.b1.b.e(cursorC, "system_id"))) : null;
        } finally {
            cursorC.close();
            u0VarC.l();
        }
    }

    @Override // androidx.work.impl.n.h
    public void d(String str) {
        this.a.b();
        u.g.a.f fVarA = this.c.a();
        if (str == null) {
            fVarA.bindNull(1);
        } else {
            fVarA.bindString(1, str);
        }
        this.a.c();
        try {
            fVarA.executeUpdateDelete();
            this.a.y();
        } finally {
            this.a.g();
            this.c.f(fVarA);
        }
    }
}
