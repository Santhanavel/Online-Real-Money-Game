package com.fingerprintjs.android.fingerprint.signal_providers.h;

import com.fingerprintjs.android.fingerprint.info_providers.d;
import com.fingerprintjs.android.fingerprint.info_providers.e0;
import com.fingerprintjs.android.fingerprint.info_providers.h;
import com.fingerprintjs.android.fingerprint.info_providers.q;
import com.fingerprintjs.android.fingerprint.info_providers.t;
import com.fingerprintjs.android.fingerprint.info_providers.w;
import com.fingerprintjs.android.fingerprint.info_providers.y;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.fingerprintjs.android.fingerprint.signal_providers.e;
import java.util.List;
import kotlin.collections.o;
import kotlin.u.d.l;

/* JADX INFO: compiled from: HardwareSignalGroupProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends e<a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.fingerprintjs.android.fingerprint.j.b.a f3265b;
    private final a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, w wVar, y yVar, e0 e0Var, t tVar, com.fingerprintjs.android.fingerprint.info_providers.a aVar, d dVar, q qVar, com.fingerprintjs.android.fingerprint.j.b.a aVar2, int i) {
        super(i);
        l.e(hVar, "cpuInfoProvider");
        l.e(wVar, "memInfoProvider");
        l.e(yVar, "osBuildInfoProvider");
        l.e(e0Var, "sensorsDataSource");
        l.e(tVar, "inputDeviceDataSource");
        l.e(aVar, "batteryInfoProvider");
        l.e(dVar, "cameraInfoProvider");
        l.e(qVar, "gpuInfoProvider");
        l.e(aVar2, "hasher");
        this.f3265b = aVar2;
        this.c = new a(yVar.f(), yVar.b(), wVar.b(), wVar.a(), hVar.a(), e0Var.a(), tVar.a(), aVar.b(), aVar.a(), dVar.a(), qVar.a(), hVar.b(), hVar.c());
    }

    private final List<com.fingerprintjs.android.fingerprint.signal_providers.a<? extends Object>> e() {
        return o.k(this.c.t(), this.c.u(), this.c.y(), this.c.x(), this.c.v(), this.c.w(), this.c.s());
    }

    private final List<com.fingerprintjs.android.fingerprint.signal_providers.a<? extends Object>> f() {
        return o.k(this.c.t(), this.c.u(), this.c.y(), this.c.x(), this.c.v(), this.c.w(), this.c.s(), this.c.b(), this.c.c(), this.c.r(), this.c.a(), this.c.e(), this.c.d());
    }

    @Override // com.fingerprintjs.android.fingerprint.signal_providers.e
    public String b(StabilityLevel stabilityLevel) {
        List<com.fingerprintjs.android.fingerprint.signal_providers.a<? extends Object>> listE;
        l.e(stabilityLevel, "stabilityLevel");
        com.fingerprintjs.android.fingerprint.j.b.a aVar = this.f3265b;
        int iD = d();
        if (iD != 1) {
            listE = iD != 2 ? f() : f();
        } else {
            listE = e();
        }
        return aVar.a(a(listE, stabilityLevel));
    }
}
