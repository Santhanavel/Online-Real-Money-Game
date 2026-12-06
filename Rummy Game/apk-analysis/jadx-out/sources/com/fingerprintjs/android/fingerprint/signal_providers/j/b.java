package com.fingerprintjs.android.fingerprint.signal_providers.j;

import com.fingerprintjs.android.fingerprint.info_providers.f;
import com.fingerprintjs.android.fingerprint.info_providers.l;
import com.fingerprintjs.android.fingerprint.info_providers.v;
import com.fingerprintjs.android.fingerprint.info_providers.y;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.fingerprintjs.android.fingerprint.signal_providers.e;
import java.util.List;
import kotlin.collections.n;
import kotlin.collections.o;

/* JADX INFO: compiled from: OsBuildSignalGroupProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends e<a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.fingerprintjs.android.fingerprint.j.b.a f3270b;
    private final a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(y yVar, f fVar, l lVar, com.fingerprintjs.android.fingerprint.j.b.a aVar, int i) {
        super(i);
        kotlin.u.d.l.e(yVar, "osBuildInfoProvider");
        kotlin.u.d.l.e(lVar, "deviceSecurityInfoProvider");
        kotlin.u.d.l.e(aVar, "hasher");
        this.f3270b = aVar;
        String strD = yVar.d();
        String strA = yVar.a();
        String strC = yVar.c();
        String strE = yVar.e();
        List<v> listA = fVar == null ? null : fVar.a();
        this.c = new a(strD, strA, strC, strE, listA == null ? o.i() : listA, lVar.a(), lVar.b());
    }

    private final List<com.fingerprintjs.android.fingerprint.signal_providers.a<String>> e() {
        return n.d(this.c.d());
    }

    private final List<com.fingerprintjs.android.fingerprint.signal_providers.a<? extends Object>> f() {
        return o.k(this.c.a(), this.c.m(), this.c.l(), this.c.c(), this.c.n(), this.c.b());
    }

    @Override // com.fingerprintjs.android.fingerprint.signal_providers.e
    public String b(StabilityLevel stabilityLevel) {
        List<? extends com.fingerprintjs.android.fingerprint.signal_providers.a<?>> listE;
        kotlin.u.d.l.e(stabilityLevel, "stabilityLevel");
        com.fingerprintjs.android.fingerprint.j.b.a aVar = this.f3270b;
        int iD = d();
        if (iD != 1) {
            listE = iD != 2 ? f() : f();
        } else {
            listE = e();
        }
        return aVar.a(a(listE, stabilityLevel));
    }
}
