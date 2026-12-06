package androidx.work.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkInfo$State;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.n.p;
import androidx.work.impl.n.q;
import androidx.work.impl.n.t;
import androidx.work.impl.utils.l;
import androidx.work.impl.utils.n;
import androidx.work.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: WorkerWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f1799t = m.f("WorkerWrapper");
    Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1800b;
    private List<e> c;
    private WorkerParameters.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    p f1801e;
    ListenableWorker f;
    androidx.work.impl.utils.p.a g;
    private androidx.work.a i;
    private androidx.work.impl.foreground.a j;
    private WorkDatabase k;
    private q l;
    private androidx.work.impl.n.b m;
    private t n;
    private List<String> o;
    private String p;
    private volatile boolean s;
    ListenableWorker.a h = ListenableWorker.a.a();
    androidx.work.impl.utils.futures.b<Boolean> q = androidx.work.impl.utils.futures.b.t();
    p1.c.b.a.a.a<ListenableWorker.a> r = null;

    /* JADX INFO: compiled from: WorkerWrapper.java */
    class a implements Runnable {
        final /* synthetic */ p1.c.b.a.a.a a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.b f1802b;

        a(p1.c.b.a.a.a aVar, androidx.work.impl.utils.futures.b bVar) {
            this.a = aVar;
            this.f1802b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.get();
                m.c().a(k.f1799t, String.format("Starting work for %s", k.this.f1801e.c), new Throwable[0]);
                k.this.r = k.this.f.startWork();
                this.f1802b.r(k.this.r);
            } catch (Throwable th) {
                this.f1802b.q(th);
            }
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.java */
    class b implements Runnable {
        final /* synthetic */ androidx.work.impl.utils.futures.b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1803b;

        b(androidx.work.impl.utils.futures.b bVar, String str) {
            this.a = bVar;
            this.f1803b = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            try {
                try {
                    ListenableWorker.a aVar = (ListenableWorker.a) this.a.get();
                    if (aVar == null) {
                        m.c().b(k.f1799t, String.format("%s returned a null result. Treating it as a failure.", k.this.f1801e.c), new Throwable[0]);
                    } else {
                        m.c().a(k.f1799t, String.format("%s returned a %s result.", k.this.f1801e.c, aVar), new Throwable[0]);
                        k.this.h = aVar;
                    }
                } catch (InterruptedException e2) {
                    e = e2;
                    m.c().b(k.f1799t, String.format("%s failed because it threw an exception/error", this.f1803b), e);
                } catch (CancellationException e3) {
                    m.c().d(k.f1799t, String.format("%s was cancelled", this.f1803b), e3);
                } catch (ExecutionException e4) {
                    e = e4;
                    m.c().b(k.f1799t, String.format("%s failed because it threw an exception/error", this.f1803b), e);
                }
                k.this.f();
            } catch (Throwable th) {
                k.this.f();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.java */
    public static class c {
        Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ListenableWorker f1804b;
        androidx.work.impl.foreground.a c;
        androidx.work.impl.utils.p.a d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.work.a f1805e;
        WorkDatabase f;
        String g;
        List<e> h;
        WorkerParameters.a i = new WorkerParameters.a();

        public c(Context context, androidx.work.a aVar, androidx.work.impl.utils.p.a aVar2, androidx.work.impl.foreground.a aVar3, WorkDatabase workDatabase, String str) {
            this.a = context.getApplicationContext();
            this.d = aVar2;
            this.c = aVar3;
            this.f1805e = aVar;
            this.f = workDatabase;
            this.g = str;
        }

        public k a() {
            return new k(this);
        }

        public c b(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.i = aVar;
            }
            return this;
        }

        public c c(List<e> list) {
            this.h = list;
            return this;
        }
    }

    k(c cVar) {
        this.a = cVar.a;
        this.g = cVar.d;
        this.j = cVar.c;
        this.f1800b = cVar.g;
        this.c = cVar.h;
        this.d = cVar.i;
        this.f = cVar.f1804b;
        this.i = cVar.f1805e;
        WorkDatabase workDatabase = cVar.f;
        this.k = workDatabase;
        this.l = workDatabase.J();
        this.m = this.k.B();
        this.n = this.k.K();
    }

    private String a(List<String> list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.f1800b);
        sb.append(", tags={ ");
        boolean z = true;
        for (String str : list) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        return sb.toString();
    }

    private void c(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            m.c().d(f1799t, String.format("Worker result SUCCESS for %s", this.p), new Throwable[0]);
            if (this.f1801e.d()) {
                h();
                return;
            } else {
                m();
                return;
            }
        }
        if (aVar instanceof ListenableWorker.a.b) {
            m.c().d(f1799t, String.format("Worker result RETRY for %s", this.p), new Throwable[0]);
            g();
            return;
        }
        m.c().d(f1799t, String.format("Worker result FAILURE for %s", this.p), new Throwable[0]);
        if (this.f1801e.d()) {
            h();
        } else {
            l();
        }
    }

    private void e(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.l.n(str2) != WorkInfo$State.CANCELLED) {
                this.l.b(WorkInfo$State.FAILED, str2);
            }
            linkedList.addAll(this.m.b(str2));
        }
    }

    private void g() {
        this.k.c();
        try {
            this.l.b(WorkInfo$State.ENQUEUED, this.f1800b);
            this.l.t(this.f1800b, System.currentTimeMillis());
            this.l.d(this.f1800b, -1L);
            this.k.y();
        } finally {
            this.k.g();
            i(true);
        }
    }

    private void h() {
        this.k.c();
        try {
            this.l.t(this.f1800b, System.currentTimeMillis());
            this.l.b(WorkInfo$State.ENQUEUED, this.f1800b);
            this.l.p(this.f1800b);
            this.l.d(this.f1800b, -1L);
            this.k.y();
        } finally {
            this.k.g();
            i(false);
        }
    }

    private void i(boolean z) {
        this.k.c();
        try {
            if (!this.k.J().l()) {
                androidx.work.impl.utils.d.a(this.a, RescheduleReceiver.class, false);
            }
            if (z) {
                this.l.b(WorkInfo$State.ENQUEUED, this.f1800b);
                this.l.d(this.f1800b, -1L);
            }
            if (this.f1801e != null && this.f != null && this.f.isRunInForeground()) {
                this.j.b(this.f1800b);
            }
            this.k.y();
            this.k.g();
            this.q.p(Boolean.valueOf(z));
        } catch (Throwable th) {
            this.k.g();
            throw th;
        }
    }

    private void j() {
        WorkInfo$State workInfo$StateN = this.l.n(this.f1800b);
        if (workInfo$StateN == WorkInfo$State.RUNNING) {
            m.c().a(f1799t, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f1800b), new Throwable[0]);
            i(true);
        } else {
            m.c().a(f1799t, String.format("Status for %s is %s; not doing any work", this.f1800b, workInfo$StateN), new Throwable[0]);
            i(false);
        }
    }

    private void k() {
        androidx.work.d dVarB;
        if (n()) {
            return;
        }
        this.k.c();
        try {
            p pVarO = this.l.o(this.f1800b);
            this.f1801e = pVarO;
            if (pVarO == null) {
                m.c().b(f1799t, String.format("Didn't find WorkSpec for id %s", this.f1800b), new Throwable[0]);
                i(false);
                this.k.y();
                this.k.g();
                return;
            }
            if (pVarO.f1830b != WorkInfo$State.ENQUEUED) {
                j();
                this.k.y();
                m.c().a(f1799t, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f1801e.c), new Throwable[0]);
                this.k.g();
                return;
            }
            if (pVarO.d() || this.f1801e.c()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!(this.f1801e.n == 0) && jCurrentTimeMillis < this.f1801e.a()) {
                    m.c().a(f1799t, String.format("Delaying execution for %s because it is being executed before schedule.", this.f1801e.c), new Throwable[0]);
                    i(true);
                    this.k.y();
                    this.k.g();
                    return;
                }
            }
            this.k.y();
            this.k.g();
            if (this.f1801e.d()) {
                dVarB = this.f1801e.f1831e;
            } else {
                androidx.work.h hVarB = this.i.f().b(this.f1801e.d);
                if (hVarB == null) {
                    m.c().b(f1799t, String.format("Could not create Input Merger %s", this.f1801e.d), new Throwable[0]);
                    l();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f1801e.f1831e);
                    arrayList.addAll(this.l.r(this.f1800b));
                    dVarB = hVarB.b(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f1800b), dVarB, this.o, this.d, this.f1801e.k, this.i.e(), this.g, this.i.m(), new n(this.k, this.g), new androidx.work.impl.utils.m(this.k, this.j, this.g));
            if (this.f == null) {
                this.f = this.i.m().b(this.a, this.f1801e.c, workerParameters);
            }
            ListenableWorker listenableWorker = this.f;
            if (listenableWorker == null) {
                m.c().b(f1799t, String.format("Could not create Worker %s", this.f1801e.c), new Throwable[0]);
                l();
                return;
            }
            if (listenableWorker.isUsed()) {
                m.c().b(f1799t, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f1801e.c), new Throwable[0]);
                l();
                return;
            }
            this.f.setUsed();
            if (!o()) {
                j();
                return;
            }
            if (n()) {
                return;
            }
            androidx.work.impl.utils.futures.b bVarT = androidx.work.impl.utils.futures.b.t();
            l lVar = new l(this.a, this.f1801e, this.f, workerParameters.b(), this.g);
            this.g.a().execute(lVar);
            p1.c.b.a.a.a<Void> aVarA = lVar.a();
            aVarA.e(new a(aVarA, bVarT), this.g.a());
            bVarT.e(new b(bVarT, this.p), this.g.c());
        } catch (Throwable th) {
            this.k.g();
            throw th;
        }
    }

    private void m() {
        this.k.c();
        try {
            this.l.b(WorkInfo$State.SUCCEEDED, this.f1800b);
            this.l.j(this.f1800b, ((ListenableWorker.a.c) this.h).e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.m.b(this.f1800b)) {
                if (this.l.n(str) == WorkInfo$State.BLOCKED && this.m.c(str)) {
                    m.c().d(f1799t, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.l.b(WorkInfo$State.ENQUEUED, str);
                    this.l.t(str, jCurrentTimeMillis);
                }
            }
            this.k.y();
        } finally {
            this.k.g();
            i(false);
        }
    }

    private boolean n() {
        if (!this.s) {
            return false;
        }
        m.c().a(f1799t, String.format("Work interrupted for %s", this.p), new Throwable[0]);
        WorkInfo$State workInfo$StateN = this.l.n(this.f1800b);
        if (workInfo$StateN == null) {
            i(false);
        } else {
            i(!workInfo$StateN.isFinished());
        }
        return true;
    }

    private boolean o() {
        this.k.c();
        try {
            boolean z = true;
            if (this.l.n(this.f1800b) == WorkInfo$State.ENQUEUED) {
                this.l.b(WorkInfo$State.RUNNING, this.f1800b);
                this.l.s(this.f1800b);
            } else {
                z = false;
            }
            this.k.y();
            return z;
        } finally {
            this.k.g();
        }
    }

    public p1.c.b.a.a.a<Boolean> b() {
        return this.q;
    }

    public void d() {
        boolean zIsDone;
        this.s = true;
        n();
        p1.c.b.a.a.a<ListenableWorker.a> aVar = this.r;
        if (aVar != null) {
            zIsDone = aVar.isDone();
            this.r.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = this.f;
        if (listenableWorker == null || zIsDone) {
            m.c().a(f1799t, String.format("WorkSpec %s is already done. Not interrupting.", this.f1801e), new Throwable[0]);
        } else {
            listenableWorker.stop();
        }
    }

    void f() {
        if (!n()) {
            this.k.c();
            try {
                WorkInfo$State workInfo$StateN = this.l.n(this.f1800b);
                this.k.I().a(this.f1800b);
                if (workInfo$StateN == null) {
                    i(false);
                } else if (workInfo$StateN == WorkInfo$State.RUNNING) {
                    c(this.h);
                } else if (!workInfo$StateN.isFinished()) {
                    g();
                }
                this.k.y();
                this.k.g();
            } catch (Throwable th) {
                this.k.g();
                throw th;
            }
        }
        List<e> list = this.c;
        if (list != null) {
            Iterator<e> it = list.iterator();
            while (it.hasNext()) {
                it.next().e(this.f1800b);
            }
            f.b(this.i, this.k, this.c);
        }
    }

    void l() {
        this.k.c();
        try {
            e(this.f1800b);
            this.l.j(this.f1800b, ((ListenableWorker.a.C0087a) this.h).e());
            this.k.y();
        } finally {
            this.k.g();
            i(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List<String> listB = this.n.b(this.f1800b);
        this.o = listB;
        this.p = a(listB);
        k();
    }
}
