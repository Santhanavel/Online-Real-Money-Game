package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class o4 {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3957b;
    private boolean c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u4 f3958e;

    public o4(u4 u4Var, String str, boolean z) {
        this.f3958e = u4Var;
        com.google.android.gms.common.internal.r.g(str);
        this.a = str;
        this.f3957b = z;
    }

    public final void a(boolean z) {
        SharedPreferences.Editor editorEdit = this.f3958e.o().edit();
        editorEdit.putBoolean(this.a, z);
        editorEdit.apply();
        this.d = z;
    }

    public final boolean b() {
        if (!this.c) {
            this.c = true;
            this.d = this.f3958e.o().getBoolean(this.a, this.f3957b);
        }
        return this.d;
    }
}
