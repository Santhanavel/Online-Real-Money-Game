package androidx.work.impl.utils;

import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.n.q;

/* JADX INFO: compiled from: StopWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements Runnable {
    private static final String d = androidx.work.m.f("StopWorkRunnable");
    private final androidx.work.impl.j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1857b;
    private final boolean c;

    public j(androidx.work.impl.j jVar, String str, boolean z) {
        this.a = jVar;
        this.f1857b = str;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zO;
        WorkDatabase workDatabaseW = this.a.w();
        androidx.work.impl.d dVarU = this.a.u();
        q qVarJ = workDatabaseW.J();
        workDatabaseW.c();
        try {
            boolean zH = dVarU.h(this.f1857b);
            if (this.c) {
                zO = this.a.u().n(this.f1857b);
            } else {
                if (!zH && qVarJ.n(this.f1857b) == WorkInfo$State.RUNNING) {
                    qVarJ.b(WorkInfo$State.ENQUEUED, this.f1857b);
                }
                zO = this.a.u().o(this.f1857b);
            }
            androidx.work.m.c().a(d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f1857b, Boolean.valueOf(zO)), new Throwable[0]);
            workDatabaseW.y();
        } finally {
            workDatabaseW.g();
        }
    }
}
