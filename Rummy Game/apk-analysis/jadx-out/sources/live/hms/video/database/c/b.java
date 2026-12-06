package live.hms.video.database.c;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.b0;
import androidx.room.f0;
import androidx.room.g0;
import androidx.room.u0;
import androidx.room.x0;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.q;

/* JADX INFO: compiled from: AnalyticsEventsDao_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements live.hms.video.database.c.a {
    private final RoomDatabase a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0<live.hms.video.database.d.a> f6156b;
    private final f0<live.hms.video.database.d.a> c;
    private final x0 d;

    /* JADX INFO: compiled from: AnalyticsEventsDao_Impl.java */
    class a implements Callable<List<live.hms.video.database.d.a>> {
        final /* synthetic */ u0 a;

        a(u0 u0Var) {
            this.a = u0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<live.hms.video.database.d.a> call() throws Exception {
            Cursor cursorC = androidx.room.b1.c.c(b.this.a, this.a, false, null);
            try {
                int iE = androidx.room.b1.b.e(cursorC, PaymentConstants.TIMESTAMP);
                int iE2 = androidx.room.b1.b.e(cursorC, "eventId");
                int iE3 = androidx.room.b1.b.e(cursorC, PaymentConstants.PAYLOAD);
                int iE4 = androidx.room.b1.b.e(cursorC, "eventName");
                int iE5 = androidx.room.b1.b.e(cursorC, "sessionId");
                int iE6 = androidx.room.b1.b.e(cursorC, "peerId");
                int iE7 = androidx.room.b1.b.e(cursorC, "token");
                ArrayList arrayList = new ArrayList(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    live.hms.video.database.d.a aVar = new live.hms.video.database.d.a();
                    aVar.o(cursorC.getLong(iE));
                    aVar.j(cursorC.isNull(iE2) ? null : cursorC.getString(iE2));
                    aVar.l(live.hms.video.database.b.a.b(cursorC.isNull(iE3) ? null : cursorC.getString(iE3)));
                    aVar.k(cursorC.isNull(iE4) ? null : cursorC.getString(iE4));
                    aVar.n(cursorC.isNull(iE5) ? null : cursorC.getString(iE5));
                    aVar.m(cursorC.isNull(iE6) ? null : cursorC.getString(iE6));
                    aVar.p(cursorC.isNull(iE7) ? null : cursorC.getString(iE7));
                    arrayList.add(aVar);
                }
                return arrayList;
            } finally {
                cursorC.close();
                this.a.l();
            }
        }
    }

    /* JADX INFO: renamed from: live.hms.video.database.c.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsEventsDao_Impl.java */
    class C0366b extends g0<live.hms.video.database.d.a> {
        C0366b(b bVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "INSERT OR REPLACE INTO `analytics_table` (`timestamp`,`eventId`,`payload`,`eventName`,`sessionId`,`peerId`,`token`) VALUES (?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.g0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(u.g.a.f fVar, live.hms.video.database.d.a aVar) {
            fVar.bindLong(1, aVar.f());
            if (aVar.a() == null) {
                fVar.bindNull(2);
            } else {
                fVar.bindString(2, aVar.a());
            }
            String strA = live.hms.video.database.b.a.a(aVar.c());
            if (strA == null) {
                fVar.bindNull(3);
            } else {
                fVar.bindString(3, strA);
            }
            if (aVar.b() == null) {
                fVar.bindNull(4);
            } else {
                fVar.bindString(4, aVar.b());
            }
            if (aVar.e() == null) {
                fVar.bindNull(5);
            } else {
                fVar.bindString(5, aVar.e());
            }
            if (aVar.d() == null) {
                fVar.bindNull(6);
            } else {
                fVar.bindString(6, aVar.d());
            }
            if (aVar.g() == null) {
                fVar.bindNull(7);
            } else {
                fVar.bindString(7, aVar.g());
            }
        }
    }

    /* JADX INFO: compiled from: AnalyticsEventsDao_Impl.java */
    class c extends f0<live.hms.video.database.d.a> {
        c(b bVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "DELETE FROM `analytics_table` WHERE `eventId` = ?";
        }

        @Override // androidx.room.f0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(u.g.a.f fVar, live.hms.video.database.d.a aVar) {
            if (aVar.a() == null) {
                fVar.bindNull(1);
            } else {
                fVar.bindString(1, aVar.a());
            }
        }
    }

    /* JADX INFO: compiled from: AnalyticsEventsDao_Impl.java */
    class d extends f0<live.hms.video.database.d.a> {
        d(b bVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "UPDATE OR ABORT `analytics_table` SET `timestamp` = ?,`eventId` = ?,`payload` = ?,`eventName` = ?,`sessionId` = ?,`peerId` = ?,`token` = ? WHERE `eventId` = ?";
        }

        @Override // androidx.room.f0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(u.g.a.f fVar, live.hms.video.database.d.a aVar) {
            fVar.bindLong(1, aVar.f());
            if (aVar.a() == null) {
                fVar.bindNull(2);
            } else {
                fVar.bindString(2, aVar.a());
            }
            String strA = live.hms.video.database.b.a.a(aVar.c());
            if (strA == null) {
                fVar.bindNull(3);
            } else {
                fVar.bindString(3, strA);
            }
            if (aVar.b() == null) {
                fVar.bindNull(4);
            } else {
                fVar.bindString(4, aVar.b());
            }
            if (aVar.e() == null) {
                fVar.bindNull(5);
            } else {
                fVar.bindString(5, aVar.e());
            }
            if (aVar.d() == null) {
                fVar.bindNull(6);
            } else {
                fVar.bindString(6, aVar.d());
            }
            if (aVar.g() == null) {
                fVar.bindNull(7);
            } else {
                fVar.bindString(7, aVar.g());
            }
            if (aVar.a() == null) {
                fVar.bindNull(8);
            } else {
                fVar.bindString(8, aVar.a());
            }
        }
    }

    /* JADX INFO: compiled from: AnalyticsEventsDao_Impl.java */
    class e extends x0 {
        e(b bVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // androidx.room.x0
        public String d() {
            return "Delete FROM analytics_table WHERE eventId = ?";
        }
    }

    /* JADX INFO: compiled from: AnalyticsEventsDao_Impl.java */
    class f implements Callable<q> {
        final /* synthetic */ live.hms.video.database.d.a a;

        f(live.hms.video.database.d.a aVar) {
            this.a = aVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q call() throws Exception {
            b.this.a.c();
            try {
                b.this.f6156b.h(this.a);
                b.this.a.y();
                return q.a;
            } finally {
                b.this.a.g();
            }
        }
    }

    /* JADX INFO: compiled from: AnalyticsEventsDao_Impl.java */
    class g implements Callable<q> {
        final /* synthetic */ live.hms.video.database.d.a a;

        g(live.hms.video.database.d.a aVar) {
            this.a = aVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q call() throws Exception {
            b.this.a.c();
            try {
                b.this.c.h(this.a);
                b.this.a.y();
                return q.a;
            } finally {
                b.this.a.g();
            }
        }
    }

    /* JADX INFO: compiled from: AnalyticsEventsDao_Impl.java */
    class h implements Callable<q> {
        final /* synthetic */ String a;

        h(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q call() throws Exception {
            u.g.a.f fVarA = b.this.d.a();
            String str = this.a;
            if (str == null) {
                fVarA.bindNull(1);
            } else {
                fVarA.bindString(1, str);
            }
            b.this.a.c();
            try {
                fVarA.executeUpdateDelete();
                b.this.a.y();
                return q.a;
            } finally {
                b.this.a.g();
                b.this.d.f(fVarA);
            }
        }
    }

    public b(RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.f6156b = new C0366b(this, roomDatabase);
        this.c = new c(this, roomDatabase);
        new d(this, roomDatabase);
        this.d = new e(this, roomDatabase);
    }

    public static List<Class<?>> i() {
        return Collections.emptyList();
    }

    @Override // live.hms.video.database.c.a
    public Object a(live.hms.video.database.d.a aVar, kotlin.t.d<? super q> dVar) {
        return b0.b(this.a, true, new f(aVar), dVar);
    }

    @Override // live.hms.video.database.c.a
    public Object b(String str, kotlin.t.d<? super q> dVar) {
        return b0.b(this.a, true, new h(str), dVar);
    }

    @Override // live.hms.video.database.c.a
    public Object c(live.hms.video.database.d.a aVar, kotlin.t.d<? super q> dVar) {
        return b0.b(this.a, true, new g(aVar), dVar);
    }

    @Override // live.hms.video.database.c.a
    public Object d(kotlin.t.d<? super List<live.hms.video.database.d.a>> dVar) {
        u0 u0VarC = u0.c("Select * FROM analytics_table", 0);
        return b0.a(this.a, false, androidx.room.b1.c.a(), new a(u0VarC), dVar);
    }
}
