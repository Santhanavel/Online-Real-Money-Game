package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.work.impl.n.p;
import androidx.work.m;

/* JADX INFO: compiled from: SystemAlarmScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements androidx.work.impl.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1776b = m.f("SystemAlarmScheduler");
    private final Context a;

    public f(Context context) {
        this.a = context.getApplicationContext();
    }

    private void b(p pVar) {
        m.c().a(f1776b, String.format("Scheduling work with workSpecId %s", pVar.a), new Throwable[0]);
        this.a.startService(b.f(this.a, pVar.a));
    }

    @Override // androidx.work.impl.e
    public void a(p... pVarArr) {
        for (p pVar : pVarArr) {
            b(pVar);
        }
    }

    @Override // androidx.work.impl.e
    public boolean c() {
        return true;
    }

    @Override // androidx.work.impl.e
    public void e(String str) {
        this.a.startService(b.g(this.a, str));
    }
}
