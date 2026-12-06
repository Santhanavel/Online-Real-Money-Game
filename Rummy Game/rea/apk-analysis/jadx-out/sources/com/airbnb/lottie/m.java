package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: compiled from: LottieResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class m<V> {
    private final V a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f2031b;

    public m(V v) {
        this.a = v;
        this.f2031b = null;
    }

    public Throwable a() {
        return this.f2031b;
    }

    public V b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (b() != null && b().equals(mVar.b())) {
            return true;
        }
        if (a() == null || mVar.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public m(Throwable th) {
        this.f2031b = th;
        this.a = null;
    }
}
