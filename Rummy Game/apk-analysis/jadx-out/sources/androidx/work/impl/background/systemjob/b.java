package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.e;
import androidx.work.impl.j;
import androidx.work.impl.n.g;
import androidx.work.impl.n.p;
import androidx.work.impl.n.q;
import androidx.work.impl.utils.c;
import androidx.work.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: SystemJobScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f1779e = m.f("SystemJobScheduler");
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JobScheduler f1780b;
    private final j c;
    private final a d;

    public b(Context context, j jVar) {
        this(context, jVar, (JobScheduler) context.getSystemService("jobscheduler"), new a(context));
    }

    public static void b(Context context) {
        List<JobInfo> listG;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listG = g(context, jobScheduler)) == null || listG.isEmpty()) {
            return;
        }
        Iterator<JobInfo> it = listG.iterator();
        while (it.hasNext()) {
            d(jobScheduler, it.next().getId());
        }
    }

    private static void d(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            m.c().b(f1779e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    private static List<Integer> f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listG) {
            if (str.equals(h(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    private static List<JobInfo> g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            m.c().b(f1779e, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static String h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, j jVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listG = g(context, jobScheduler);
        List<String> listA = jVar.w().G().a();
        boolean z = false;
        HashSet hashSet = new HashSet(listG != null ? listG.size() : 0);
        if (listG != null && !listG.isEmpty()) {
            for (JobInfo jobInfo : listG) {
                String strH = h(jobInfo);
                if (TextUtils.isEmpty(strH)) {
                    d(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(strH);
                }
            }
        }
        Iterator<String> it = listA.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(it.next())) {
                m.c().a(f1779e, "Reconciling jobs", new Throwable[0]);
                z = true;
                break;
            }
        }
        if (z) {
            WorkDatabase workDatabaseW = jVar.w();
            workDatabaseW.c();
            try {
                q qVarJ = workDatabaseW.J();
                Iterator<String> it2 = listA.iterator();
                while (it2.hasNext()) {
                    qVarJ.d(it2.next(), -1L);
                }
                workDatabaseW.y();
            } finally {
                workDatabaseW.g();
            }
        }
        return z;
    }

    @Override // androidx.work.impl.e
    public void a(p... pVarArr) {
        List<Integer> listF;
        WorkDatabase workDatabaseW = this.c.w();
        c cVar = new c(workDatabaseW);
        for (p pVar : pVarArr) {
            workDatabaseW.c();
            try {
                p pVarO = workDatabaseW.J().o(pVar.a);
                if (pVarO == null) {
                    m.c().h(f1779e, "Skipping scheduling " + pVar.a + " because it's no longer in the DB", new Throwable[0]);
                    workDatabaseW.y();
                } else if (pVarO.f1830b != WorkInfo$State.ENQUEUED) {
                    m.c().h(f1779e, "Skipping scheduling " + pVar.a + " because it is no longer enqueued", new Throwable[0]);
                    workDatabaseW.y();
                } else {
                    g gVarC = workDatabaseW.G().c(pVar.a);
                    int iD = gVarC != null ? gVarC.f1824b : cVar.d(this.c.q().i(), this.c.q().g());
                    if (gVarC == null) {
                        this.c.w().G().b(new g(pVar.a, iD));
                    }
                    j(pVar, iD);
                    if (Build.VERSION.SDK_INT == 23 && (listF = f(this.a, this.f1780b, pVar.a)) != null) {
                        int iIndexOf = listF.indexOf(Integer.valueOf(iD));
                        if (iIndexOf >= 0) {
                            listF.remove(iIndexOf);
                        }
                        j(pVar, !listF.isEmpty() ? listF.get(0).intValue() : cVar.d(this.c.q().i(), this.c.q().g()));
                    }
                    workDatabaseW.y();
                }
                workDatabaseW.g();
            } catch (Throwable th) {
                workDatabaseW.g();
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.e
    public boolean c() {
        return true;
    }

    @Override // androidx.work.impl.e
    public void e(String str) {
        List<Integer> listF = f(this.a, this.f1780b, str);
        if (listF == null || listF.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listF.iterator();
        while (it.hasNext()) {
            d(this.f1780b, it.next().intValue());
        }
        this.c.w().G().d(str);
    }

    public void j(p pVar, int i) {
        JobInfo jobInfoA = this.d.a(pVar, i);
        m.c().a(f1779e, String.format("Scheduling work ID %s Job ID %s", pVar.a, Integer.valueOf(i)), new Throwable[0]);
        try {
            if (this.f1780b.schedule(jobInfoA) == 0) {
                m.c().h(f1779e, String.format("Unable to schedule work ID %s", pVar.a), new Throwable[0]);
                if (pVar.q && pVar.r == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    pVar.q = false;
                    m.c().a(f1779e, String.format("Scheduling a non-expedited job (work ID %s)", pVar.a), new Throwable[0]);
                    j(pVar, i);
                }
            }
        } catch (IllegalStateException e2) {
            List<JobInfo> listG = g(this.a, this.f1780b);
            String str = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listG != null ? listG.size() : 0), Integer.valueOf(this.c.w().J().i().size()), Integer.valueOf(this.c.q().h()));
            m.c().b(f1779e, str, new Throwable[0]);
            throw new IllegalStateException(str, e2);
        } catch (Throwable th) {
            m.c().b(f1779e, String.format("Unable to schedule %s", pVar), th);
        }
    }

    public b(Context context, j jVar, JobScheduler jobScheduler, a aVar) {
        this.a = context;
        this.c = jVar;
        this.f1780b = jobScheduler;
        this.d = aVar;
    }
}
