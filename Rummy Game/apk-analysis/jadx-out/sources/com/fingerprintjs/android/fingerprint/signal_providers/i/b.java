package com.fingerprintjs.android.fingerprint.signal_providers.i;

import com.fingerprintjs.android.fingerprint.info_providers.a0;
import com.fingerprintjs.android.fingerprint.info_providers.b0;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.fingerprintjs.android.fingerprint.signal_providers.e;
import java.util.List;
import kotlin.collections.n;
import kotlin.collections.o;
import kotlin.u.d.l;

/* JADX INFO: compiled from: InstalledAppsSignalGroupProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends e<a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.fingerprintjs.android.fingerprint.j.b.a f3267b;
    private final a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(b0 b0Var, com.fingerprintjs.android.fingerprint.j.b.a aVar, int i) {
        super(i);
        l.e(b0Var, "packageManagerDataSource");
        l.e(aVar, "hasher");
        this.f3267b = aVar;
        this.c = new a(b0Var.b(), b0Var.a());
    }

    private final List<com.fingerprintjs.android.fingerprint.signal_providers.a<List<a0>>> e() {
        return n.d(this.c.a());
    }

    private final List<com.fingerprintjs.android.fingerprint.signal_providers.a<List<a0>>> f() {
        return o.k(this.c.a(), this.c.d());
    }

    @Override // com.fingerprintjs.android.fingerprint.signal_providers.e
    public String b(StabilityLevel stabilityLevel) {
        String strA;
        l.e(stabilityLevel, "stabilityLevel");
        com.fingerprintjs.android.fingerprint.j.b.a aVar = this.f3267b;
        int iD = d();
        if (iD != 1) {
            strA = iD != 2 ? a(f(), stabilityLevel) : a(f(), stabilityLevel);
        } else {
            strA = a(e(), StabilityLevel.UNIQUE);
        }
        return aVar.a(strA);
    }
}
