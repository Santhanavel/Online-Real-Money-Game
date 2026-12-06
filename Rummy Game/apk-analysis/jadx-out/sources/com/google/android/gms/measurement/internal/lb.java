package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.wc;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class lb {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3940b;
    private com.google.android.gms.internal.measurement.d5 c;
    private BitSet d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BitSet f3941e;
    private Map f;
    private Map g;
    final /* synthetic */ b h;

    /* synthetic */ lb(b bVar, String str, kb kbVar) {
        this.h = bVar;
        this.a = str;
        this.f3940b = true;
        this.d = new BitSet();
        this.f3941e = new BitSet();
        this.f = new u.b.a();
        this.g = new u.b.a();
    }

    final com.google.android.gms.internal.measurement.j4 a(int i) {
        ArrayList arrayList;
        List listEmptyList;
        com.google.android.gms.internal.measurement.i4 i4VarY = com.google.android.gms.internal.measurement.j4.y();
        i4VarY.q(i);
        i4VarY.s(this.f3940b);
        com.google.android.gms.internal.measurement.d5 d5Var = this.c;
        if (d5Var != null) {
            i4VarY.t(d5Var);
        }
        com.google.android.gms.internal.measurement.c5 c5VarC = com.google.android.gms.internal.measurement.d5.C();
        c5VarC.r(wa.H(this.d));
        c5VarC.t(wa.H(this.f3941e));
        Map map = this.f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator it = this.f.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                Long l = (Long) this.f.get(Integer.valueOf(iIntValue));
                if (l != null) {
                    com.google.android.gms.internal.measurement.k4 k4VarZ = com.google.android.gms.internal.measurement.l4.z();
                    k4VarZ.r(iIntValue);
                    k4VarZ.q(l.longValue());
                    arrayList2.add((com.google.android.gms.internal.measurement.l4) k4VarZ.n());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            c5VarC.q(arrayList);
        }
        Map map2 = this.g;
        if (map2 == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num : this.g.keySet()) {
                com.google.android.gms.internal.measurement.e5 e5VarA = com.google.android.gms.internal.measurement.f5.A();
                e5VarA.r(num.intValue());
                List list = (List) this.g.get(num);
                if (list != null) {
                    Collections.sort(list);
                    e5VarA.q(list);
                }
                arrayList3.add((com.google.android.gms.internal.measurement.f5) e5VarA.n());
            }
            listEmptyList = arrayList3;
        }
        c5VarC.s(listEmptyList);
        i4VarY.r(c5VarC);
        return (com.google.android.gms.internal.measurement.j4) i4VarY.n();
    }

    final void c(pb pbVar) {
        int iA = pbVar.a();
        Boolean bool = pbVar.c;
        if (bool != null) {
            this.f3941e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = pbVar.d;
        if (bool2 != null) {
            this.d.set(iA, bool2.booleanValue());
        }
        if (pbVar.f3972e != null) {
            Map map = this.f;
            Integer numValueOf = Integer.valueOf(iA);
            Long l = (Long) map.get(numValueOf);
            long jLongValue = pbVar.f3972e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                this.f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (pbVar.f != null) {
            Map map2 = this.g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.g.put(numValueOf2, arrayList);
            }
            if (pbVar.c()) {
                arrayList.clear();
            }
            wc.b();
            if (this.h.a.z().B(this.a, r3.Y) && pbVar.b()) {
                arrayList.clear();
            }
            wc.b();
            if (!this.h.a.z().B(this.a, r3.Y)) {
                arrayList.add(Long.valueOf(pbVar.f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(pbVar.f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    /* synthetic */ lb(b bVar, String str, com.google.android.gms.internal.measurement.d5 d5Var, BitSet bitSet, BitSet bitSet2, Map map, Map map2, kb kbVar) {
        this.h = bVar;
        this.a = str;
        this.d = bitSet;
        this.f3941e = bitSet2;
        this.f = map;
        this.g = new u.b.a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.g.put(num, arrayList);
        }
        this.f3940b = false;
        this.c = d5Var;
    }
}
