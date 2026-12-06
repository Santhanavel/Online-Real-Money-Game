package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class r6 {
    final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Uri f3759b;
    final String c;
    final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f3760e;
    final boolean f;
    final boolean g;
    final boolean h;
    final z6 i;

    public r6(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    private r6(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, z6 z6Var) {
        this.a = null;
        this.f3759b = uri;
        this.c = "";
        this.d = "";
        this.f3760e = z;
        this.f = false;
        this.g = z3;
        this.h = false;
        this.i = null;
    }

    public final r6 a() {
        return new r6(null, this.f3759b, this.c, this.d, this.f3760e, false, true, false, null);
    }

    public final r6 b() {
        if (this.c.isEmpty()) {
            return new r6(null, this.f3759b, this.c, this.d, true, false, this.g, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final u6 c(String str, double d) {
        return new p6(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final u6 d(String str, long j) {
        return new n6(this, str, Long.valueOf(j), true);
    }

    public final u6 e(String str, String str2) {
        return new q6(this, str, str2, true);
    }

    public final u6 f(String str, boolean z) {
        return new o6(this, str, Boolean.valueOf(z), true);
    }
}
