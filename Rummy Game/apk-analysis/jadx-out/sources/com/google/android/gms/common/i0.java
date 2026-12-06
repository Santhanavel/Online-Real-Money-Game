package com.google.android.gms.common;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
class i0 {
    private static final i0 d = new i0(true, null, null);
    final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f3562b;
    final Throwable c;

    i0(boolean z, String str, Throwable th) {
        this.a = z;
        this.f3562b = str;
        this.c = th;
    }

    static i0 b() {
        return d;
    }

    static i0 c(String str) {
        return new i0(false, str, null);
    }

    static i0 d(String str, Throwable th) {
        return new i0(false, str, th);
    }

    String a() {
        return this.f3562b;
    }

    final void e() {
        if (this.a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.c != null) {
            Log.d("GoogleCertificatesRslt", a(), this.c);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }
}
