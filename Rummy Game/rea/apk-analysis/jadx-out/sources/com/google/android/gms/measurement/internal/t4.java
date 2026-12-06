package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class t4 {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4008b;
    private String c;
    final /* synthetic */ u4 d;

    public t4(u4 u4Var, String str, String str2) {
        this.d = u4Var;
        com.google.android.gms.common.internal.r.g(str);
        this.a = str;
    }

    public final String a() {
        if (!this.f4008b) {
            this.f4008b = true;
            this.c = this.d.o().getString(this.a, null);
        }
        return this.c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.d.o().edit();
        editorEdit.putString(this.a, str);
        editorEdit.apply();
        this.c = str;
    }
}
