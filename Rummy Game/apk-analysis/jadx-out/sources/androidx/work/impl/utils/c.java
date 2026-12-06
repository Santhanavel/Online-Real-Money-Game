package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: compiled from: IdGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private final WorkDatabase a;

    public c(WorkDatabase workDatabase) {
        this.a = workDatabase;
    }

    public static void a(Context context, u.g.a.b bVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i2 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            bVar.beginTransaction();
            try {
                bVar.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                bVar.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                sharedPreferences.edit().clear().apply();
                bVar.setTransactionSuccessful();
            } finally {
                bVar.endTransaction();
            }
        }
    }

    private int c(String str) {
        this.a.c();
        try {
            Long lA = this.a.F().a(str);
            int i = 0;
            int iIntValue = lA != null ? lA.intValue() : 0;
            if (iIntValue != Integer.MAX_VALUE) {
                i = iIntValue + 1;
            }
            e(str, i);
            this.a.y();
            return iIntValue;
        } finally {
            this.a.g();
        }
    }

    private void e(String str, int i) {
        this.a.F().b(new androidx.work.impl.n.d(str, i));
    }

    public int b() {
        int iC;
        synchronized (c.class) {
            iC = c("next_alarm_manager_id");
        }
        return iC;
    }

    public int d(int i, int i2) {
        synchronized (c.class) {
            int iC = c("next_job_scheduler_id");
            if (iC < i || iC > i2) {
                e("next_job_scheduler_id", i + 1);
            } else {
                i = iC;
            }
        }
        return i;
    }
}
