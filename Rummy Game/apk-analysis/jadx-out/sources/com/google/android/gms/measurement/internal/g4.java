package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g4 {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3892b;
    public final long c;
    public final Bundle d;

    public g4(String str, String str2, Bundle bundle, long j) {
        this.a = str;
        this.f3892b = str2;
        this.d = bundle;
        this.c = j;
    }

    public static g4 b(w wVar) {
        return new g4(wVar.a, wVar.c, wVar.f4032b.L(), wVar.d);
    }

    public final w a() {
        return new w(this.a, new u(new Bundle(this.d)), this.f3892b, this.c);
    }

    public final String toString() {
        return "origin=" + this.f3892b + ",name=" + this.a + ",params=" + this.d.toString();
    }
}
