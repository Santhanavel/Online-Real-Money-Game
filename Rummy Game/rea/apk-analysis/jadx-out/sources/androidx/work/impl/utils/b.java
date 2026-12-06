package androidx.work.impl.utils;

import android.os.Build;
import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.n.p;
import androidx.work.impl.n.q;
import androidx.work.impl.n.s;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: EnqueueRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {
    private static final String c = androidx.work.m.f("EnqueueRunnable");
    private final androidx.work.impl.g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.c f1843b = new androidx.work.impl.c();

    public b(androidx.work.impl.g gVar) {
        this.a = gVar;
    }

    private static boolean b(androidx.work.impl.g gVar) {
        boolean zC = c(gVar.i(), gVar.h(), (String[]) androidx.work.impl.g.n(gVar).toArray(new String[0]), gVar.f(), gVar.d());
        gVar.m();
        return zC;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x019b  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0 A[LOOP:4: B:122:0x01be->B:123:0x01c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x01e5 A[LOOP:5: B:125:0x01df->B:127:0x01e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:144:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0150 A[PHI: r1 r9 r12 r13 r14
  0x0150: PHI (r1v1 java.lang.String[]) = (r1v0 java.lang.String[]), (r1v0 java.lang.String[]), (r1v4 java.lang.String[]) binds: [B:32:0x006c, B:34:0x007a, B:88:0x014f] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r9v2 boolean) = (r9v1 boolean), (r9v1 boolean), (r9v7 boolean) binds: [B:32:0x006c, B:34:0x007a, B:88:0x014f] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r12v2 boolean) = (r12v1 boolean), (r12v1 boolean), (r12v4 boolean) binds: [B:32:0x006c, B:34:0x007a, B:88:0x014f] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v5 boolean) binds: [B:32:0x006c, B:34:0x007a, B:88:0x014f] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r14v2 boolean) = (r14v1 boolean), (r14v1 boolean), (r14v5 boolean) binds: [B:32:0x006c, B:34:0x007a, B:88:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:121:0x01bc, please report this as an issue */
    private static boolean c(androidx.work.impl.j jVar, List<? extends u> list, String[] strArr, String str, ExistingWorkPolicy existingWorkPolicy) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        Iterator<String> it;
        int i2;
        boolean z5;
        androidx.work.impl.j jVar2 = jVar;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabaseW = jVar.w();
        boolean z6 = strArr2 != null && strArr2.length > 0;
        if (z6) {
            z = true;
            z2 = false;
            z3 = false;
            for (String str2 : strArr2) {
                p pVarO = workDatabaseW.J().o(str2);
                if (pVarO == null) {
                    androidx.work.m.c().b(c, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    return false;
                }
                WorkInfo$State workInfo$State = pVarO.f1830b;
                z &= workInfo$State == WorkInfo$State.SUCCEEDED;
                if (workInfo$State == WorkInfo$State.FAILED) {
                    z3 = true;
                } else if (workInfo$State == WorkInfo$State.CANCELLED) {
                    z2 = true;
                }
            }
        } else {
            z = true;
            z2 = false;
            z3 = false;
        }
        boolean z7 = !TextUtils.isEmpty(str);
        if (z7 && !z6) {
            List<p.a> listE = workDatabaseW.J().e(str);
            if (listE.isEmpty()) {
                z4 = false;
            } else if (existingWorkPolicy == ExistingWorkPolicy.APPEND || existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE) {
                androidx.work.impl.n.b bVarB = workDatabaseW.B();
                List arrayList = new ArrayList();
                for (p.a aVar : listE) {
                    if (!bVarB.d(aVar.a)) {
                        boolean z8 = (aVar.f1832b == WorkInfo$State.SUCCEEDED) & z;
                        WorkInfo$State workInfo$State2 = aVar.f1832b;
                        if (workInfo$State2 == WorkInfo$State.FAILED) {
                            z3 = true;
                        } else if (workInfo$State2 == WorkInfo$State.CANCELLED) {
                            z2 = true;
                        }
                        arrayList.add(aVar.a);
                        z = z8;
                    }
                    bVarB = bVarB;
                }
                if (existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE && (z2 || z3)) {
                    q qVarJ = workDatabaseW.J();
                    Iterator<p.a> it2 = qVarJ.e(str).iterator();
                    while (it2.hasNext()) {
                        qVarJ.a(it2.next().a);
                    }
                    arrayList = Collections.emptyList();
                    z5 = false;
                    z2 = false;
                } else {
                    z5 = z3;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z6 = strArr2.length > 0;
                z3 = z5;
                z4 = false;
            } else {
                if (existingWorkPolicy == ExistingWorkPolicy.KEEP) {
                    Iterator<p.a> it3 = listE.iterator();
                    while (it3.hasNext()) {
                        WorkInfo$State workInfo$State3 = it3.next().f1832b;
                        if (workInfo$State3 == WorkInfo$State.ENQUEUED || workInfo$State3 == WorkInfo$State.RUNNING) {
                            return false;
                        }
                    }
                }
                a.c(str, jVar2, false).run();
                q qVarJ2 = workDatabaseW.J();
                Iterator<p.a> it4 = listE.iterator();
                while (it4.hasNext()) {
                    qVarJ2.a(it4.next().a);
                }
                z4 = true;
            }
        } else {
            z4 = false;
        }
        for (u uVar : list) {
            p pVarC = uVar.c();
            if (!z6 || z) {
                if (pVarC.d()) {
                    pVarC.n = 0L;
                } else {
                    pVarC.n = jCurrentTimeMillis;
                }
                i = Build.VERSION.SDK_INT;
                if (i < 23 && i <= 25) {
                    g(pVarC);
                } else if (Build.VERSION.SDK_INT <= 22 && h(jVar2, "androidx.work.impl.background.gcm.GcmScheduler")) {
                    g(pVarC);
                }
                if (pVarC.f1830b == WorkInfo$State.ENQUEUED) {
                    z4 = true;
                }
                workDatabaseW.J().h(pVarC);
                if (z6) {
                    for (String str3 : strArr2) {
                        workDatabaseW.B().a(new androidx.work.impl.n.a(uVar.a(), str3));
                    }
                }
                it = uVar.b().iterator();
                while (it.hasNext()) {
                    workDatabaseW.K().a(new s(it.next(), uVar.a()));
                }
                if (z7) {
                    workDatabaseW.H().a(new androidx.work.impl.n.j(str, uVar.a()));
                }
                jVar2 = jVar;
                jCurrentTimeMillis = jCurrentTimeMillis;
            } else if (z3) {
                pVarC.f1830b = WorkInfo$State.FAILED;
            } else if (z2) {
                pVarC.f1830b = WorkInfo$State.CANCELLED;
            } else {
                pVarC.f1830b = WorkInfo$State.BLOCKED;
            }
            i = Build.VERSION.SDK_INT;
            if (i < 23) {
                if (Build.VERSION.SDK_INT <= 22) {
                    g(pVarC);
                }
            } else if (Build.VERSION.SDK_INT <= 22) {
                g(pVarC);
            }
            if (pVarC.f1830b == WorkInfo$State.ENQUEUED) {
                z4 = true;
            }
            workDatabaseW.J().h(pVarC);
            if (z6) {
                while (i2 < r4) {
                    workDatabaseW.B().a(new androidx.work.impl.n.a(uVar.a(), str3));
                }
            }
            it = uVar.b().iterator();
            while (it.hasNext()) {
                workDatabaseW.K().a(new s(it.next(), uVar.a()));
            }
            if (z7) {
                workDatabaseW.H().a(new androidx.work.impl.n.j(str, uVar.a()));
            }
            jVar2 = jVar;
            jCurrentTimeMillis = jCurrentTimeMillis;
        }
        return z4;
    }

    private static boolean e(androidx.work.impl.g gVar) {
        List<androidx.work.impl.g> listG = gVar.g();
        boolean z = false;
        if (listG != null) {
            boolean zE = false;
            for (androidx.work.impl.g gVar2 : listG) {
                if (gVar2.l()) {
                    androidx.work.m.c().h(c, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", gVar2.e())), new Throwable[0]);
                } else {
                    zE |= e(gVar2);
                }
            }
            z = zE;
        }
        return b(gVar) | z;
    }

    private static void g(p pVar) {
        androidx.work.b bVar = pVar.j;
        String str = pVar.c;
        if (str.equals(ConstraintTrackingWorker.class.getName())) {
            return;
        }
        if (bVar.f() || bVar.i()) {
            androidx.work.d.a aVar = new androidx.work.d.a();
            aVar.c(pVar.f1831e);
            aVar.g("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
            pVar.c = ConstraintTrackingWorker.class.getName();
            pVar.f1831e = aVar.a();
        }
    }

    private static boolean h(androidx.work.impl.j jVar, String str) {
        try {
            Class<?> cls = Class.forName(str);
            Iterator<androidx.work.impl.e> it = jVar.v().iterator();
            while (it.hasNext()) {
                if (cls.isAssignableFrom(it.next().getClass())) {
                    return true;
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        return false;
    }

    public boolean a() {
        WorkDatabase workDatabaseW = this.a.i().w();
        workDatabaseW.c();
        try {
            boolean zE = e(this.a);
            workDatabaseW.y();
            return zE;
        } finally {
            workDatabaseW.g();
        }
    }

    public androidx.work.o d() {
        return this.f1843b;
    }

    public void f() {
        androidx.work.impl.j jVarI = this.a.i();
        androidx.work.impl.f.b(jVarI.q(), jVarI.w(), jVarI.v());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a.j()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.a));
            }
            if (a()) {
                d.a(this.a.i().p(), RescheduleReceiver.class, true);
                f();
            }
            this.f1843b.a(androidx.work.o.a);
        } catch (Throwable th) {
            this.f1843b.a(new androidx.work.o.b.a(th));
        }
    }
}
