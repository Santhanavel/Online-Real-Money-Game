package androidx.work.impl.l.a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.WorkInfo$State;
import androidx.work.impl.e;
import androidx.work.impl.j;
import androidx.work.impl.m.c;
import androidx.work.impl.m.d;
import androidx.work.impl.n.p;
import androidx.work.impl.utils.f;
import androidx.work.m;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: GreedyScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements e, c, androidx.work.impl.b {
    private static final String i = m.f("GreedyScheduler");
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f1808b;
    private final d c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f1809e;
    private boolean f;
    Boolean h;
    private final Set<p> d = new HashSet();
    private final Object g = new Object();

    public b(Context context, androidx.work.a aVar, androidx.work.impl.utils.p.a aVar2, j jVar) {
        this.a = context;
        this.f1808b = jVar;
        this.c = new d(context, aVar2, this);
        this.f1809e = new a(this, aVar.k());
    }

    private void g() {
        this.h = Boolean.valueOf(f.b(this.a, this.f1808b.q()));
    }

    private void h() {
        if (this.f) {
            return;
        }
        this.f1808b.u().c(this);
        this.f = true;
    }

    private void i(String str) {
        synchronized (this.g) {
            for (p pVar : this.d) {
                if (pVar.a.equals(str)) {
                    m.c().a(i, String.format("Stopping tracking for %s", str), new Throwable[0]);
                    this.d.remove(pVar);
                    this.c.d(this.d);
                    break;
                }
            }
        }
    }

    @Override // androidx.work.impl.e
    public void a(p... pVarArr) {
        if (this.h == null) {
            g();
        }
        if (!this.h.booleanValue()) {
            m.c().d(i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (p pVar : pVarArr) {
            long jA = pVar.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (pVar.f1830b == WorkInfo$State.ENQUEUED) {
                if (jCurrentTimeMillis < jA) {
                    a aVar = this.f1809e;
                    if (aVar != null) {
                        aVar.a(pVar);
                    }
                } else if (!pVar.b()) {
                    m.c().a(i, String.format("Starting work for %s", pVar.a), new Throwable[0]);
                    this.f1808b.C(pVar.a);
                } else if (Build.VERSION.SDK_INT >= 23 && pVar.j.h()) {
                    m.c().a(i, String.format("Ignoring WorkSpec %s, Requires device idle.", pVar), new Throwable[0]);
                } else if (Build.VERSION.SDK_INT < 24 || !pVar.j.e()) {
                    hashSet.add(pVar);
                    hashSet2.add(pVar.a);
                } else {
                    m.c().a(i, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", pVar), new Throwable[0]);
                }
            }
        }
        synchronized (this.g) {
            if (!hashSet.isEmpty()) {
                m.c().a(i, String.format("Starting tracking for [%s]", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, hashSet2)), new Throwable[0]);
                this.d.addAll(hashSet);
                this.c.d(this.d);
            }
        }
    }

    @Override // androidx.work.impl.m.c
    public void b(List<String> list) {
        for (String str : list) {
            m.c().a(i, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f1808b.F(str);
        }
    }

    @Override // androidx.work.impl.e
    public boolean c() {
        return false;
    }

    @Override // androidx.work.impl.b
    public void d(String str, boolean z) {
        i(str);
    }

    @Override // androidx.work.impl.e
    public void e(String str) {
        if (this.h == null) {
            g();
        }
        if (!this.h.booleanValue()) {
            m.c().d(i, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        h();
        m.c().a(i, String.format("Cancelling work ID %s", str), new Throwable[0]);
        a aVar = this.f1809e;
        if (aVar != null) {
            aVar.b(str);
        }
        this.f1808b.F(str);
    }

    @Override // androidx.work.impl.m.c
    public void f(List<String> list) {
        for (String str : list) {
            m.c().a(i, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f1808b.C(str);
        }
    }
}
