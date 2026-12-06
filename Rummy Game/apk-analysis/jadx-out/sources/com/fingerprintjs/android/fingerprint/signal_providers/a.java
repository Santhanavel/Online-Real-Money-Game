package com.fingerprintjs.android.fingerprint.signal_providers;

import kotlin.u.d.l;

/* JADX INFO: compiled from: Signal.kt */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> extends d<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StabilityLevel f3255b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i, Integer num, StabilityLevel stabilityLevel, String str, String str2, T t2) {
        super(str, t2);
        l.e(stabilityLevel, "stabilityLevel");
        l.e(str, "name");
        l.e(str2, "displayName");
        this.f3255b = stabilityLevel;
    }

    public final StabilityLevel b() {
        return this.f3255b;
    }

    public abstract String toString();
}
