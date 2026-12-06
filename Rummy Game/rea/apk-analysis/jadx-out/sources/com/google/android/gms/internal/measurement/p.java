package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends j implements m {
    protected final List c;
    protected final List d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected v4 f3744e;

    private p(p pVar) {
        super(pVar.a);
        ArrayList arrayList = new ArrayList(pVar.c.size());
        this.c = arrayList;
        arrayList.addAll(pVar.c);
        ArrayList arrayList2 = new ArrayList(pVar.d.size());
        this.d = arrayList2;
        arrayList2.addAll(pVar.d);
        this.f3744e = pVar.f3744e;
    }

    @Override // com.google.android.gms.internal.measurement.j, com.google.android.gms.internal.measurement.q
    public final q F() {
        return new p(this);
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q c(v4 v4Var, List list) {
        v4 v4VarA = this.f3744e.a();
        for (int i = 0; i < this.c.size(); i++) {
            if (i < list.size()) {
                v4VarA.e((String) this.c.get(i), v4Var.b((q) list.get(i)));
            } else {
                v4VarA.e((String) this.c.get(i), q.G);
            }
        }
        for (q qVar : this.d) {
            q qVarB = v4VarA.b(qVar);
            if (qVarB instanceof r) {
                qVarB = v4VarA.b(qVar);
            }
            if (qVarB instanceof h) {
                return ((h) qVarB).a();
            }
        }
        return q.G;
    }

    public p(String str, List list, List list2, v4 v4Var) {
        super(str);
        this.c = new ArrayList();
        this.f3744e = v4Var;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.c.add(((q) it.next()).h());
            }
        }
        this.d = new ArrayList(list2);
    }
}
