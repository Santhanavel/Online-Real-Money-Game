package com.google.android.gms.location;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    @RecentlyNonNull
    public static final com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.g<p1.c.a.c.b.i.s> f3820b = new com.google.android.gms.common.api.a.g<>();
    private static final com.google.android.gms.common.api.a.AbstractC0221a<p1.c.a.c.b.i.s, com.google.android.gms.common.api.a.d.c> c;

    static {
        c0 c0Var = new c0();
        c = c0Var;
        a = new com.google.android.gms.common.api.a<>("LocationServices.API", c0Var, f3820b);
    }

    @RecentlyNonNull
    public static a a(@RecentlyNonNull Context context) {
        return new a(context);
    }

    @RecentlyNonNull
    public static i b(@RecentlyNonNull Context context) {
        return new i(context);
    }
}
