package com.fingerprintjs.android.fingerprint.info_providers;

import android.os.Build;

/* JADX INFO: compiled from: FingerprintSensorInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements o {
    private final androidx.core.a.a.a a;

    /* JADX INFO: compiled from: FingerprintSensorInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<FingerprintSensorStatus> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FingerprintSensorStatus c() {
            if (Build.VERSION.SDK_INT < 23) {
                return FingerprintSensorStatus.NOT_SUPPORTED;
            }
            if (p.this.a.d()) {
                return !p.this.a.c() ? FingerprintSensorStatus.SUPPORTED : FingerprintSensorStatus.ENABLED;
            }
            return FingerprintSensorStatus.NOT_SUPPORTED;
        }
    }

    public p(androidx.core.a.a.a aVar) {
        kotlin.u.d.l.e(aVar, "fingerprintManager");
        this.a = aVar;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.o
    public FingerprintSensorStatus getStatus() {
        return (FingerprintSensorStatus) com.fingerprintjs.android.fingerprint.j.a.a(new a(), FingerprintSensorStatus.UNKNOWN);
    }
}
