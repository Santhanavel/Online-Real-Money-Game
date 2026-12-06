package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class ye extends j {
    final boolean c;
    final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ ze f3811e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye(ze zeVar, boolean z, boolean z2) {
        super("log");
        this.f3811e = zeVar;
        this.c = z;
        this.d = z2;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q c(v4 v4Var, List list) {
        int i;
        v5.i("log", 1, list);
        if (list.size() == 1) {
            this.f3811e.c.a(3, v4Var.b((q) list.get(0)).h(), Collections.emptyList(), this.c, this.d);
            return q.G;
        }
        int iB = v5.b(v4Var.b((q) list.get(0)).g().doubleValue());
        if (iB == 2) {
            i = 4;
        } else if (iB == 3) {
            i = 1;
        } else if (iB != 5) {
            i = iB != 6 ? 3 : 2;
        } else {
            i = 5;
        }
        String strH = v4Var.b((q) list.get(1)).h();
        if (list.size() == 2) {
            this.f3811e.c.a(i, strH, Collections.emptyList(), this.c, this.d);
            return q.G;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 2; i2 < Math.min(list.size(), 5); i2++) {
            arrayList.add(v4Var.b((q) list.get(i2)).h());
        }
        this.f3811e.c.a(i, strH, arrayList, this.c, this.d);
        return q.G;
    }
}
