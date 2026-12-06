package com.gameskraft.fraudsdk.features.AppCloning;

import java.util.ArrayList;
import java.util.List;
import kotlin.u.d.l;

/* JADX INFO: compiled from: CloneDetectReport.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class CloneDetectReport {
    private Boolean detected;
    private final List<String> reasons = new ArrayList();

    public final void addReason(String str) {
        l.e(str, "reason");
        this.reasons.add(str);
    }

    public final List<String> getReasons() {
        return this.reasons;
    }

    public final Boolean isDetected() {
        return this.detected;
    }

    public final void setDetected(boolean z) {
        this.detected = Boolean.valueOf(z);
    }

    public String toString() {
        String str = "detected:" + this.detected + "Reasons:" + this.reasons.toString();
        l.d(str, "buf.toString()");
        return str;
    }
}
