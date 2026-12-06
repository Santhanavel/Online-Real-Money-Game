package androidx.work.impl;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: WorkDatabaseMigrations.java */
/* JADX INFO: loaded from: classes.dex */
public class h {
    public static androidx.room.a1.a a = new a(1, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static androidx.room.a1.a f1794b = new b(3, 4);
    public static androidx.room.a1.a c = new c(4, 5);
    public static androidx.room.a1.a d = new d(6, 7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static androidx.room.a1.a f1795e = new e(7, 8);
    public static androidx.room.a1.a f = new f(8, 9);
    public static androidx.room.a1.a g = new g(11, 12);

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class a extends androidx.room.a1.a {
        a(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a1.a
        public void a(u.g.a.b bVar) {
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            bVar.execSQL("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            bVar.execSQL("DROP TABLE IF EXISTS alarmInfo");
            bVar.execSQL("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class b extends androidx.room.a1.a {
        b(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a1.a
        public void a(u.g.a.b bVar) {
            if (Build.VERSION.SDK_INT >= 23) {
                bVar.execSQL("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
            }
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class c extends androidx.room.a1.a {
        c(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a1.a
        public void a(u.g.a.b bVar) {
            bVar.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            bVar.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class d extends androidx.room.a1.a {
        d(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a1.a
        public void a(u.g.a.b bVar) {
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class e extends androidx.room.a1.a {
        e(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a1.a
        public void a(u.g.a.b bVar) {
            bVar.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class f extends androidx.room.a1.a {
        f(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a1.a
        public void a(u.g.a.b bVar) {
            bVar.execSQL("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    class g extends androidx.room.a1.a {
        g(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a1.a
        public void a(u.g.a.b bVar) {
            bVar.execSQL("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    public static class C0091h extends androidx.room.a1.a {
        final Context c;

        public C0091h(Context context, int i, int i2) {
            super(i, i2);
            this.c = context;
        }

        @Override // androidx.room.a1.a
        public void a(u.g.a.b bVar) {
            if (this.f1567b >= 10) {
                bVar.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    /* JADX INFO: compiled from: WorkDatabaseMigrations.java */
    public static class i extends androidx.room.a1.a {
        final Context c;

        public i(Context context) {
            super(9, 10);
            this.c = context;
        }

        @Override // androidx.room.a1.a
        public void a(u.g.a.b bVar) {
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            androidx.work.impl.utils.e.b(this.c, bVar);
            androidx.work.impl.utils.c.a(this.c, bVar);
        }
    }
}
