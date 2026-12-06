package com.gameskraft.fraudsdk.features;

import android.os.Build;
import com.gameskraft.fraudsdk.EMULATOR_PARAMETERS_TYPE;

/* JADX INFO: compiled from: EmulatorDetector.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class EmulatorDetector {
    public final EMULATOR_PARAMETERS_TYPE getEmulatorParams() throws Exception {
        try {
            return new EMULATOR_PARAMETERS_TYPE(Build.FINGERPRINT, Build.MANUFACTURER, Build.PRODUCT, Build.BRAND, Build.MODEL, Build.HOST, Build.DEVICE);
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }
}
