package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<w> CREATOR = new x();
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f4032b;
    public final String c;
    public final long d;

    w(w wVar, long j) {
        com.google.android.gms.common.internal.r.k(wVar);
        this.a = wVar.a;
        this.f4032b = wVar.f4032b;
        this.c = wVar.c;
        this.d = j;
    }

    public final String toString() {
        return "origin=" + this.c + ",name=" + this.a + ",params=" + String.valueOf(this.f4032b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        x.a(this, parcel, i);
    }

    public w(String str, u uVar, String str2, long j) {
        this.a = str;
        this.f4032b = uVar;
        this.c = str2;
        this.d = j;
    }
}
