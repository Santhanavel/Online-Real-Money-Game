package com.fingerprintjs.android.fingerprint.signal_providers.g;

import com.fingerprintjs.android.fingerprint.info_providers.g0;
import com.fingerprintjs.android.fingerprint.info_providers.j;
import com.fingerprintjs.android.fingerprint.info_providers.l;
import com.fingerprintjs.android.fingerprint.info_providers.o;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.fingerprintjs.android.fingerprint.signal_providers.e;
import java.util.List;

/* JADX INFO: compiled from: DeviceStateSignalGroupProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends e<a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.fingerprintjs.android.fingerprint.j.b.a f3262b;
    private final a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g0 g0Var, j jVar, l lVar, o oVar, com.fingerprintjs.android.fingerprint.j.b.a aVar, int i) {
        super(i);
        kotlin.u.d.l.e(g0Var, "settingsDataSource");
        kotlin.u.d.l.e(jVar, "devicePersonalizationInfoProvider");
        kotlin.u.d.l.e(lVar, "deviceSecurityInfoProvider");
        kotlin.u.d.l.e(oVar, "fingerprintSensorInfoProvider");
        kotlin.u.d.l.e(aVar, "hasher");
        this.f3262b = aVar;
        this.c = new a(g0Var.a(), g0Var.o(), g0Var.j(), g0Var.f(), g0Var.n(), g0Var.p(), g0Var.e(), g0Var.d(), g0Var.g(), g0Var.q(), g0Var.i(), g0Var.b(), g0Var.c(), g0Var.k(), g0Var.l(), g0Var.m(), g0Var.h(), g0Var.r(), lVar.c(), oVar.getStatus().getStringDescription(), jVar.b(), kotlin.collections.j.G(jVar.c()), jVar.e(), jVar.d(), jVar.a());
    }

    private final List<com.fingerprintjs.android.fingerprint.signal_providers.a<? extends Object>> e() {
        return kotlin.collections.o.k(this.c.b(), this.c.i(), this.c.K(), this.c.W(), this.c.X(), this.c.e(), this.c.a(), this.c.g(), this.c.P(), this.c.V(), this.c.c(), this.c.f(), this.c.j(), this.c.l(), this.c.Q(), this.c.S(), this.c.R(), this.c.T(), this.c.L(), this.c.k(), this.c.O(), this.c.d());
    }

    private final List<com.fingerprintjs.android.fingerprint.signal_providers.a<? extends Object>> f() {
        return kotlin.collections.o.k(this.c.b(), this.c.i(), this.c.K(), this.c.W(), this.c.X(), this.c.e(), this.c.a(), this.c.g(), this.c.V(), this.c.c(), this.c.f(), this.c.j(), this.c.l(), this.c.Q(), this.c.T(), this.c.L(), this.c.k(), this.c.O(), this.c.d(), this.c.N(), this.c.U(), this.c.h());
    }

    @Override // com.fingerprintjs.android.fingerprint.signal_providers.e
    public String b(StabilityLevel stabilityLevel) {
        String strA;
        kotlin.u.d.l.e(stabilityLevel, "stabilityLevel");
        com.fingerprintjs.android.fingerprint.j.b.a aVar = this.f3262b;
        int iD = d();
        if (iD != 1) {
            strA = iD != 2 ? a(f(), stabilityLevel) : a(f(), stabilityLevel);
        } else {
            strA = a(e(), StabilityLevel.UNIQUE);
        }
        return aVar.a(strA);
    }
}
