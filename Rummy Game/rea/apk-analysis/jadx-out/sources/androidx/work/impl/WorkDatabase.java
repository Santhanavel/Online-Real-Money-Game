package androidx.work.impl;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.r0;
import androidx.work.impl.n.n;
import androidx.work.impl.n.q;
import androidx.work.impl.n.t;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {
    private static final long n = TimeUnit.DAYS.toMillis(1);

    class a implements u.g.a.c.InterfaceC0435c {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // u.g.a.c.InterfaceC0435c
        public u.g.a.c a(u.g.a.c.b bVar) {
            u.g.a.c.b.a aVarA = u.g.a.c.b.a(this.a);
            aVarA.c(bVar.f7047b);
            aVarA.b(bVar.c);
            aVarA.d(true);
            return new u.g.a.g.c().a(aVarA.a());
        }
    }

    class b extends RoomDatabase.b {
        b() {
        }

        @Override // androidx.room.RoomDatabase.b
        public void c(u.g.a.b bVar) {
            super.c(bVar);
            bVar.beginTransaction();
            try {
                bVar.execSQL(WorkDatabase.E());
                bVar.setTransactionSuccessful();
            } finally {
                bVar.endTransaction();
            }
        }
    }

    public static WorkDatabase A(Context context, Executor executor, boolean z) {
        RoomDatabase.a aVarA;
        if (z) {
            aVarA = r0.c(context, WorkDatabase.class);
            aVarA.c();
        } else {
            aVarA = r0.a(context, WorkDatabase.class, i.d());
            aVarA.f(new a(context));
        }
        aVarA.g(executor);
        aVarA.a(C());
        aVarA.b(h.a);
        aVarA.b(new h.C0091h(context, 2, 3));
        aVarA.b(h.f1794b);
        aVarA.b(h.c);
        aVarA.b(new h.C0091h(context, 5, 6));
        aVarA.b(h.d);
        aVarA.b(h.f1795e);
        aVarA.b(h.f);
        aVarA.b(new h.i(context));
        aVarA.b(new h.C0091h(context, 10, 11));
        aVarA.b(h.g);
        aVarA.e();
        return (WorkDatabase) aVarA.d();
    }

    static RoomDatabase.b C() {
        return new b();
    }

    static long D() {
        return System.currentTimeMillis() - n;
    }

    static String E() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + D() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    public abstract androidx.work.impl.n.b B();

    public abstract androidx.work.impl.n.e F();

    public abstract androidx.work.impl.n.h G();

    public abstract androidx.work.impl.n.k H();

    public abstract n I();

    public abstract q J();

    public abstract t K();
}
