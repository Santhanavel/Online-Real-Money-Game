package live.hms.video.database;

import androidx.room.RoomDatabase;
import androidx.room.b1.c;
import androidx.room.b1.g;
import androidx.room.d0;
import androidx.room.k0;
import androidx.room.t0;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import u.g.a.b;

/* JADX INFO: loaded from: classes3.dex */
public final class EventsDatabase_Impl extends EventsDatabase {
    private volatile live.hms.video.database.c.a p;

    class a extends t0.a {
        a(int i) {
            super(i);
        }

        @Override // androidx.room.t0.a
        public void a(b bVar) {
            bVar.execSQL("CREATE TABLE IF NOT EXISTS `analytics_table` (`timestamp` INTEGER NOT NULL, `eventId` TEXT NOT NULL, `payload` TEXT NOT NULL, `eventName` TEXT NOT NULL, `sessionId` TEXT NOT NULL, `peerId` TEXT NOT NULL, `token` TEXT NOT NULL, PRIMARY KEY(`eventId`))");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '22415fa455187bb2a7e668843b3b44b2')");
        }

        @Override // androidx.room.t0.a
        public void b(b bVar) {
            bVar.execSQL("DROP TABLE IF EXISTS `analytics_table`");
            if (((RoomDatabase) EventsDatabase_Impl.this).h != null) {
                int size = ((RoomDatabase) EventsDatabase_Impl.this).h.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) EventsDatabase_Impl.this).h.get(i)).b(bVar);
                }
            }
        }

        @Override // androidx.room.t0.a
        protected void c(b bVar) {
            if (((RoomDatabase) EventsDatabase_Impl.this).h != null) {
                int size = ((RoomDatabase) EventsDatabase_Impl.this).h.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) EventsDatabase_Impl.this).h.get(i)).a(bVar);
                }
            }
        }

        @Override // androidx.room.t0.a
        public void d(b bVar) {
            ((RoomDatabase) EventsDatabase_Impl.this).a = bVar;
            EventsDatabase_Impl.this.r(bVar);
            if (((RoomDatabase) EventsDatabase_Impl.this).h != null) {
                int size = ((RoomDatabase) EventsDatabase_Impl.this).h.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) EventsDatabase_Impl.this).h.get(i)).c(bVar);
                }
            }
        }

        @Override // androidx.room.t0.a
        public void e(b bVar) {
        }

        @Override // androidx.room.t0.a
        public void f(b bVar) {
            c.b(bVar);
        }

        @Override // androidx.room.t0.a
        protected t0.b g(b bVar) {
            HashMap map = new HashMap(7);
            map.put(PaymentConstants.TIMESTAMP, new g.a(PaymentConstants.TIMESTAMP, "INTEGER", true, 0, null, 1));
            map.put("eventId", new g.a("eventId", "TEXT", true, 1, null, 1));
            map.put(PaymentConstants.PAYLOAD, new g.a(PaymentConstants.PAYLOAD, "TEXT", true, 0, null, 1));
            map.put("eventName", new g.a("eventName", "TEXT", true, 0, null, 1));
            map.put("sessionId", new g.a("sessionId", "TEXT", true, 0, null, 1));
            map.put("peerId", new g.a("peerId", "TEXT", true, 0, null, 1));
            map.put("token", new g.a("token", "TEXT", true, 0, null, 1));
            g gVar = new g("analytics_table", map, new HashSet(0), new HashSet(0));
            g gVarA = g.a(bVar, "analytics_table");
            if (gVar.equals(gVarA)) {
                return new t0.b(true, null);
            }
            return new t0.b(false, "analytics_table(live.hms.video.database.entity.AnalyticsEntityModel).\n Expected:\n" + gVar + "\n Found:\n" + gVarA);
        }
    }

    @Override // live.hms.video.database.EventsDatabase
    public live.hms.video.database.c.a C() {
        live.hms.video.database.c.a aVar;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            if (this.p == null) {
                this.p = new live.hms.video.database.c.b(this);
            }
            aVar = this.p;
        }
        return aVar;
    }

    @Override // androidx.room.RoomDatabase
    protected k0 e() {
        return new k0(this, new HashMap(0), new HashMap(0), "analytics_table");
    }

    @Override // androidx.room.RoomDatabase
    protected u.g.a.c f(d0 d0Var) {
        t0 t0Var = new t0(d0Var, new a(1), "22415fa455187bb2a7e668843b3b44b2", "bb57058224f21505b8f1f37f94c87981");
        u.g.a.c.b.a aVarA = u.g.a.c.b.a(d0Var.f1582b);
        aVarA.c(d0Var.c);
        aVarA.b(t0Var);
        return d0Var.a.a(aVarA.a());
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> l() {
        HashMap map = new HashMap();
        map.put(live.hms.video.database.c.a.class, live.hms.video.database.c.b.i());
        return map;
    }
}
