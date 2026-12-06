package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.n.p;
import androidx.work.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ConstraintsCommandHandler.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f1769e = m.f("ConstraintsCmdHandler");
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1770b;
    private final e c;
    private final androidx.work.impl.m.d d;

    c(Context context, int i, e eVar) {
        this.a = context;
        this.f1770b = i;
        this.c = eVar;
        this.d = new androidx.work.impl.m.d(this.a, eVar.f(), null);
    }

    void a() {
        List<p> listI = this.c.g().w().J().i();
        ConstraintProxy.a(this.a, listI);
        this.d.d(listI);
        ArrayList arrayList = new ArrayList(listI.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (p pVar : listI) {
            String str = pVar.a;
            if (jCurrentTimeMillis >= pVar.a() && (!pVar.b() || this.d.c(str))) {
                arrayList.add(pVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((p) it.next()).a;
            Intent intentB = b.b(this.a, str2);
            m.c().a(f1769e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            e eVar = this.c;
            eVar.k(new e.b(eVar, intentB, this.f1770b));
        }
        this.d.e();
    }
}
