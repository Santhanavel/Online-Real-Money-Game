package c2$b.a.a.a.a.a;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.f0;
import androidx.room.g0;
import androidx.room.u0;
import androidx.room.x0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements p {
    public final RoomDatabase a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0<r> f1934b;
    public final f0<r> c;
    public final x0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x0 f1935e;

    public class a extends g0<r> {
        public a(q qVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "INSERT OR REPLACE INTO `work_data` (`id`,`notification`,`trigger`,`with_alarm_manager`) VALUES (?,?,?,?)";
        }

        @Override // androidx.room.g0
        public void g(u.g.a.f fVar, r rVar) {
            r rVar2 = rVar;
            String str = rVar2.a;
            if (str == null) {
                fVar.bindNull(1);
            } else {
                fVar.bindString(1, str);
            }
            byte[] bArr = rVar2.f1936b;
            if (bArr == null) {
                fVar.bindNull(2);
            } else {
                fVar.bindBlob(2, bArr);
            }
            byte[] bArr2 = rVar2.c;
            if (bArr2 == null) {
                fVar.bindNull(3);
            } else {
                fVar.bindBlob(3, bArr2);
            }
            Boolean bool = rVar2.d;
            Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                fVar.bindNull(4);
            } else {
                fVar.bindLong(4, numValueOf.intValue());
            }
        }
    }

    public class b extends f0<r> {
        public b(q qVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "UPDATE OR REPLACE `work_data` SET `id` = ?,`notification` = ?,`trigger` = ?,`with_alarm_manager` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.f0
        public void g(u.g.a.f fVar, r rVar) {
            r rVar2 = rVar;
            String str = rVar2.a;
            if (str == null) {
                fVar.bindNull(1);
            } else {
                fVar.bindString(1, str);
            }
            byte[] bArr = rVar2.f1936b;
            if (bArr == null) {
                fVar.bindNull(2);
            } else {
                fVar.bindBlob(2, bArr);
            }
            byte[] bArr2 = rVar2.c;
            if (bArr2 == null) {
                fVar.bindNull(3);
            } else {
                fVar.bindBlob(3, bArr2);
            }
            Boolean bool = rVar2.d;
            Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                fVar.bindNull(4);
            } else {
                fVar.bindLong(4, numValueOf.intValue());
            }
            String str2 = rVar2.a;
            if (str2 == null) {
                fVar.bindNull(5);
            } else {
                fVar.bindString(5, str2);
            }
        }
    }

    public class c extends x0 {
        public c(q qVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "DELETE FROM work_data";
        }
    }

    public class d extends x0 {
        public d(q qVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "DELETE FROM work_data WHERE id = ?";
        }
    }

    public q(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f1934b = new a(this, roomDatabase);
        this.c = new b(this, roomDatabase);
        this.d = new c(this, roomDatabase);
        this.f1935e = new d(this, roomDatabase);
    }

    @Override // c2$b.a.a.a.a.a.p
    public void a(String str) {
        this.a.b();
        u.g.a.f fVarA = this.f1935e.a();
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
            this.f1935e.f(fVarA);
        }
    }

    @Override // c2$b.a.a.a.a.a.p
    public void b() {
        this.a.b();
        u.g.a.f fVarA = this.d.a();
        this.a.c();
        try {
            fVarA.executeUpdateDelete();
            this.a.y();
        } finally {
            this.a.g();
            this.d.f(fVarA);
        }
    }

    @Override // c2$b.a.a.a.a.a.p
    public List<r> c(Boolean bool) {
        Boolean boolValueOf;
        u0 u0VarC = u0.c("SELECT * FROM work_data WHERE with_alarm_manager = ?", 1);
        Integer numValueOf = bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0);
        if (numValueOf == null) {
            u0VarC.bindNull(1);
        } else {
            u0VarC.bindLong(1, numValueOf.intValue());
        }
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            int iE = androidx.room.b1.b.e(cursorC, "id");
            int iE2 = androidx.room.b1.b.e(cursorC, "notification");
            int iE3 = androidx.room.b1.b.e(cursorC, "trigger");
            int iE4 = androidx.room.b1.b.e(cursorC, "with_alarm_manager");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                String string = cursorC.isNull(iE) ? null : cursorC.getString(iE);
                byte[] blob = cursorC.isNull(iE2) ? null : cursorC.getBlob(iE2);
                byte[] blob2 = cursorC.isNull(iE3) ? null : cursorC.getBlob(iE3);
                Integer numValueOf2 = cursorC.isNull(iE4) ? null : Integer.valueOf(cursorC.getInt(iE4));
                if (numValueOf2 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                arrayList.add(new r(string, blob, blob2, boolValueOf));
            }
            return arrayList;
        } finally {
            cursorC.close();
            u0VarC.l();
        }
    }

    @Override // c2$b.a.a.a.a.a.p
    public void d(r rVar) {
        this.a.b();
        this.a.c();
        try {
            this.f1934b.h(rVar);
            this.a.y();
        } finally {
            this.a.g();
        }
    }

    @Override // c2$b.a.a.a.a.a.p
    public void e(r rVar) {
        this.a.b();
        this.a.c();
        try {
            this.c.h(rVar);
            this.a.y();
        } finally {
            this.a.g();
        }
    }

    @Override // c2$b.a.a.a.a.a.p
    public r b(String str) {
        boolean z = true;
        u0 u0VarC = u0.c("SELECT * from work_data WHERE id = ?", 1);
        if (str == null) {
            u0VarC.bindNull(1);
        } else {
            u0VarC.bindString(1, str);
        }
        this.a.b();
        r rVar = null;
        Boolean boolValueOf = null;
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            int iE = androidx.room.b1.b.e(cursorC, "id");
            int iE2 = androidx.room.b1.b.e(cursorC, "notification");
            int iE3 = androidx.room.b1.b.e(cursorC, "trigger");
            int iE4 = androidx.room.b1.b.e(cursorC, "with_alarm_manager");
            if (cursorC.moveToFirst()) {
                String string = cursorC.isNull(iE) ? null : cursorC.getString(iE);
                byte[] blob = cursorC.isNull(iE2) ? null : cursorC.getBlob(iE2);
                byte[] blob2 = cursorC.isNull(iE3) ? null : cursorC.getBlob(iE3);
                Integer numValueOf = cursorC.isNull(iE4) ? null : Integer.valueOf(cursorC.getInt(iE4));
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                rVar = new r(string, blob, blob2, boolValueOf);
            }
            return rVar;
        } finally {
            cursorC.close();
            u0VarC.l();
        }
    }

    @Override // c2$b.a.a.a.a.a.p
    public List<r> a() {
        Boolean boolValueOf;
        u0 u0VarC = u0.c("SELECT * FROM work_data", 0);
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            int iE = androidx.room.b1.b.e(cursorC, "id");
            int iE2 = androidx.room.b1.b.e(cursorC, "notification");
            int iE3 = androidx.room.b1.b.e(cursorC, "trigger");
            int iE4 = androidx.room.b1.b.e(cursorC, "with_alarm_manager");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                String string = cursorC.isNull(iE) ? null : cursorC.getString(iE);
                byte[] blob = cursorC.isNull(iE2) ? null : cursorC.getBlob(iE2);
                byte[] blob2 = cursorC.isNull(iE3) ? null : cursorC.getBlob(iE3);
                Integer numValueOf = cursorC.isNull(iE4) ? null : Integer.valueOf(cursorC.getInt(iE4));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                arrayList.add(new r(string, blob, blob2, boolValueOf));
            }
            return arrayList;
        } finally {
            cursorC.close();
            u0VarC.l();
        }
    }

    @Override // c2$b.a.a.a.a.a.p
    public void a(List<String> list) {
        this.a.b();
        StringBuilder sbB = androidx.room.b1.f.b();
        sbB.append("DELETE FROM work_data WHERE id in (");
        androidx.room.b1.f.a(sbB, list.size());
        sbB.append(")");
        u.g.a.f fVarD = this.a.d(sbB.toString());
        int i = 1;
        for (String str : list) {
            if (str == null) {
                fVarD.bindNull(i);
            } else {
                fVarD.bindString(i, str);
            }
            i++;
        }
        this.a.c();
        try {
            fVarD.executeUpdateDelete();
            this.a.y();
        } finally {
            this.a.g();
        }
    }
}
