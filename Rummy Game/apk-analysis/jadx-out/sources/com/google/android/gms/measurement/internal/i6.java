package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.ee;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class i6 implements Runnable {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3916b;
    final /* synthetic */ String c;
    final /* synthetic */ long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ j6 f3917e;

    i6(j6 j6Var, String str, String str2, String str3, long j) {
        this.f3917e = j6Var;
        this.a = str;
        this.f3916b = str2;
        this.c = str3;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ee.b();
        if (this.f3917e.a.S().B(null, r3.r0)) {
            String str = this.a;
            if (str == null) {
                this.f3917e.a.v(this.f3916b, null);
                return;
            } else {
                this.f3917e.a.v(this.f3916b, new d8(this.c, str, this.d));
                return;
            }
        }
        String str2 = this.a;
        if (str2 == null) {
            this.f3917e.a.a0().K().G(this.f3916b, null);
        } else {
            this.f3917e.a.a0().K().G(this.f3916b, new d8(this.c, str2, this.d));
        }
    }
}
