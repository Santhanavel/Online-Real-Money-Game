package com.google.android.play.core.assetpacks;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class w0 {
    private final Map<String, Double> a = new HashMap();

    w0() {
    }

    final synchronized void a(String str) {
        this.a.put(str, Double.valueOf(0.0d));
    }

    final synchronized double b(String str) {
        Double d = this.a.get(str);
        if (d == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    final synchronized double c(String str, m1 m1Var) {
        double d;
        d = (((double) ((p0) m1Var).g) + 1.0d) / ((double) ((p0) m1Var).h);
        this.a.put(str, Double.valueOf(d));
        return d;
    }
}
