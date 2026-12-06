package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class s4 {
    final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4002b;
    private final String c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u4 f4003e;

    /* synthetic */ s4(u4 u4Var, String str, long j, r4 r4Var) {
        this.f4003e = u4Var;
        com.google.android.gms.common.internal.r.g("health_monitor");
        com.google.android.gms.common.internal.r.a(j > 0);
        this.a = "health_monitor:start";
        this.f4002b = "health_monitor:count";
        this.c = "health_monitor:value";
        this.d = j;
    }

    private final long c() {
        return this.f4003e.o().getLong(this.a, 0L);
    }

    private final void d() {
        this.f4003e.h();
        long jA = this.f4003e.a.c().a();
        SharedPreferences.Editor editorEdit = this.f4003e.o().edit();
        editorEdit.remove(this.f4002b);
        editorEdit.remove(this.c);
        editorEdit.putLong(this.a, jA);
        editorEdit.apply();
    }

    public final Pair a() {
        long jAbs;
        this.f4003e.h();
        this.f4003e.h();
        long jC = c();
        if (jC == 0) {
            d();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jC - this.f4003e.a.c().a());
        }
        long j = this.d;
        if (jAbs < j) {
            return null;
        }
        if (jAbs > j + j) {
            d();
            return null;
        }
        String string = this.f4003e.o().getString(this.c, null);
        long j2 = this.f4003e.o().getLong(this.f4002b, 0L);
        d();
        return (string == null || j2 <= 0) ? u4.x : new Pair(string, Long.valueOf(j2));
    }

    public final void b(String str, long j) {
        this.f4003e.h();
        if (c() == 0) {
            d();
        }
        if (str == null) {
            str = "";
        }
        long j2 = this.f4003e.o().getLong(this.f4002b, 0L);
        if (j2 <= 0) {
            SharedPreferences.Editor editorEdit = this.f4003e.o().edit();
            editorEdit.putString(this.c, str);
            editorEdit.putLong(this.f4002b, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = this.f4003e.a.N().u().nextLong();
        long j3 = j2 + 1;
        long j4 = Long.MAX_VALUE / j3;
        SharedPreferences.Editor editorEdit2 = this.f4003e.o().edit();
        if ((jNextLong & Long.MAX_VALUE) < j4) {
            editorEdit2.putString(this.c, str);
        }
        editorEdit2.putLong(this.f4002b, j3);
        editorEdit2.apply();
    }
}
