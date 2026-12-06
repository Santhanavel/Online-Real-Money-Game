package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.j;
import androidx.work.impl.n.g;
import androidx.work.impl.n.h;
import androidx.work.impl.n.k;
import androidx.work.impl.n.p;
import androidx.work.impl.n.q;
import androidx.work.impl.n.t;
import androidx.work.m;
import com.google.logging.type.LogSeverity;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {
    private static final String a = m.f("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private static String a(p pVar, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", pVar.a, pVar.c, num, pVar.f1830b.name(), str, str2);
    }

    private static String c(k kVar, t tVar, h hVar, List<p> list) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", Build.VERSION.SDK_INT >= 23 ? "Job Id" : "Alarm Id"));
        for (p pVar : list) {
            Integer numValueOf = null;
            g gVarC = hVar.c(pVar.a);
            if (gVarC != null) {
                numValueOf = Integer.valueOf(gVarC.f1824b);
            }
            sb.append(a(pVar, TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, kVar.b(pVar.a)), numValueOf, TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, tVar.b(pVar.a))));
        }
        return sb.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        WorkDatabase workDatabaseW = j.s(getApplicationContext()).w();
        q qVarJ = workDatabaseW.J();
        k kVarH = workDatabaseW.H();
        t tVarK = workDatabaseW.K();
        h hVarG = workDatabaseW.G();
        List<p> listF = qVarJ.f(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<p> listK = qVarJ.k();
        List<p> listU = qVarJ.u(LogSeverity.INFO_VALUE);
        if (listF != null && !listF.isEmpty()) {
            m.c().d(a, "Recently completed work:\n\n", new Throwable[0]);
            m.c().d(a, c(kVarH, tVarK, hVarG, listF), new Throwable[0]);
        }
        if (listK != null && !listK.isEmpty()) {
            m.c().d(a, "Running work:\n\n", new Throwable[0]);
            m.c().d(a, c(kVarH, tVarK, hVarG, listK), new Throwable[0]);
        }
        if (listU != null && !listU.isEmpty()) {
            m.c().d(a, "Enqueued work:\n\n", new Throwable[0]);
            m.c().d(a, c(kVarH, tVarK, hVarG, listU), new Throwable[0]);
        }
        return ListenableWorker.a.c();
    }
}
