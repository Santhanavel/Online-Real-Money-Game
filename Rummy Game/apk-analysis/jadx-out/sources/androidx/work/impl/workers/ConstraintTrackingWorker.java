package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.j;
import androidx.work.impl.m.c;
import androidx.work.impl.m.d;
import androidx.work.impl.n.p;
import androidx.work.m;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {
    private static final String f = m.f("ConstraintTrkngWrkr");
    private WorkerParameters a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f1872b;
    volatile boolean c;
    androidx.work.impl.utils.futures.b<ListenableWorker.a> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ListenableWorker f1873e;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.e();
        }
    }

    class b implements Runnable {
        final /* synthetic */ p1.c.b.a.a.a a;

        b(p1.c.b.a.a.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.f1872b) {
                if (ConstraintTrackingWorker.this.c) {
                    ConstraintTrackingWorker.this.d();
                } else {
                    ConstraintTrackingWorker.this.d.r(this.a);
                }
            }
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = workerParameters;
        this.f1872b = new Object();
        this.c = false;
        this.d = androidx.work.impl.utils.futures.b.t();
    }

    public WorkDatabase a() {
        return j.s(getApplicationContext()).w();
    }

    @Override // androidx.work.impl.m.c
    public void b(List<String> list) {
        m.c().a(f, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f1872b) {
            this.c = true;
        }
    }

    void c() {
        this.d.p(ListenableWorker.a.a());
    }

    void d() {
        this.d.p(ListenableWorker.a.b());
    }

    void e() {
        String strM = getInputData().m("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(strM)) {
            m.c().b(f, "No worker to delegate to.", new Throwable[0]);
            c();
            return;
        }
        ListenableWorker listenableWorkerB = getWorkerFactory().b(getApplicationContext(), strM, this.a);
        this.f1873e = listenableWorkerB;
        if (listenableWorkerB == null) {
            m.c().a(f, "No worker to delegate to.", new Throwable[0]);
            c();
            return;
        }
        p pVarO = a().J().o(getId().toString());
        if (pVarO == null) {
            c();
            return;
        }
        d dVar = new d(getApplicationContext(), getTaskExecutor(), this);
        dVar.d(Collections.singletonList(pVarO));
        if (!dVar.c(getId().toString())) {
            m.c().a(f, String.format("Constraints not met for delegate %s. Requesting retry.", strM), new Throwable[0]);
            d();
            return;
        }
        m.c().a(f, String.format("Constraints met for delegate %s", strM), new Throwable[0]);
        try {
            p1.c.b.a.a.a<ListenableWorker.a> aVarStartWork = this.f1873e.startWork();
            aVarStartWork.e(new b(aVarStartWork), getBackgroundExecutor());
        } catch (Throwable th) {
            m.c().a(f, String.format("Delegated worker %s threw exception in startWork.", strM), th);
            synchronized (this.f1872b) {
                if (this.c) {
                    m.c().a(f, "Constraints were unmet, Retrying.", new Throwable[0]);
                    d();
                } else {
                    c();
                }
            }
        }
    }

    @Override // androidx.work.impl.m.c
    public void f(List<String> list) {
    }

    @Override // androidx.work.ListenableWorker
    public androidx.work.impl.utils.p.a getTaskExecutor() {
        return j.s(getApplicationContext()).x();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.f1873e;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.f1873e;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.f1873e.stop();
    }

    @Override // androidx.work.ListenableWorker
    public p1.c.b.a.a.a<ListenableWorker.a> startWork() {
        getBackgroundExecutor().execute(new a());
        return this.d;
    }
}
