package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j implements q, m {
    protected final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map f3715b = new HashMap();

    public j(String str) {
        this.a = str;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public q F() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.m
    public final boolean a(String str) {
        return this.f3715b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Boolean b() {
        return Boolean.TRUE;
    }

    public abstract q c(v4 v4Var, List list);

    @Override // com.google.android.gms.internal.measurement.m
    public final void d(String str, q qVar) {
        if (qVar == null) {
            this.f3715b.remove(str);
        } else {
            this.f3715b.put(str, qVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.m
    public final q e(String str) {
        return this.f3715b.containsKey(str) ? (q) this.f3715b.get(str) : q.G;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        String str = this.a;
        if (str != null) {
            return str.equals(jVar.a);
        }
        return false;
    }

    public final String f() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Double g() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        String str = this.a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Iterator i() {
        return k.b(this.f3715b);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final q j(String str, v4 v4Var, List list) {
        return "toString".equals(str) ? new u(this.a) : k.a(this, new u(str), v4Var, list);
    }
}
