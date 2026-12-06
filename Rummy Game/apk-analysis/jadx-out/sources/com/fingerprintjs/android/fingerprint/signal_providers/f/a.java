package com.fingerprintjs.android.fingerprint.signal_providers.f;

import com.fingerprintjs.android.fingerprint.i.c;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.fingerprintjs.android.fingerprint.signal_providers.e;
import kotlin.u.d.l;

/* JADX INFO: compiled from: DeviceIdProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends e<b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3256b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.fingerprintjs.android.fingerprint.i.b bVar, com.fingerprintjs.android.fingerprint.i.a aVar, c cVar, int i) {
        super(i);
        l.e(bVar, "gsfIdProvider");
        l.e(aVar, "androidIdProvider");
        l.e(cVar, "mediaDrmIdProvider");
        this.f3256b = new b(aVar.b(), bVar.b(), cVar.b());
    }

    private final String f() {
        return (this.f3256b.e().a().length() == 0 ? this.f3256b.d() : this.f3256b.e()).a();
    }

    private final String g() {
        String strA = this.f3256b.e().a().length() == 0 ? null : this.f3256b.e().a();
        String strA2 = this.f3256b.f().a().length() == 0 ? null : this.f3256b.f().a();
        if (strA == null) {
            return strA2 == null ? this.f3256b.d().a() : strA2;
        }
        return strA;
    }

    @Override // com.fingerprintjs.android.fingerprint.signal_providers.e
    public String b(StabilityLevel stabilityLevel) {
        l.e(stabilityLevel, "stabilityLevel");
        int iD = d();
        if (iD == 1) {
            return f();
        }
        if (iD != 2) {
            return iD != 3 ? g() : g();
        }
        return f();
    }

    public b e() {
        return this.f3256b;
    }
}
