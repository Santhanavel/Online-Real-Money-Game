package androidx.work.impl.l.a;

import androidx.work.impl.n.p;
import androidx.work.m;
import androidx.work.r;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DelayedWorkTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    static final String d = m.f("DelayedWorkTracker");
    final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f1806b;
    private final Map<String, Runnable> c = new HashMap();

    /* JADX INFO: renamed from: androidx.work.impl.l.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DelayedWorkTracker.java */
    class RunnableC0092a implements Runnable {
        final /* synthetic */ p a;

        RunnableC0092a(p pVar) {
            this.a = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.c().a(a.d, String.format("Scheduling work %s", this.a.a), new Throwable[0]);
            a.this.a.a(this.a);
        }
    }

    public a(b bVar, r rVar) {
        this.a = bVar;
        this.f1806b = rVar;
    }

    public void a(p pVar) {
        Runnable runnableRemove = this.c.remove(pVar.a);
        if (runnableRemove != null) {
            this.f1806b.b(runnableRemove);
        }
        RunnableC0092a runnableC0092a = new RunnableC0092a(pVar);
        this.c.put(pVar.a, runnableC0092a);
        this.f1806b.a(pVar.a() - System.currentTimeMillis(), runnableC0092a);
    }

    public void b(String str) {
        Runnable runnableRemove = this.c.remove(str);
        if (runnableRemove != null) {
            this.f1806b.b(runnableRemove);
        }
    }
}
