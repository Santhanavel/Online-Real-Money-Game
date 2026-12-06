package androidx.work.impl.n;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.g0;
import androidx.room.u0;
import androidx.room.x0;
import androidx.work.WorkInfo$State;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WorkSpecDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class r implements q {
    private final RoomDatabase a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0<p> f1833b;
    private final x0 c;
    private final x0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x0 f1834e;
    private final x0 f;
    private final x0 g;
    private final x0 h;
    private final x0 i;
    private final x0 j;

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class a extends g0<p> {
        a(r rVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.g0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(u.g.a.f fVar, p pVar) throws Throwable {
            String str = pVar.a;
            if (str == null) {
                fVar.bindNull(1);
            } else {
                fVar.bindString(1, str);
            }
            fVar.bindLong(2, v.j(pVar.f1830b));
            String str2 = pVar.c;
            if (str2 == null) {
                fVar.bindNull(3);
            } else {
                fVar.bindString(3, str2);
            }
            String str3 = pVar.d;
            if (str3 == null) {
                fVar.bindNull(4);
            } else {
                fVar.bindString(4, str3);
            }
            byte[] bArrO = androidx.work.d.o(pVar.f1831e);
            if (bArrO == null) {
                fVar.bindNull(5);
            } else {
                fVar.bindBlob(5, bArrO);
            }
            byte[] bArrO2 = androidx.work.d.o(pVar.f);
            if (bArrO2 == null) {
                fVar.bindNull(6);
            } else {
                fVar.bindBlob(6, bArrO2);
            }
            fVar.bindLong(7, pVar.g);
            fVar.bindLong(8, pVar.h);
            fVar.bindLong(9, pVar.i);
            fVar.bindLong(10, pVar.k);
            fVar.bindLong(11, v.a(pVar.l));
            fVar.bindLong(12, pVar.m);
            fVar.bindLong(13, pVar.n);
            fVar.bindLong(14, pVar.o);
            fVar.bindLong(15, pVar.p);
            fVar.bindLong(16, pVar.q ? 1L : 0L);
            fVar.bindLong(17, v.i(pVar.r));
            androidx.work.b bVar = pVar.j;
            if (bVar == null) {
                fVar.bindNull(18);
                fVar.bindNull(19);
                fVar.bindNull(20);
                fVar.bindNull(21);
                fVar.bindNull(22);
                fVar.bindNull(23);
                fVar.bindNull(24);
                fVar.bindNull(25);
                return;
            }
            fVar.bindLong(18, v.h(bVar.b()));
            fVar.bindLong(19, bVar.g() ? 1L : 0L);
            fVar.bindLong(20, bVar.h() ? 1L : 0L);
            fVar.bindLong(21, bVar.f() ? 1L : 0L);
            fVar.bindLong(22, bVar.i() ? 1L : 0L);
            fVar.bindLong(23, bVar.c());
            fVar.bindLong(24, bVar.d());
            byte[] bArrC = v.c(bVar.a());
            if (bArrC == null) {
                fVar.bindNull(25);
            } else {
                fVar.bindBlob(25, bArrC);
            }
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class b extends x0 {
        b(r rVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class c extends x0 {
        c(r rVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class d extends x0 {
        d(r rVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class e extends x0 {
        e(r rVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class f extends x0 {
        f(r rVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class g extends x0 {
        g(r rVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class h extends x0 {
        h(r rVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* JADX INFO: compiled from: WorkSpecDao_Impl.java */
    class i extends x0 {
        i(r rVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public r(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f1833b = new a(this, roomDatabase);
        this.c = new b(this, roomDatabase);
        this.d = new c(this, roomDatabase);
        this.f1834e = new d(this, roomDatabase);
        this.f = new e(this, roomDatabase);
        this.g = new f(this, roomDatabase);
        this.h = new g(this, roomDatabase);
        this.i = new h(this, roomDatabase);
        this.j = new i(this, roomDatabase);
    }

    @Override // androidx.work.impl.n.q
    public void a(String str) {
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

    @Override // androidx.work.impl.n.q
    public int b(WorkInfo$State workInfo$State, String... strArr) {
        this.a.b();
        StringBuilder sbB = androidx.room.b1.f.b();
        sbB.append("UPDATE workspec SET state=");
        sbB.append("?");
        sbB.append(" WHERE id IN (");
        androidx.room.b1.f.a(sbB, strArr.length);
        sbB.append(")");
        u.g.a.f fVarD = this.a.d(sbB.toString());
        fVarD.bindLong(1, v.j(workInfo$State));
        int i2 = 2;
        for (String str : strArr) {
            if (str == null) {
                fVarD.bindNull(i2);
            } else {
                fVarD.bindString(i2, str);
            }
            i2++;
        }
        this.a.c();
        try {
            int iExecuteUpdateDelete = fVarD.executeUpdateDelete();
            this.a.y();
            return iExecuteUpdateDelete;
        } finally {
            this.a.g();
        }
    }

    @Override // androidx.work.impl.n.q
    public void c() {
        this.a.b();
        u.g.a.f fVarA = this.j.a();
        this.a.c();
        try {
            fVarA.executeUpdateDelete();
            this.a.y();
        } finally {
            this.a.g();
            this.j.f(fVarA);
        }
    }

    @Override // androidx.work.impl.n.q
    public int d(String str, long j) {
        this.a.b();
        u.g.a.f fVarA = this.h.a();
        fVarA.bindLong(1, j);
        if (str == null) {
            fVarA.bindNull(2);
        } else {
            fVarA.bindString(2, str);
        }
        this.a.c();
        try {
            int iExecuteUpdateDelete = fVarA.executeUpdateDelete();
            this.a.y();
            return iExecuteUpdateDelete;
        } finally {
            this.a.g();
            this.h.f(fVarA);
        }
    }

    @Override // androidx.work.impl.n.q
    public List<p.a> e(String str) {
        u0 u0VarC = u0.c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            u0VarC.bindNull(1);
        } else {
            u0VarC.bindString(1, str);
        }
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            int iE = androidx.room.b1.b.e(cursorC, "id");
            int iE2 = androidx.room.b1.b.e(cursorC, "state");
            ArrayList arrayList = new ArrayList(cursorC.getCount());
            while (cursorC.moveToNext()) {
                p.a aVar = new p.a();
                aVar.a = cursorC.getString(iE);
                aVar.f1832b = v.g(cursorC.getInt(iE2));
                arrayList.add(aVar);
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

    @Override // androidx.work.impl.n.q
    public List<p> f(long j) throws Throwable {
        u0 u0Var;
        u0 u0VarC = u0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        u0VarC.bindLong(1, j);
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            int iE = androidx.room.b1.b.e(cursorC, "required_network_type");
            int iE2 = androidx.room.b1.b.e(cursorC, "requires_charging");
            int iE3 = androidx.room.b1.b.e(cursorC, "requires_device_idle");
            int iE4 = androidx.room.b1.b.e(cursorC, "requires_battery_not_low");
            int iE5 = androidx.room.b1.b.e(cursorC, "requires_storage_not_low");
            int iE6 = androidx.room.b1.b.e(cursorC, "trigger_content_update_delay");
            int iE7 = androidx.room.b1.b.e(cursorC, "trigger_max_content_delay");
            int iE8 = androidx.room.b1.b.e(cursorC, "content_uri_triggers");
            int iE9 = androidx.room.b1.b.e(cursorC, "id");
            int iE10 = androidx.room.b1.b.e(cursorC, "state");
            int iE11 = androidx.room.b1.b.e(cursorC, "worker_class_name");
            int iE12 = androidx.room.b1.b.e(cursorC, "input_merger_class_name");
            int iE13 = androidx.room.b1.b.e(cursorC, "input");
            int iE14 = androidx.room.b1.b.e(cursorC, "output");
            u0Var = u0VarC;
            try {
                int iE15 = androidx.room.b1.b.e(cursorC, "initial_delay");
                int iE16 = androidx.room.b1.b.e(cursorC, "interval_duration");
                int iE17 = androidx.room.b1.b.e(cursorC, "flex_duration");
                int iE18 = androidx.room.b1.b.e(cursorC, "run_attempt_count");
                int iE19 = androidx.room.b1.b.e(cursorC, "backoff_policy");
                int iE20 = androidx.room.b1.b.e(cursorC, "backoff_delay_duration");
                int iE21 = androidx.room.b1.b.e(cursorC, "period_start_time");
                int iE22 = androidx.room.b1.b.e(cursorC, "minimum_retention_duration");
                int iE23 = androidx.room.b1.b.e(cursorC, "schedule_requested_at");
                int iE24 = androidx.room.b1.b.e(cursorC, "run_in_foreground");
                int iE25 = androidx.room.b1.b.e(cursorC, "out_of_quota_policy");
                int i2 = iE14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    String string = cursorC.getString(iE9);
                    int i3 = iE9;
                    String string2 = cursorC.getString(iE11);
                    int i4 = iE11;
                    androidx.work.b bVar = new androidx.work.b();
                    int i5 = iE;
                    bVar.k(v.e(cursorC.getInt(iE)));
                    bVar.m(cursorC.getInt(iE2) != 0);
                    bVar.n(cursorC.getInt(iE3) != 0);
                    bVar.l(cursorC.getInt(iE4) != 0);
                    bVar.o(cursorC.getInt(iE5) != 0);
                    int i6 = iE2;
                    int i7 = iE3;
                    bVar.p(cursorC.getLong(iE6));
                    bVar.q(cursorC.getLong(iE7));
                    bVar.j(v.b(cursorC.getBlob(iE8)));
                    p pVar = new p(string, string2);
                    pVar.f1830b = v.g(cursorC.getInt(iE10));
                    pVar.d = cursorC.getString(iE12);
                    pVar.f1831e = androidx.work.d.h(cursorC.getBlob(iE13));
                    int i8 = i2;
                    pVar.f = androidx.work.d.h(cursorC.getBlob(i8));
                    int i9 = iE15;
                    i2 = i8;
                    pVar.g = cursorC.getLong(i9);
                    int i10 = iE12;
                    int i11 = iE16;
                    pVar.h = cursorC.getLong(i11);
                    int i12 = iE4;
                    int i13 = iE17;
                    pVar.i = cursorC.getLong(i13);
                    int i14 = iE18;
                    pVar.k = cursorC.getInt(i14);
                    int i15 = iE19;
                    pVar.l = v.d(cursorC.getInt(i15));
                    iE17 = i13;
                    int i16 = iE20;
                    pVar.m = cursorC.getLong(i16);
                    int i17 = iE21;
                    pVar.n = cursorC.getLong(i17);
                    iE21 = i17;
                    int i18 = iE22;
                    pVar.o = cursorC.getLong(i18);
                    int i19 = iE23;
                    pVar.p = cursorC.getLong(i19);
                    int i20 = iE24;
                    pVar.q = cursorC.getInt(i20) != 0;
                    int i21 = iE25;
                    pVar.r = v.f(cursorC.getInt(i21));
                    pVar.j = bVar;
                    arrayList.add(pVar);
                    iE2 = i6;
                    iE25 = i21;
                    iE12 = i10;
                    iE15 = i9;
                    iE16 = i11;
                    iE18 = i14;
                    iE23 = i19;
                    iE9 = i3;
                    iE11 = i4;
                    iE = i5;
                    iE24 = i20;
                    iE22 = i18;
                    iE3 = i7;
                    iE20 = i16;
                    iE4 = i12;
                    iE19 = i15;
                }
                cursorC.close();
                u0Var.l();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                u0Var.l();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            u0Var = u0VarC;
        }
    }

    @Override // androidx.work.impl.n.q
    public List<p> g(int i2) throws Throwable {
        u0 u0Var;
        u0 u0VarC = u0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        u0VarC.bindLong(1, i2);
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            int iE = androidx.room.b1.b.e(cursorC, "required_network_type");
            int iE2 = androidx.room.b1.b.e(cursorC, "requires_charging");
            int iE3 = androidx.room.b1.b.e(cursorC, "requires_device_idle");
            int iE4 = androidx.room.b1.b.e(cursorC, "requires_battery_not_low");
            int iE5 = androidx.room.b1.b.e(cursorC, "requires_storage_not_low");
            int iE6 = androidx.room.b1.b.e(cursorC, "trigger_content_update_delay");
            int iE7 = androidx.room.b1.b.e(cursorC, "trigger_max_content_delay");
            int iE8 = androidx.room.b1.b.e(cursorC, "content_uri_triggers");
            int iE9 = androidx.room.b1.b.e(cursorC, "id");
            int iE10 = androidx.room.b1.b.e(cursorC, "state");
            int iE11 = androidx.room.b1.b.e(cursorC, "worker_class_name");
            int iE12 = androidx.room.b1.b.e(cursorC, "input_merger_class_name");
            int iE13 = androidx.room.b1.b.e(cursorC, "input");
            int iE14 = androidx.room.b1.b.e(cursorC, "output");
            u0Var = u0VarC;
            try {
                int iE15 = androidx.room.b1.b.e(cursorC, "initial_delay");
                int iE16 = androidx.room.b1.b.e(cursorC, "interval_duration");
                int iE17 = androidx.room.b1.b.e(cursorC, "flex_duration");
                int iE18 = androidx.room.b1.b.e(cursorC, "run_attempt_count");
                int iE19 = androidx.room.b1.b.e(cursorC, "backoff_policy");
                int iE20 = androidx.room.b1.b.e(cursorC, "backoff_delay_duration");
                int iE21 = androidx.room.b1.b.e(cursorC, "period_start_time");
                int iE22 = androidx.room.b1.b.e(cursorC, "minimum_retention_duration");
                int iE23 = androidx.room.b1.b.e(cursorC, "schedule_requested_at");
                int iE24 = androidx.room.b1.b.e(cursorC, "run_in_foreground");
                int iE25 = androidx.room.b1.b.e(cursorC, "out_of_quota_policy");
                int i3 = iE14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    String string = cursorC.getString(iE9);
                    int i4 = iE9;
                    String string2 = cursorC.getString(iE11);
                    int i5 = iE11;
                    androidx.work.b bVar = new androidx.work.b();
                    int i6 = iE;
                    bVar.k(v.e(cursorC.getInt(iE)));
                    bVar.m(cursorC.getInt(iE2) != 0);
                    bVar.n(cursorC.getInt(iE3) != 0);
                    bVar.l(cursorC.getInt(iE4) != 0);
                    bVar.o(cursorC.getInt(iE5) != 0);
                    int i7 = iE2;
                    int i8 = iE3;
                    bVar.p(cursorC.getLong(iE6));
                    bVar.q(cursorC.getLong(iE7));
                    bVar.j(v.b(cursorC.getBlob(iE8)));
                    p pVar = new p(string, string2);
                    pVar.f1830b = v.g(cursorC.getInt(iE10));
                    pVar.d = cursorC.getString(iE12);
                    pVar.f1831e = androidx.work.d.h(cursorC.getBlob(iE13));
                    int i9 = i3;
                    pVar.f = androidx.work.d.h(cursorC.getBlob(i9));
                    i3 = i9;
                    int i10 = iE15;
                    pVar.g = cursorC.getLong(i10);
                    int i11 = iE12;
                    int i12 = iE16;
                    pVar.h = cursorC.getLong(i12);
                    int i13 = iE4;
                    int i14 = iE17;
                    pVar.i = cursorC.getLong(i14);
                    int i15 = iE18;
                    pVar.k = cursorC.getInt(i15);
                    int i16 = iE19;
                    pVar.l = v.d(cursorC.getInt(i16));
                    iE17 = i14;
                    int i17 = iE20;
                    pVar.m = cursorC.getLong(i17);
                    int i18 = iE21;
                    pVar.n = cursorC.getLong(i18);
                    iE21 = i18;
                    int i19 = iE22;
                    pVar.o = cursorC.getLong(i19);
                    int i20 = iE23;
                    pVar.p = cursorC.getLong(i20);
                    int i21 = iE24;
                    pVar.q = cursorC.getInt(i21) != 0;
                    int i22 = iE25;
                    pVar.r = v.f(cursorC.getInt(i22));
                    pVar.j = bVar;
                    arrayList.add(pVar);
                    iE25 = i22;
                    iE2 = i7;
                    iE12 = i11;
                    iE15 = i10;
                    iE16 = i12;
                    iE18 = i15;
                    iE23 = i20;
                    iE9 = i4;
                    iE11 = i5;
                    iE = i6;
                    iE24 = i21;
                    iE22 = i19;
                    iE3 = i8;
                    iE20 = i17;
                    iE4 = i13;
                    iE19 = i16;
                }
                cursorC.close();
                u0Var.l();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                u0Var.l();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            u0Var = u0VarC;
        }
    }

    @Override // androidx.work.impl.n.q
    public void h(p pVar) {
        this.a.b();
        this.a.c();
        try {
            this.f1833b.h(pVar);
            this.a.y();
        } finally {
            this.a.g();
        }
    }

    @Override // androidx.work.impl.n.q
    public List<p> i() throws Throwable {
        u0 u0Var;
        u0 u0VarC = u0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            int iE = androidx.room.b1.b.e(cursorC, "required_network_type");
            int iE2 = androidx.room.b1.b.e(cursorC, "requires_charging");
            int iE3 = androidx.room.b1.b.e(cursorC, "requires_device_idle");
            int iE4 = androidx.room.b1.b.e(cursorC, "requires_battery_not_low");
            int iE5 = androidx.room.b1.b.e(cursorC, "requires_storage_not_low");
            int iE6 = androidx.room.b1.b.e(cursorC, "trigger_content_update_delay");
            int iE7 = androidx.room.b1.b.e(cursorC, "trigger_max_content_delay");
            int iE8 = androidx.room.b1.b.e(cursorC, "content_uri_triggers");
            int iE9 = androidx.room.b1.b.e(cursorC, "id");
            int iE10 = androidx.room.b1.b.e(cursorC, "state");
            int iE11 = androidx.room.b1.b.e(cursorC, "worker_class_name");
            int iE12 = androidx.room.b1.b.e(cursorC, "input_merger_class_name");
            int iE13 = androidx.room.b1.b.e(cursorC, "input");
            int iE14 = androidx.room.b1.b.e(cursorC, "output");
            u0Var = u0VarC;
            try {
                int iE15 = androidx.room.b1.b.e(cursorC, "initial_delay");
                int iE16 = androidx.room.b1.b.e(cursorC, "interval_duration");
                int iE17 = androidx.room.b1.b.e(cursorC, "flex_duration");
                int iE18 = androidx.room.b1.b.e(cursorC, "run_attempt_count");
                int iE19 = androidx.room.b1.b.e(cursorC, "backoff_policy");
                int iE20 = androidx.room.b1.b.e(cursorC, "backoff_delay_duration");
                int iE21 = androidx.room.b1.b.e(cursorC, "period_start_time");
                int iE22 = androidx.room.b1.b.e(cursorC, "minimum_retention_duration");
                int iE23 = androidx.room.b1.b.e(cursorC, "schedule_requested_at");
                int iE24 = androidx.room.b1.b.e(cursorC, "run_in_foreground");
                int iE25 = androidx.room.b1.b.e(cursorC, "out_of_quota_policy");
                int i2 = iE14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    String string = cursorC.getString(iE9);
                    int i3 = iE9;
                    String string2 = cursorC.getString(iE11);
                    int i4 = iE11;
                    androidx.work.b bVar = new androidx.work.b();
                    int i5 = iE;
                    bVar.k(v.e(cursorC.getInt(iE)));
                    bVar.m(cursorC.getInt(iE2) != 0);
                    bVar.n(cursorC.getInt(iE3) != 0);
                    bVar.l(cursorC.getInt(iE4) != 0);
                    bVar.o(cursorC.getInt(iE5) != 0);
                    int i6 = iE2;
                    int i7 = iE3;
                    bVar.p(cursorC.getLong(iE6));
                    bVar.q(cursorC.getLong(iE7));
                    bVar.j(v.b(cursorC.getBlob(iE8)));
                    p pVar = new p(string, string2);
                    pVar.f1830b = v.g(cursorC.getInt(iE10));
                    pVar.d = cursorC.getString(iE12);
                    pVar.f1831e = androidx.work.d.h(cursorC.getBlob(iE13));
                    int i8 = i2;
                    pVar.f = androidx.work.d.h(cursorC.getBlob(i8));
                    i2 = i8;
                    int i9 = iE15;
                    pVar.g = cursorC.getLong(i9);
                    int i10 = iE13;
                    int i11 = iE16;
                    pVar.h = cursorC.getLong(i11);
                    int i12 = iE4;
                    int i13 = iE17;
                    pVar.i = cursorC.getLong(i13);
                    int i14 = iE18;
                    pVar.k = cursorC.getInt(i14);
                    int i15 = iE19;
                    pVar.l = v.d(cursorC.getInt(i15));
                    iE17 = i13;
                    int i16 = iE20;
                    pVar.m = cursorC.getLong(i16);
                    int i17 = iE21;
                    pVar.n = cursorC.getLong(i17);
                    iE21 = i17;
                    int i18 = iE22;
                    pVar.o = cursorC.getLong(i18);
                    int i19 = iE23;
                    pVar.p = cursorC.getLong(i19);
                    int i20 = iE24;
                    pVar.q = cursorC.getInt(i20) != 0;
                    int i21 = iE25;
                    pVar.r = v.f(cursorC.getInt(i21));
                    pVar.j = bVar;
                    arrayList.add(pVar);
                    iE25 = i21;
                    iE2 = i6;
                    iE13 = i10;
                    iE15 = i9;
                    iE16 = i11;
                    iE18 = i14;
                    iE23 = i19;
                    iE9 = i3;
                    iE11 = i4;
                    iE = i5;
                    iE24 = i20;
                    iE22 = i18;
                    iE3 = i7;
                    iE20 = i16;
                    iE4 = i12;
                    iE19 = i15;
                }
                cursorC.close();
                u0Var.l();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                u0Var.l();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            u0Var = u0VarC;
        }
    }

    @Override // androidx.work.impl.n.q
    public void j(String str, androidx.work.d dVar) throws Throwable {
        this.a.b();
        u.g.a.f fVarA = this.d.a();
        byte[] bArrO = androidx.work.d.o(dVar);
        if (bArrO == null) {
            fVarA.bindNull(1);
        } else {
            fVarA.bindBlob(1, bArrO);
        }
        if (str == null) {
            fVarA.bindNull(2);
        } else {
            fVarA.bindString(2, str);
        }
        this.a.c();
        try {
            fVarA.executeUpdateDelete();
            this.a.y();
        } finally {
            this.a.g();
            this.d.f(fVarA);
        }
    }

    @Override // androidx.work.impl.n.q
    public List<p> k() throws Throwable {
        u0 u0Var;
        u0 u0VarC = u0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            int iE = androidx.room.b1.b.e(cursorC, "required_network_type");
            int iE2 = androidx.room.b1.b.e(cursorC, "requires_charging");
            int iE3 = androidx.room.b1.b.e(cursorC, "requires_device_idle");
            int iE4 = androidx.room.b1.b.e(cursorC, "requires_battery_not_low");
            int iE5 = androidx.room.b1.b.e(cursorC, "requires_storage_not_low");
            int iE6 = androidx.room.b1.b.e(cursorC, "trigger_content_update_delay");
            int iE7 = androidx.room.b1.b.e(cursorC, "trigger_max_content_delay");
            int iE8 = androidx.room.b1.b.e(cursorC, "content_uri_triggers");
            int iE9 = androidx.room.b1.b.e(cursorC, "id");
            int iE10 = androidx.room.b1.b.e(cursorC, "state");
            int iE11 = androidx.room.b1.b.e(cursorC, "worker_class_name");
            int iE12 = androidx.room.b1.b.e(cursorC, "input_merger_class_name");
            int iE13 = androidx.room.b1.b.e(cursorC, "input");
            int iE14 = androidx.room.b1.b.e(cursorC, "output");
            u0Var = u0VarC;
            try {
                int iE15 = androidx.room.b1.b.e(cursorC, "initial_delay");
                int iE16 = androidx.room.b1.b.e(cursorC, "interval_duration");
                int iE17 = androidx.room.b1.b.e(cursorC, "flex_duration");
                int iE18 = androidx.room.b1.b.e(cursorC, "run_attempt_count");
                int iE19 = androidx.room.b1.b.e(cursorC, "backoff_policy");
                int iE20 = androidx.room.b1.b.e(cursorC, "backoff_delay_duration");
                int iE21 = androidx.room.b1.b.e(cursorC, "period_start_time");
                int iE22 = androidx.room.b1.b.e(cursorC, "minimum_retention_duration");
                int iE23 = androidx.room.b1.b.e(cursorC, "schedule_requested_at");
                int iE24 = androidx.room.b1.b.e(cursorC, "run_in_foreground");
                int iE25 = androidx.room.b1.b.e(cursorC, "out_of_quota_policy");
                int i2 = iE14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    String string = cursorC.getString(iE9);
                    int i3 = iE9;
                    String string2 = cursorC.getString(iE11);
                    int i4 = iE11;
                    androidx.work.b bVar = new androidx.work.b();
                    int i5 = iE;
                    bVar.k(v.e(cursorC.getInt(iE)));
                    bVar.m(cursorC.getInt(iE2) != 0);
                    bVar.n(cursorC.getInt(iE3) != 0);
                    bVar.l(cursorC.getInt(iE4) != 0);
                    bVar.o(cursorC.getInt(iE5) != 0);
                    int i6 = iE2;
                    int i7 = iE3;
                    bVar.p(cursorC.getLong(iE6));
                    bVar.q(cursorC.getLong(iE7));
                    bVar.j(v.b(cursorC.getBlob(iE8)));
                    p pVar = new p(string, string2);
                    pVar.f1830b = v.g(cursorC.getInt(iE10));
                    pVar.d = cursorC.getString(iE12);
                    pVar.f1831e = androidx.work.d.h(cursorC.getBlob(iE13));
                    int i8 = i2;
                    pVar.f = androidx.work.d.h(cursorC.getBlob(i8));
                    i2 = i8;
                    int i9 = iE15;
                    pVar.g = cursorC.getLong(i9);
                    int i10 = iE13;
                    int i11 = iE16;
                    pVar.h = cursorC.getLong(i11);
                    int i12 = iE4;
                    int i13 = iE17;
                    pVar.i = cursorC.getLong(i13);
                    int i14 = iE18;
                    pVar.k = cursorC.getInt(i14);
                    int i15 = iE19;
                    pVar.l = v.d(cursorC.getInt(i15));
                    iE17 = i13;
                    int i16 = iE20;
                    pVar.m = cursorC.getLong(i16);
                    int i17 = iE21;
                    pVar.n = cursorC.getLong(i17);
                    iE21 = i17;
                    int i18 = iE22;
                    pVar.o = cursorC.getLong(i18);
                    int i19 = iE23;
                    pVar.p = cursorC.getLong(i19);
                    int i20 = iE24;
                    pVar.q = cursorC.getInt(i20) != 0;
                    int i21 = iE25;
                    pVar.r = v.f(cursorC.getInt(i21));
                    pVar.j = bVar;
                    arrayList.add(pVar);
                    iE25 = i21;
                    iE2 = i6;
                    iE13 = i10;
                    iE15 = i9;
                    iE16 = i11;
                    iE18 = i14;
                    iE23 = i19;
                    iE9 = i3;
                    iE11 = i4;
                    iE = i5;
                    iE24 = i20;
                    iE22 = i18;
                    iE3 = i7;
                    iE20 = i16;
                    iE4 = i12;
                    iE19 = i15;
                }
                cursorC.close();
                u0Var.l();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                u0Var.l();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            u0Var = u0VarC;
        }
    }

    @Override // androidx.work.impl.n.q
    public boolean l() {
        boolean z = false;
        u0 u0VarC = u0.c("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            if (cursorC.moveToFirst() && cursorC.getInt(0) != 0) {
                z = true;
            }
            return z;
        } finally {
            cursorC.close();
            u0VarC.l();
        }
    }

    @Override // androidx.work.impl.n.q
    public List<String> m(String str) {
        u0 u0VarC = u0.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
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

    @Override // androidx.work.impl.n.q
    public WorkInfo$State n(String str) {
        u0 u0VarC = u0.c("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            u0VarC.bindNull(1);
        } else {
            u0VarC.bindString(1, str);
        }
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            return cursorC.moveToFirst() ? v.g(cursorC.getInt(0)) : null;
        } finally {
            cursorC.close();
            u0VarC.l();
        }
    }

    @Override // androidx.work.impl.n.q
    public p o(String str) throws Throwable {
        u0 u0Var;
        p pVar;
        u0 u0VarC = u0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            u0VarC.bindNull(1);
        } else {
            u0VarC.bindString(1, str);
        }
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            int iE = androidx.room.b1.b.e(cursorC, "required_network_type");
            int iE2 = androidx.room.b1.b.e(cursorC, "requires_charging");
            int iE3 = androidx.room.b1.b.e(cursorC, "requires_device_idle");
            int iE4 = androidx.room.b1.b.e(cursorC, "requires_battery_not_low");
            int iE5 = androidx.room.b1.b.e(cursorC, "requires_storage_not_low");
            int iE6 = androidx.room.b1.b.e(cursorC, "trigger_content_update_delay");
            int iE7 = androidx.room.b1.b.e(cursorC, "trigger_max_content_delay");
            int iE8 = androidx.room.b1.b.e(cursorC, "content_uri_triggers");
            int iE9 = androidx.room.b1.b.e(cursorC, "id");
            int iE10 = androidx.room.b1.b.e(cursorC, "state");
            int iE11 = androidx.room.b1.b.e(cursorC, "worker_class_name");
            int iE12 = androidx.room.b1.b.e(cursorC, "input_merger_class_name");
            int iE13 = androidx.room.b1.b.e(cursorC, "input");
            int iE14 = androidx.room.b1.b.e(cursorC, "output");
            u0Var = u0VarC;
            try {
                int iE15 = androidx.room.b1.b.e(cursorC, "initial_delay");
                int iE16 = androidx.room.b1.b.e(cursorC, "interval_duration");
                int iE17 = androidx.room.b1.b.e(cursorC, "flex_duration");
                int iE18 = androidx.room.b1.b.e(cursorC, "run_attempt_count");
                int iE19 = androidx.room.b1.b.e(cursorC, "backoff_policy");
                int iE20 = androidx.room.b1.b.e(cursorC, "backoff_delay_duration");
                int iE21 = androidx.room.b1.b.e(cursorC, "period_start_time");
                int iE22 = androidx.room.b1.b.e(cursorC, "minimum_retention_duration");
                int iE23 = androidx.room.b1.b.e(cursorC, "schedule_requested_at");
                int iE24 = androidx.room.b1.b.e(cursorC, "run_in_foreground");
                int iE25 = androidx.room.b1.b.e(cursorC, "out_of_quota_policy");
                if (cursorC.moveToFirst()) {
                    String string = cursorC.getString(iE9);
                    String string2 = cursorC.getString(iE11);
                    androidx.work.b bVar = new androidx.work.b();
                    bVar.k(v.e(cursorC.getInt(iE)));
                    bVar.m(cursorC.getInt(iE2) != 0);
                    bVar.n(cursorC.getInt(iE3) != 0);
                    bVar.l(cursorC.getInt(iE4) != 0);
                    bVar.o(cursorC.getInt(iE5) != 0);
                    bVar.p(cursorC.getLong(iE6));
                    bVar.q(cursorC.getLong(iE7));
                    bVar.j(v.b(cursorC.getBlob(iE8)));
                    p pVar2 = new p(string, string2);
                    pVar2.f1830b = v.g(cursorC.getInt(iE10));
                    pVar2.d = cursorC.getString(iE12);
                    pVar2.f1831e = androidx.work.d.h(cursorC.getBlob(iE13));
                    pVar2.f = androidx.work.d.h(cursorC.getBlob(iE14));
                    pVar2.g = cursorC.getLong(iE15);
                    pVar2.h = cursorC.getLong(iE16);
                    pVar2.i = cursorC.getLong(iE17);
                    pVar2.k = cursorC.getInt(iE18);
                    pVar2.l = v.d(cursorC.getInt(iE19));
                    pVar2.m = cursorC.getLong(iE20);
                    pVar2.n = cursorC.getLong(iE21);
                    pVar2.o = cursorC.getLong(iE22);
                    pVar2.p = cursorC.getLong(iE23);
                    pVar2.q = cursorC.getInt(iE24) != 0;
                    pVar2.r = v.f(cursorC.getInt(iE25));
                    pVar2.j = bVar;
                    pVar = pVar2;
                } else {
                    pVar = null;
                }
                cursorC.close();
                u0Var.l();
                return pVar;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                u0Var.l();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            u0Var = u0VarC;
        }
    }

    @Override // androidx.work.impl.n.q
    public int p(String str) {
        this.a.b();
        u.g.a.f fVarA = this.g.a();
        if (str == null) {
            fVarA.bindNull(1);
        } else {
            fVarA.bindString(1, str);
        }
        this.a.c();
        try {
            int iExecuteUpdateDelete = fVarA.executeUpdateDelete();
            this.a.y();
            return iExecuteUpdateDelete;
        } finally {
            this.a.g();
            this.g.f(fVarA);
        }
    }

    @Override // androidx.work.impl.n.q
    public List<String> q(String str) {
        u0 u0VarC = u0.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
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

    @Override // androidx.work.impl.n.q
    public List<androidx.work.d> r(String str) {
        u0 u0VarC = u0.c("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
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
                arrayList.add(androidx.work.d.h(cursorC.getBlob(0)));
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

    @Override // androidx.work.impl.n.q
    public int s(String str) {
        this.a.b();
        u.g.a.f fVarA = this.f.a();
        if (str == null) {
            fVarA.bindNull(1);
        } else {
            fVarA.bindString(1, str);
        }
        this.a.c();
        try {
            int iExecuteUpdateDelete = fVarA.executeUpdateDelete();
            this.a.y();
            return iExecuteUpdateDelete;
        } finally {
            this.a.g();
            this.f.f(fVarA);
        }
    }

    @Override // androidx.work.impl.n.q
    public void t(String str, long j) {
        this.a.b();
        u.g.a.f fVarA = this.f1834e.a();
        fVarA.bindLong(1, j);
        if (str == null) {
            fVarA.bindNull(2);
        } else {
            fVarA.bindString(2, str);
        }
        this.a.c();
        try {
            fVarA.executeUpdateDelete();
            this.a.y();
        } finally {
            this.a.g();
            this.f1834e.f(fVarA);
        }
    }

    @Override // androidx.work.impl.n.q
    public List<p> u(int i2) throws Throwable {
        u0 u0Var;
        u0 u0VarC = u0.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        u0VarC.bindLong(1, i2);
        this.a.b();
        Cursor cursorC = androidx.room.b1.c.c(this.a, u0VarC, false, null);
        try {
            int iE = androidx.room.b1.b.e(cursorC, "required_network_type");
            int iE2 = androidx.room.b1.b.e(cursorC, "requires_charging");
            int iE3 = androidx.room.b1.b.e(cursorC, "requires_device_idle");
            int iE4 = androidx.room.b1.b.e(cursorC, "requires_battery_not_low");
            int iE5 = androidx.room.b1.b.e(cursorC, "requires_storage_not_low");
            int iE6 = androidx.room.b1.b.e(cursorC, "trigger_content_update_delay");
            int iE7 = androidx.room.b1.b.e(cursorC, "trigger_max_content_delay");
            int iE8 = androidx.room.b1.b.e(cursorC, "content_uri_triggers");
            int iE9 = androidx.room.b1.b.e(cursorC, "id");
            int iE10 = androidx.room.b1.b.e(cursorC, "state");
            int iE11 = androidx.room.b1.b.e(cursorC, "worker_class_name");
            int iE12 = androidx.room.b1.b.e(cursorC, "input_merger_class_name");
            int iE13 = androidx.room.b1.b.e(cursorC, "input");
            int iE14 = androidx.room.b1.b.e(cursorC, "output");
            u0Var = u0VarC;
            try {
                int iE15 = androidx.room.b1.b.e(cursorC, "initial_delay");
                int iE16 = androidx.room.b1.b.e(cursorC, "interval_duration");
                int iE17 = androidx.room.b1.b.e(cursorC, "flex_duration");
                int iE18 = androidx.room.b1.b.e(cursorC, "run_attempt_count");
                int iE19 = androidx.room.b1.b.e(cursorC, "backoff_policy");
                int iE20 = androidx.room.b1.b.e(cursorC, "backoff_delay_duration");
                int iE21 = androidx.room.b1.b.e(cursorC, "period_start_time");
                int iE22 = androidx.room.b1.b.e(cursorC, "minimum_retention_duration");
                int iE23 = androidx.room.b1.b.e(cursorC, "schedule_requested_at");
                int iE24 = androidx.room.b1.b.e(cursorC, "run_in_foreground");
                int iE25 = androidx.room.b1.b.e(cursorC, "out_of_quota_policy");
                int i3 = iE14;
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    String string = cursorC.getString(iE9);
                    int i4 = iE9;
                    String string2 = cursorC.getString(iE11);
                    int i5 = iE11;
                    androidx.work.b bVar = new androidx.work.b();
                    int i6 = iE;
                    bVar.k(v.e(cursorC.getInt(iE)));
                    bVar.m(cursorC.getInt(iE2) != 0);
                    bVar.n(cursorC.getInt(iE3) != 0);
                    bVar.l(cursorC.getInt(iE4) != 0);
                    bVar.o(cursorC.getInt(iE5) != 0);
                    int i7 = iE2;
                    int i8 = iE3;
                    bVar.p(cursorC.getLong(iE6));
                    bVar.q(cursorC.getLong(iE7));
                    bVar.j(v.b(cursorC.getBlob(iE8)));
                    p pVar = new p(string, string2);
                    pVar.f1830b = v.g(cursorC.getInt(iE10));
                    pVar.d = cursorC.getString(iE12);
                    pVar.f1831e = androidx.work.d.h(cursorC.getBlob(iE13));
                    int i9 = i3;
                    pVar.f = androidx.work.d.h(cursorC.getBlob(i9));
                    i3 = i9;
                    int i10 = iE15;
                    pVar.g = cursorC.getLong(i10);
                    int i11 = iE12;
                    int i12 = iE16;
                    pVar.h = cursorC.getLong(i12);
                    int i13 = iE4;
                    int i14 = iE17;
                    pVar.i = cursorC.getLong(i14);
                    int i15 = iE18;
                    pVar.k = cursorC.getInt(i15);
                    int i16 = iE19;
                    pVar.l = v.d(cursorC.getInt(i16));
                    iE17 = i14;
                    int i17 = iE20;
                    pVar.m = cursorC.getLong(i17);
                    int i18 = iE21;
                    pVar.n = cursorC.getLong(i18);
                    iE21 = i18;
                    int i19 = iE22;
                    pVar.o = cursorC.getLong(i19);
                    int i20 = iE23;
                    pVar.p = cursorC.getLong(i20);
                    int i21 = iE24;
                    pVar.q = cursorC.getInt(i21) != 0;
                    int i22 = iE25;
                    pVar.r = v.f(cursorC.getInt(i22));
                    pVar.j = bVar;
                    arrayList.add(pVar);
                    iE25 = i22;
                    iE2 = i7;
                    iE12 = i11;
                    iE15 = i10;
                    iE16 = i12;
                    iE18 = i15;
                    iE23 = i20;
                    iE9 = i4;
                    iE11 = i5;
                    iE = i6;
                    iE24 = i21;
                    iE22 = i19;
                    iE3 = i8;
                    iE20 = i17;
                    iE4 = i13;
                    iE19 = i16;
                }
                cursorC.close();
                u0Var.l();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorC.close();
                u0Var.l();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            u0Var = u0VarC;
        }
    }

    @Override // androidx.work.impl.n.q
    public int v() {
        this.a.b();
        u.g.a.f fVarA = this.i.a();
        this.a.c();
        try {
            int iExecuteUpdateDelete = fVarA.executeUpdateDelete();
            this.a.y();
            return iExecuteUpdateDelete;
        } finally {
            this.a.g();
            this.i.f(fVarA);
        }
    }
}
