package com.google.android.gms.internal.measurement;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements Iterable, q, m {
    final SortedMap a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f3690b;

    public f() {
        this.a = new TreeMap();
        this.f3690b = new TreeMap();
    }

    public final boolean A(int i) {
        if (i >= 0 && i <= ((Integer) this.a.lastKey()).intValue()) {
            return this.a.containsKey(Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final q F() {
        f fVar = new f();
        for (Map.Entry entry : this.a.entrySet()) {
            if (entry.getValue() instanceof m) {
                fVar.a.put((Integer) entry.getKey(), (q) entry.getValue());
            } else {
                fVar.a.put((Integer) entry.getKey(), ((q) entry.getValue()).F());
            }
        }
        return fVar;
    }

    @Override // com.google.android.gms.internal.measurement.m
    public final boolean a(String str) {
        return "length".equals(str) || this.f3690b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Boolean b() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.m
    public final void d(String str, q qVar) {
        if (qVar == null) {
            this.f3690b.remove(str);
        } else {
            this.f3690b.put(str, qVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.m
    public final q e(String str) {
        q qVar;
        if ("length".equals(str)) {
            return new i(Double.valueOf(n()));
        }
        return (!a(str) || (qVar = (q) this.f3690b.get(str)) == null) ? q.G : qVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (n() != fVar.n()) {
            return false;
        }
        if (this.a.isEmpty()) {
            return fVar.a.isEmpty();
        }
        for (int iIntValue = ((Integer) this.a.firstKey()).intValue(); iIntValue <= ((Integer) this.a.lastKey()).intValue(); iIntValue++) {
            if (!o(iIntValue).equals(fVar.o(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Double g() {
        if (this.a.size() == 1) {
            return o(0).g();
        }
        return this.a.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final String h() {
        return q(Constants.ACCEPT_TIME_SEPARATOR_SP);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Iterator i() {
        return new d(this, this.a.keySet().iterator(), this.f3690b.keySet().iterator());
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e(this);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final q j(String str, v4 v4Var, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? d0.a(str, this, v4Var, list) : k.a(this, new u(str), v4Var, list);
    }

    public final int k() {
        return this.a.size();
    }

    public final int n() {
        if (this.a.isEmpty()) {
            return 0;
        }
        return ((Integer) this.a.lastKey()).intValue() + 1;
    }

    public final q o(int i) {
        q qVar;
        if (i < n()) {
            return (!A(i) || (qVar = (q) this.a.get(Integer.valueOf(i))) == null) ? q.G : qVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final String q(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            for (int i = 0; i < n(); i++) {
                q qVarO = o(i);
                sb.append(str);
                if (!(qVarO instanceof v) && !(qVarO instanceof o)) {
                    sb.append(qVarO.h());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    public final Iterator r() {
        return this.a.keySet().iterator();
    }

    public final List t() {
        ArrayList arrayList = new ArrayList(n());
        for (int i = 0; i < n(); i++) {
            arrayList.add(o(i));
        }
        return arrayList;
    }

    public final String toString() {
        return q(Constants.ACCEPT_TIME_SEPARATOR_SP);
    }

    public final void u() {
        this.a.clear();
    }

    public final void v(int i, q qVar) {
        if (i < 0) {
            throw new IllegalArgumentException("Invalid value index: " + i);
        }
        if (i >= n()) {
            x(i, qVar);
            return;
        }
        for (int iIntValue = ((Integer) this.a.lastKey()).intValue(); iIntValue >= i; iIntValue--) {
            SortedMap sortedMap = this.a;
            Integer numValueOf = Integer.valueOf(iIntValue);
            q qVar2 = (q) sortedMap.get(numValueOf);
            if (qVar2 != null) {
                x(iIntValue + 1, qVar2);
                this.a.remove(numValueOf);
            }
        }
        x(i, qVar);
    }

    public final void w(int i) {
        int iIntValue = ((Integer) this.a.lastKey()).intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        this.a.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            SortedMap sortedMap = this.a;
            int i2 = i - 1;
            Integer numValueOf = Integer.valueOf(i2);
            if (sortedMap.containsKey(numValueOf) || i2 < 0) {
                return;
            }
            this.a.put(numValueOf, q.G);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) this.a.lastKey()).intValue()) {
                return;
            }
            SortedMap sortedMap2 = this.a;
            Integer numValueOf2 = Integer.valueOf(i);
            q qVar = (q) sortedMap2.get(numValueOf2);
            if (qVar != null) {
                this.a.put(Integer.valueOf(i - 1), qVar);
                this.a.remove(numValueOf2);
            }
        }
    }

    @RequiresNonNull({"elements"})
    public final void x(int i, q qVar) {
        if (i > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i);
        }
        if (qVar == null) {
            this.a.remove(Integer.valueOf(i));
        } else {
            this.a.put(Integer.valueOf(i), qVar);
        }
    }

    public f(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                x(i, (q) list.get(i));
            }
        }
    }
}
