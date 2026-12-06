package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.n.p;
import androidx.work.impl.n.q;
import androidx.work.m;
import com.google.logging.type.LogSeverity;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final String a = m.f("Schedulers");

    static e a(Context context, j jVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            androidx.work.impl.background.systemjob.b bVar = new androidx.work.impl.background.systemjob.b(context, jVar);
            androidx.work.impl.utils.d.a(context, SystemJobService.class, true);
            m.c().a(a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
            return bVar;
        }
        e eVarC = c(context);
        if (eVarC != null) {
            return eVarC;
        }
        androidx.work.impl.background.systemalarm.f fVar = new androidx.work.impl.background.systemalarm.f(context);
        androidx.work.impl.utils.d.a(context, SystemAlarmService.class, true);
        m.c().a(a, "Created SystemAlarmScheduler", new Throwable[0]);
        return fVar;
    }

    public static void b(androidx.work.a aVar, WorkDatabase workDatabase, List<e> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        q qVarJ = workDatabase.J();
        workDatabase.c();
        try {
            List<p> listG = qVarJ.g(aVar.h());
            List<p> listU = qVarJ.u(LogSeverity.INFO_VALUE);
            if (listG != null && listG.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator<p> it = listG.iterator();
                while (it.hasNext()) {
                    qVarJ.d(it.next().a, jCurrentTimeMillis);
                }
            }
            workDatabase.y();
            workDatabase.g();
            if (listG != null && listG.size() > 0) {
                p[] pVarArr = (p[]) listG.toArray(new p[listG.size()]);
                for (e eVar : list) {
                    if (eVar.c()) {
                        eVar.a(pVarArr);
                    }
                }
            }
            if (listU == null || listU.size() <= 0) {
                return;
            }
            p[] pVarArr2 = (p[]) listU.toArray(new p[listU.size()]);
            for (e eVar2 : list) {
                if (!eVar2.c()) {
                    eVar2.a(pVarArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.g();
            throw th;
        }
    }

    private static e c(Context context) {
        try {
            e eVar = (e) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class).newInstance(context);
            m.c().a(a, String.format("Created %s", "androidx.work.impl.background.gcm.GcmScheduler"), new Throwable[0]);
            return eVar;
        } catch (Throwable th) {
            m.c().a(a, "Unable to create GCM Scheduler", th);
            return null;
        }
    }
}
