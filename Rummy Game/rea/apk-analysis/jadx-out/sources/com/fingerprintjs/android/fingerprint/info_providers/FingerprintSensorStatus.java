package com.fingerprintjs.android.fingerprint.info_providers;

import java.util.Arrays;

/* JADX INFO: compiled from: FingerprintSensorInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public enum FingerprintSensorStatus {
    NOT_SUPPORTED("not_supported"),
    SUPPORTED("supported"),
    ENABLED("enabled"),
    UNKNOWN("unknown");

    private final String stringDescription;

    FingerprintSensorStatus(String str) {
        this.stringDescription = str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static FingerprintSensorStatus[] valuesCustom() {
        FingerprintSensorStatus[] fingerprintSensorStatusArrValuesCustom = values();
        return (FingerprintSensorStatus[]) Arrays.copyOf(fingerprintSensorStatusArrValuesCustom, fingerprintSensorStatusArrValuesCustom.length);
    }

    public final String getStringDescription() {
        return this.stringDescription;
    }
}
