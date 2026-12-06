package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class x4 {
    final q5 a;

    x4(ua uaVar) {
        this.a = uaVar.a0();
    }

    final boolean a() {
        try {
            com.google.android.gms.common.l.b bVarA = com.google.android.gms.common.l.c.a(this.a.f());
            if (bVarA != null) {
                return bVarA.e("com.android.vending", 128).versionCode >= 80837300;
            }
            this.a.b().v().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e2) {
            this.a.b().v().b("Failed to retrieve Play Store version for Install Referrer", e2);
            return false;
        }
    }
}
