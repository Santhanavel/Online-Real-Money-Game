package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.n.p;
import androidx.work.impl.utils.k;
import androidx.work.impl.utils.o;
import androidx.work.m;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: DelayMetCommandHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements androidx.work.impl.m.c, androidx.work.impl.b, o.b {
    private static final String j = m.f("DelayMetCommandHandler");
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1771b;
    private final String c;
    private final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.work.impl.m.d f1772e;
    private PowerManager.WakeLock h;
    private boolean i = false;
    private int g = 0;
    private final Object f = new Object();

    d(Context context, int i, String str, e eVar) {
        this.a = context;
        this.f1771b = i;
        this.d = eVar;
        this.c = str;
        this.f1772e = new androidx.work.impl.m.d(this.a, eVar.f(), this);
    }

    private void c() {
        synchronized (this.f) {
            this.f1772e.e();
            this.d.h().c(this.c);
            if (this.h != null && this.h.isHeld()) {
                m.c().a(j, String.format("Releasing wakelock %s for WorkSpec %s", this.h, this.c), new Throwable[0]);
                this.h.release();
            }
        }
    }

    private void g() {
        synchronized (this.f) {
            if (this.g < 2) {
                this.g = 2;
                m.c().a(j, String.format("Stopping work for WorkSpec %s", this.c), new Throwable[0]);
                this.d.k(new e.b(this.d, b.g(this.a, this.c), this.f1771b));
                if (this.d.e().g(this.c)) {
                    m.c().a(j, String.format("WorkSpec %s needs to be rescheduled", this.c), new Throwable[0]);
                    this.d.k(new e.b(this.d, b.f(this.a, this.c), this.f1771b));
                } else {
                    m.c().a(j, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.c), new Throwable[0]);
                }
            } else {
                m.c().a(j, String.format("Already stopped work for %s", this.c), new Throwable[0]);
            }
        }
    }

    @Override // androidx.work.impl.utils.o.b
    public void a(String str) {
        m.c().a(j, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        g();
    }

    @Override // androidx.work.impl.m.c
    public void b(List<String> list) {
        g();
    }

    @Override // androidx.work.impl.b
    public void d(String str, boolean z) {
        m.c().a(j, String.format("onExecuted %s, %s", str, Boolean.valueOf(z)), new Throwable[0]);
        c();
        if (z) {
            Intent intentF = b.f(this.a, this.c);
            e eVar = this.d;
            eVar.k(new e.b(eVar, intentF, this.f1771b));
        }
        if (this.i) {
            Intent intentA = b.a(this.a);
            e eVar2 = this.d;
            eVar2.k(new e.b(eVar2, intentA, this.f1771b));
        }
    }

    void e() {
        this.h = k.b(this.a, String.format("%s (%s)", this.c, Integer.valueOf(this.f1771b)));
        m.c().a(j, String.format("Acquiring wakelock %s for WorkSpec %s", this.h, this.c), new Throwable[0]);
        this.h.acquire();
        p pVarO = this.d.g().w().J().o(this.c);
        if (pVarO == null) {
            g();
            return;
        }
        boolean zB = pVarO.b();
        this.i = zB;
        if (zB) {
            this.f1772e.d(Collections.singletonList(pVarO));
        } else {
            m.c().a(j, String.format("No constraints for %s", this.c), new Throwable[0]);
            f(Collections.singletonList(this.c));
        }
    }

    @Override // androidx.work.impl.m.c
    public void f(List<String> list) {
        if (list.contains(this.c)) {
            synchronized (this.f) {
                if (this.g == 0) {
                    this.g = 1;
                    m.c().a(j, String.format("onAllConstraintsMet for %s", this.c), new Throwable[0]);
                    if (this.d.e().j(this.c)) {
                        this.d.h().b(this.c, 600000L, this);
                    } else {
                        c();
                    }
                } else {
                    m.c().a(j, String.format("Already started work for %s", this.c), new Throwable[0]);
                }
            }
        }
    }
}
