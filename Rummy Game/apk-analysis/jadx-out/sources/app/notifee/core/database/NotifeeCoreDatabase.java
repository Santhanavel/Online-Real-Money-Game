package app.notifee.core.database;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.r0;
import c2$b.a.a.a.a.a.p;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class NotifeeCoreDatabase extends RoomDatabase {
    public static volatile NotifeeCoreDatabase n;
    public static final ExecutorService o = Executors.newCachedThreadPool();
    public static final androidx.room.a1.a p = new a(1, 2);

    public class a extends androidx.room.a1.a {
        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.a1.a
        public void a(u.g.a.b bVar) {
            bVar.execSQL("ALTER TABLE work_data ADD COLUMN with_alarm_manager INTEGER NOT NULL DEFAULT 0");
        }
    }

    public static NotifeeCoreDatabase A(Context context) {
        if (n == null) {
            synchronized (NotifeeCoreDatabase.class) {
                if (n == null) {
                    RoomDatabase.a aVarA = r0.a(context.getApplicationContext(), NotifeeCoreDatabase.class, "notifee_core_database");
                    aVarA.b(p);
                    n = (NotifeeCoreDatabase) aVarA.d();
                }
            }
        }
        return n;
    }

    public abstract p B();
}
