package com.fingerprintjs.android.fingerprint.signal_providers.f;

import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import kotlin.u.d.l;

/* JADX INFO: compiled from: DeviceIdRawData.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.fingerprintjs.android.fingerprint.signal_providers.b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3257b;
    private final String c;

    /* JADX INFO: compiled from: DeviceIdRawData.kt */
    public static final class a extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        a(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "androidId", "Android ID", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return b.this.a;
        }
    }

    /* JADX INFO: renamed from: com.fingerprintjs.android.fingerprint.signal_providers.f.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceIdRawData.kt */
    public static final class C0206b extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        C0206b(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "gsfId", "GSF ID", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            String str = b.this.f3257b;
            return str == null ? "" : str;
        }
    }

    /* JADX INFO: compiled from: DeviceIdRawData.kt */
    public static final class c extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        c(StabilityLevel stabilityLevel, String str) {
            super(3, null, stabilityLevel, "mediaDrm", "Media DRM", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            String str = b.this.c;
            return str == null ? "" : str;
        }
    }

    public b(String str, String str2, String str3) {
        l.e(str, "androidId");
        this.a = str;
        this.f3257b = str2;
        this.c = str3;
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> d() {
        return new a(StabilityLevel.STABLE, this.a);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> e() {
        StabilityLevel stabilityLevel = StabilityLevel.STABLE;
        String str = this.f3257b;
        if (str == null) {
            str = "";
        }
        return new C0206b(stabilityLevel, str);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> f() {
        StabilityLevel stabilityLevel = StabilityLevel.STABLE;
        String str = this.c;
        if (str == null) {
            str = "";
        }
        return new c(stabilityLevel, str);
    }
}
