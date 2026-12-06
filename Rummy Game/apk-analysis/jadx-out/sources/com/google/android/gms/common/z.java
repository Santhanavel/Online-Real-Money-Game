package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class z extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<z> CREATOR = new a0();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3626b;
    private final boolean c;
    private final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3627e;

    z(String str, boolean z, boolean z2, IBinder iBinder, boolean z3) {
        this.a = str;
        this.f3626b = z;
        this.c = z2;
        this.d = (Context) com.google.android.gms.dynamic.b.m(com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(iBinder));
        this.f3627e = z3;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.IBinder, com.google.android.gms.dynamic.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 1, this.a, false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 2, this.f3626b);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 3, this.c);
        com.google.android.gms.common.internal.safeparcel.b.j(parcel, 4, com.google.android.gms.dynamic.b.x(this.d), false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 5, this.f3627e);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
