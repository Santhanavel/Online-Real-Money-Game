package com.google.firebase.perf.util;

import android.os.Bundle;

/* JADX INFO: compiled from: ImmutableBundle.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f4873b = com.google.firebase.perf.g.a.e();
    private final Bundle a;

    public b() {
        this(new Bundle());
    }

    private c<Integer> d(String str) {
        if (!a(str)) {
            return c.a();
        }
        try {
            return c.b((Integer) this.a.get(str));
        } catch (ClassCastException e2) {
            f4873b.b("Metadata key %s contains type other than int: %s", str, e2.getMessage());
            return c.a();
        }
    }

    public boolean a(String str) {
        return str != null && this.a.containsKey(str);
    }

    public c<Boolean> b(String str) {
        if (!a(str)) {
            return c.a();
        }
        try {
            return c.b((Boolean) this.a.get(str));
        } catch (ClassCastException e2) {
            f4873b.b("Metadata key %s contains type other than boolean: %s", str, e2.getMessage());
            return c.a();
        }
    }

    public c<Float> c(String str) {
        if (!a(str)) {
            return c.a();
        }
        try {
            return c.b((Float) this.a.get(str));
        } catch (ClassCastException e2) {
            f4873b.b("Metadata key %s contains type other than float: %s", str, e2.getMessage());
            return c.a();
        }
    }

    public c<Long> e(String str) {
        c<Integer> cVarD = d(str);
        return cVarD.d() ? c.e(Long.valueOf(cVarD.c().intValue())) : c.a();
    }

    public b(Bundle bundle) {
        this.a = (Bundle) bundle.clone();
    }
}
