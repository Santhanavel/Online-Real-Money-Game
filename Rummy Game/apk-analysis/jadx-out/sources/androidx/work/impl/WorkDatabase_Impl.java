package androidx.work.impl;

import androidx.room.RoomDatabase;
import androidx.room.d0;
import androidx.room.k0;
import androidx.room.t0;
import androidx.work.impl.n.l;
import androidx.work.impl.n.n;
import androidx.work.impl.n.o;
import androidx.work.impl.n.q;
import androidx.work.impl.n.r;
import androidx.work.impl.n.t;
import androidx.work.impl.n.u;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile q o;
    private volatile androidx.work.impl.n.b p;
    private volatile t q;
    private volatile androidx.work.impl.n.h r;
    private volatile androidx.work.impl.n.k s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile n f1763t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile androidx.work.impl.n.e f1764u;

    class a extends t0.a {
        a(int i) {
            super(i);
        }

        @Override // androidx.room.t0.a
        public void a(u.g.a.b bVar) {
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            bVar.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            bVar.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            bVar.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
        }

        @Override // androidx.room.t0.a
        public void b(u.g.a.b bVar) {
            bVar.execSQL("DROP TABLE IF EXISTS `Dependency`");
            bVar.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
            bVar.execSQL("DROP TABLE IF EXISTS `WorkTag`");
            bVar.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
            bVar.execSQL("DROP TABLE IF EXISTS `WorkName`");
            bVar.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
            bVar.execSQL("DROP TABLE IF EXISTS `Preference`");
            if (((RoomDatabase) WorkDatabase_Impl.this).h != null) {
                int size = ((RoomDatabase) WorkDatabase_Impl.this).h.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).h.get(i)).b(bVar);
                }
            }
        }

        @Override // androidx.room.t0.a
        protected void c(u.g.a.b bVar) {
            if (((RoomDatabase) WorkDatabase_Impl.this).h != null) {
                int size = ((RoomDatabase) WorkDatabase_Impl.this).h.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).h.get(i)).a(bVar);
                }
            }
        }

        @Override // androidx.room.t0.a
        public void d(u.g.a.b bVar) {
            ((RoomDatabase) WorkDatabase_Impl.this).a = bVar;
            bVar.execSQL("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.r(bVar);
            if (((RoomDatabase) WorkDatabase_Impl.this).h != null) {
                int size = ((RoomDatabase) WorkDatabase_Impl.this).h.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).h.get(i)).c(bVar);
                }
            }
        }

        @Override // androidx.room.t0.a
        public void e(u.g.a.b bVar) {
        }

        @Override // androidx.room.t0.a
        public void f(u.g.a.b bVar) {
            androidx.room.b1.c.b(bVar);
        }

        @Override // androidx.room.t0.a
        protected t0.b g(u.g.a.b bVar) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new androidx.room.b1.g.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new androidx.room.b1.g.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new androidx.room.b1.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new androidx.room.b1.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new androidx.room.b1.g.d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
            hashSet2.add(new androidx.room.b1.g.d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
            androidx.room.b1.g gVar = new androidx.room.b1.g("Dependency", map, hashSet, hashSet2);
            androidx.room.b1.g gVarA = androidx.room.b1.g.a(bVar, "Dependency");
            if (!gVar.equals(gVarA)) {
                return new t0.b(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + gVar + "\n Found:\n" + gVarA);
            }
            HashMap map2 = new HashMap(25);
            map2.put("id", new androidx.room.b1.g.a("id", "TEXT", true, 1, null, 1));
            map2.put("state", new androidx.room.b1.g.a("state", "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new androidx.room.b1.g.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new androidx.room.b1.g.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            map2.put("input", new androidx.room.b1.g.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new androidx.room.b1.g.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new androidx.room.b1.g.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new androidx.room.b1.g.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new androidx.room.b1.g.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new androidx.room.b1.g.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new androidx.room.b1.g.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new androidx.room.b1.g.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("period_start_time", new androidx.room.b1.g.a("period_start_time", "INTEGER", true, 0, null, 1));
            map2.put("minimum_retention_duration", new androidx.room.b1.g.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new androidx.room.b1.g.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new androidx.room.b1.g.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new androidx.room.b1.g.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("required_network_type", new androidx.room.b1.g.a("required_network_type", "INTEGER", false, 0, null, 1));
            map2.put("requires_charging", new androidx.room.b1.g.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new androidx.room.b1.g.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new androidx.room.b1.g.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new androidx.room.b1.g.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new androidx.room.b1.g.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new androidx.room.b1.g.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new androidx.room.b1.g.a("content_uri_triggers", "BLOB", false, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new androidx.room.b1.g.d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
            hashSet4.add(new androidx.room.b1.g.d("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
            androidx.room.b1.g gVar2 = new androidx.room.b1.g("WorkSpec", map2, hashSet3, hashSet4);
            androidx.room.b1.g gVarA2 = androidx.room.b1.g.a(bVar, "WorkSpec");
            if (!gVar2.equals(gVarA2)) {
                return new t0.b(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + gVar2 + "\n Found:\n" + gVarA2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new androidx.room.b1.g.a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new androidx.room.b1.g.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new androidx.room.b1.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new androidx.room.b1.g.d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
            androidx.room.b1.g gVar3 = new androidx.room.b1.g("WorkTag", map3, hashSet5, hashSet6);
            androidx.room.b1.g gVarA3 = androidx.room.b1.g.a(bVar, "WorkTag");
            if (!gVar3.equals(gVarA3)) {
                return new t0.b(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + gVar3 + "\n Found:\n" + gVarA3);
            }
            HashMap map4 = new HashMap(2);
            map4.put("work_spec_id", new androidx.room.b1.g.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("system_id", new androidx.room.b1.g.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new androidx.room.b1.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            androidx.room.b1.g gVar4 = new androidx.room.b1.g("SystemIdInfo", map4, hashSet7, new HashSet(0));
            androidx.room.b1.g gVarA4 = androidx.room.b1.g.a(bVar, "SystemIdInfo");
            if (!gVar4.equals(gVarA4)) {
                return new t0.b(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + gVar4 + "\n Found:\n" + gVarA4);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new androidx.room.b1.g.a("name", "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new androidx.room.b1.g.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new androidx.room.b1.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new androidx.room.b1.g.d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
            androidx.room.b1.g gVar5 = new androidx.room.b1.g("WorkName", map5, hashSet8, hashSet9);
            androidx.room.b1.g gVarA5 = androidx.room.b1.g.a(bVar, "WorkName");
            if (!gVar5.equals(gVarA5)) {
                return new t0.b(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + gVar5 + "\n Found:\n" + gVarA5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new androidx.room.b1.g.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put("progress", new androidx.room.b1.g.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new androidx.room.b1.g.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            androidx.room.b1.g gVar6 = new androidx.room.b1.g("WorkProgress", map6, hashSet10, new HashSet(0));
            androidx.room.b1.g gVarA6 = androidx.room.b1.g.a(bVar, "WorkProgress");
            if (!gVar6.equals(gVarA6)) {
                return new t0.b(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + gVar6 + "\n Found:\n" + gVarA6);
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new androidx.room.b1.g.a("key", "TEXT", true, 1, null, 1));
            map7.put("long_value", new androidx.room.b1.g.a("long_value", "INTEGER", false, 0, null, 1));
            androidx.room.b1.g gVar7 = new androidx.room.b1.g("Preference", map7, new HashSet(0), new HashSet(0));
            androidx.room.b1.g gVarA7 = androidx.room.b1.g.a(bVar, "Preference");
            if (gVar7.equals(gVarA7)) {
                return new t0.b(true, null);
            }
            return new t0.b(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + gVar7 + "\n Found:\n" + gVarA7);
        }
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.n.b B() {
        androidx.work.impl.n.b bVar;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            if (this.p == null) {
                this.p = new androidx.work.impl.n.c(this);
            }
            bVar = this.p;
        }
        return bVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.n.e F() {
        androidx.work.impl.n.e eVar;
        if (this.f1764u != null) {
            return this.f1764u;
        }
        synchronized (this) {
            if (this.f1764u == null) {
                this.f1764u = new androidx.work.impl.n.f(this);
            }
            eVar = this.f1764u;
        }
        return eVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.n.h G() {
        androidx.work.impl.n.h hVar;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            if (this.r == null) {
                this.r = new androidx.work.impl.n.i(this);
            }
            hVar = this.r;
        }
        return hVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public androidx.work.impl.n.k H() {
        androidx.work.impl.n.k kVar;
        if (this.s != null) {
            return this.s;
        }
        synchronized (this) {
            if (this.s == null) {
                this.s = new l(this);
            }
            kVar = this.s;
        }
        return kVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public n I() {
        n nVar;
        if (this.f1763t != null) {
            return this.f1763t;
        }
        synchronized (this) {
            if (this.f1763t == null) {
                this.f1763t = new o(this);
            }
            nVar = this.f1763t;
        }
        return nVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public q J() {
        q qVar;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            if (this.o == null) {
                this.o = new r(this);
            }
            qVar = this.o;
        }
        return qVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public t K() {
        t tVar;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            if (this.q == null) {
                this.q = new u(this);
            }
            tVar = this.q;
        }
        return tVar;
    }

    @Override // androidx.room.RoomDatabase
    protected k0 e() {
        return new k0(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    protected u.g.a.c f(d0 d0Var) {
        t0 t0Var = new t0(d0Var, new a(12), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6");
        u.g.a.c.b.a aVarA = u.g.a.c.b.a(d0Var.f1582b);
        aVarA.c(d0Var.c);
        aVarA.b(t0Var);
        return d0Var.a.a(aVarA.a());
    }
}
