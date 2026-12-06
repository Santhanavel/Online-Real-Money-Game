package app.notifee.core.database;

import androidx.room.RoomDatabase;
import androidx.room.d0;
import androidx.room.k0;
import androidx.room.t0;
import c2$b.a.a.a.a.a.p;
import c2$b.a.a.a.a.a.q;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class NotifeeCoreDatabase_Impl extends NotifeeCoreDatabase {
    public volatile p q;

    public class a extends t0.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.t0.a
        public void a(u.g.a.b bVar) {
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `work_data` (`id` TEXT NOT NULL, `notification` BLOB, `trigger` BLOB, `with_alarm_manager` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`))");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '24b2477514809255df232947ce7928c4')");
        }

        @Override // androidx.room.t0.a
        public void b(u.g.a.b bVar) {
            bVar.execSQL("DROP TABLE IF EXISTS `work_data`");
            if (((RoomDatabase) NotifeeCoreDatabase_Impl.this).h != null) {
                int size = ((RoomDatabase) NotifeeCoreDatabase_Impl.this).h.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) NotifeeCoreDatabase_Impl.this).h.get(i)).b(bVar);
                }
            }
        }

        @Override // androidx.room.t0.a
        public void c(u.g.a.b bVar) {
            if (((RoomDatabase) NotifeeCoreDatabase_Impl.this).h != null) {
                int size = ((RoomDatabase) NotifeeCoreDatabase_Impl.this).h.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) NotifeeCoreDatabase_Impl.this).h.get(i)).a(bVar);
                }
            }
        }

        @Override // androidx.room.t0.a
        public void d(u.g.a.b bVar) {
            ((RoomDatabase) NotifeeCoreDatabase_Impl.this).a = bVar;
            NotifeeCoreDatabase_Impl.this.r(bVar);
            if (((RoomDatabase) NotifeeCoreDatabase_Impl.this).h != null) {
                int size = ((RoomDatabase) NotifeeCoreDatabase_Impl.this).h.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) NotifeeCoreDatabase_Impl.this).h.get(i)).c(bVar);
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
        public t0.b g(u.g.a.b bVar) {
            HashMap map = new HashMap(4);
            map.put("id", new androidx.room.b1.g.a("id", "TEXT", true, 1, null, 1));
            map.put("notification", new androidx.room.b1.g.a("notification", "BLOB", false, 0, null, 1));
            map.put("trigger", new androidx.room.b1.g.a("trigger", "BLOB", false, 0, null, 1));
            map.put("with_alarm_manager", new androidx.room.b1.g.a("with_alarm_manager", "INTEGER", true, 0, "0", 1));
            androidx.room.b1.g gVar = new androidx.room.b1.g("work_data", map, new HashSet(0), new HashSet(0));
            androidx.room.b1.g gVarA = androidx.room.b1.g.a(bVar, "work_data");
            if (gVar.equals(gVarA)) {
                return new t0.b(true, null);
            }
            return new t0.b(false, "work_data(app.notifee.core.database.WorkDataEntity).\n Expected:\n" + gVar + "\n Found:\n" + gVarA);
        }
    }

    @Override // app.notifee.core.database.NotifeeCoreDatabase
    public p B() {
        p pVar;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            if (this.q == null) {
                this.q = new q(this);
            }
            pVar = this.q;
        }
        return pVar;
    }

    @Override // androidx.room.RoomDatabase
    public k0 e() {
        return new k0(this, new HashMap(0), new HashMap(0), "work_data");
    }

    @Override // androidx.room.RoomDatabase
    public u.g.a.c f(d0 d0Var) {
        t0 t0Var = new t0(d0Var, new a(2), "24b2477514809255df232947ce7928c4", "1ddaa4b892e61b0f7010597ddc582ed3");
        u.g.a.c.b.a aVarA = u.g.a.c.b.a(d0Var.f1582b);
        aVarA.c(d0Var.c);
        aVarA.b(t0Var);
        return d0Var.a.a(aVarA.a());
    }

    @Override // androidx.room.RoomDatabase
    public Map<Class<?>, List<Class<?>>> l() {
        HashMap map = new HashMap();
        map.put(p.class, Collections.emptyList());
        return map;
    }
}
