package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class c2 extends d3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f3857b;
    private final Map c;
    private long d;

    public c2(q5 q5Var) {
        super(q5Var);
        this.c = new u.b.a();
        this.f3857b = new u.b.a();
    }

    static /* synthetic */ void i(c2 c2Var, String str, long j) {
        c2Var.h();
        com.google.android.gms.common.internal.r.g(str);
        if (c2Var.c.isEmpty()) {
            c2Var.d = j;
        }
        Integer num = (Integer) c2Var.c.get(str);
        if (num != null) {
            c2Var.c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (c2Var.c.size() >= 100) {
            c2Var.a.b().w().a("Too many ads visible");
        } else {
            c2Var.c.put(str, 1);
            c2Var.f3857b.put(str, Long.valueOf(j));
        }
    }

    static /* synthetic */ void j(c2 c2Var, String str, long j) {
        c2Var.h();
        com.google.android.gms.common.internal.r.g(str);
        Integer num = (Integer) c2Var.c.get(str);
        if (num == null) {
            c2Var.a.b().r().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        d8 d8VarT = c2Var.a.K().t(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            c2Var.c.put(str, Integer.valueOf(iIntValue));
            return;
        }
        c2Var.c.remove(str);
        Long l = (Long) c2Var.f3857b.get(str);
        if (l == null) {
            c2Var.a.b().r().a("First ad unit exposure time was never set");
        } else {
            long jLongValue = l.longValue();
            c2Var.f3857b.remove(str);
            c2Var.p(str, j - jLongValue, d8VarT);
        }
        if (c2Var.c.isEmpty()) {
            long j2 = c2Var.d;
            if (j2 == 0) {
                c2Var.a.b().r().a("First ad exposure time was never set");
            } else {
                c2Var.o(j - j2, d8VarT);
                c2Var.d = 0L;
            }
        }
    }

    private final void o(long j, d8 d8Var) {
        if (d8Var == null) {
            this.a.b().v().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.b().v().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        cb.y(d8Var, bundle, true);
        this.a.I().v("am", "_xa", bundle);
    }

    private final void p(String str, long j, d8 d8Var) {
        if (d8Var == null) {
            this.a.b().v().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.b().v().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        cb.y(d8Var, bundle, true);
        this.a.I().v("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(long j) {
        Iterator it = this.f3857b.keySet().iterator();
        while (it.hasNext()) {
            this.f3857b.put((String) it.next(), Long.valueOf(j));
        }
        if (this.f3857b.isEmpty()) {
            return;
        }
        this.d = j;
    }

    public final void l(String str, long j) {
        if (str == null || str.length() == 0) {
            this.a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.a.a().z(new a(this, str, j));
        }
    }

    public final void m(String str, long j) {
        if (str == null || str.length() == 0) {
            this.a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.a.a().z(new a0(this, str, j));
        }
    }

    public final void n(long j) {
        d8 d8VarT = this.a.K().t(false);
        for (String str : this.f3857b.keySet()) {
            p(str, j - ((Long) this.f3857b.get(str)).longValue(), d8VarT);
        }
        if (!this.f3857b.isEmpty()) {
            o(j - this.d, d8VarT);
        }
        q(j);
    }
}
