package io.sentry.protocol;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes3.dex */
@ApiStatus.Internal
public final class MeasurementValue {
    private final float value;

    public MeasurementValue(float f) {
        this.value = f;
    }

    public float getValue() {
        return this.value;
    }
}
