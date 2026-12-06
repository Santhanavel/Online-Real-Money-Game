package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.n.p;
import androidx.work.q;
import java.util.UUID;

/* JADX INFO: compiled from: WorkProgressUpdater.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements q {
    static final String c = androidx.work.m.f("WorkProgressUpdater");
    final WorkDatabase a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.work.impl.utils.p.a f1866b;

    /* JADX INFO: compiled from: WorkProgressUpdater.java */
    class a implements Runnable {
        final /* synthetic */ UUID a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.d f1867b;
        final /* synthetic */ androidx.work.impl.utils.futures.b c;

        a(UUID uuid, androidx.work.d dVar, androidx.work.impl.utils.futures.b bVar) {
            this.a = uuid;
            this.f1867b = dVar;
            this.c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            String string = this.a.toString();
            androidx.work.m.c().a(n.c, String.format("Updating progress for %s (%s)", this.a, this.f1867b), new Throwable[0]);
            n.this.a.c();
            try {
                p pVarO = n.this.a.J().o(string);
                if (pVarO == null) {
                    throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                if (pVarO.f1830b == WorkInfo$State.RUNNING) {
                    n.this.a.I().c(new androidx.work.impl.n.m(string, this.f1867b));
                } else {
                    androidx.work.m.c().h(n.c, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", string), new Throwable[0]);
                }
                this.c.p(null);
                n.this.a.y();
            } catch (Throwable th) {
                try {
                    androidx.work.m.c().b(n.c, "Error updating Worker progress", th);
                    this.c.q(th);
                } finally {
                    n.this.a.g();
                }
            }
        }
    }

    public n(WorkDatabase workDatabase, androidx.work.impl.utils.p.a aVar) {
        this.a = workDatabase;
        this.f1866b = aVar;
    }

    @Override // androidx.work.q
    public p1.c.b.a.a.a<Void> a(Context context, UUID uuid, androidx.work.d dVar) {
        androidx.work.impl.utils.futures.b bVarT = androidx.work.impl.utils.futures.b.t();
        this.f1866b.b(new a(uuid, dVar, bVarT));
        return bVarT;
    }
}
