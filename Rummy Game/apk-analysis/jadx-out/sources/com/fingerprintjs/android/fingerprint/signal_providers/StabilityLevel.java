package com.fingerprintjs.android.fingerprint.signal_providers;

import java.util.Arrays;

/* JADX INFO: compiled from: SignalGroupProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public enum StabilityLevel {
    STABLE,
    OPTIMAL,
    UNIQUE;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static StabilityLevel[] valuesCustom() {
        StabilityLevel[] stabilityLevelArrValuesCustom = values();
        return (StabilityLevel[]) Arrays.copyOf(stabilityLevelArrValuesCustom, stabilityLevelArrValuesCustom.length);
    }
}
