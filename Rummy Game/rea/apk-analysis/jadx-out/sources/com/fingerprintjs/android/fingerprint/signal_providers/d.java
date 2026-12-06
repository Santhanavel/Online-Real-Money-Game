package com.fingerprintjs.android.fingerprint.signal_providers;

import kotlin.u.d.l;

/* JADX INFO: compiled from: Signal.kt */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d<T> {
    private final T a;

    public d(String str, T t2) {
        l.e(str, "name");
        this.a = t2;
    }

    public final T a() {
        return this.a;
    }
}
