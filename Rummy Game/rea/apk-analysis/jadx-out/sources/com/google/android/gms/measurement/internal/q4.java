package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class q4 {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3976b;
    private boolean c;
    private long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u4 f3977e;

    public q4(u4 u4Var, String str, long j) {
        this.f3977e = u4Var;
        com.google.android.gms.common.internal.r.g(str);
        this.a = str;
        this.f3976b = j;
    }

    public final long a() {
        if (!this.c) {
            this.c = true;
            this.d = this.f3977e.o().getLong(this.a, this.f3976b);
        }
        return this.d;
    }

    public final void b(long j) {
        SharedPreferences.Editor editorEdit = this.f3977e.o().edit();
        editorEdit.putLong(this.a, j);
        editorEdit.apply();
        this.d = j;
    }
}
