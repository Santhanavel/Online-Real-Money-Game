package androidx.work.impl.n;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.g0;
import androidx.room.u0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WorkTagDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class u implements t {
    private final RoomDatabase a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0<s> f1836b;

    /* JADX INFO: compiled from: WorkTagDao_Impl.java */
    class a extends g0<s> {
        a(u uVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // androidx.room.g0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(u.g.a.f fVar, s sVar) {
            String str = sVar.a;
            if (str == null) {
                fVar.bindNull(1);
            } else {
                fVar.bindString(1, str);
            }
            String str2 = sVar.f1835b;
            if (str2 == null) {
                fVar.bindNull(2);
            } else {
                fVar.bindString(2, str2);
            }
        }
    }

    public u(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f1836b = new a(this, roomDatabase);
    }

    @Override // androidx.work.impl.n.t
    public void a(s sVar) {
        this.a.b();
        this.a.c();
        try {
            this.f1836b.h(sVar);
            this.a.y();
        } finally {
            this.a.g();
        }
    }

    @Override // androidx.work.impl.n.t
    public List<String> b(String str) {
        u0 u0VarC = u0.c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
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
