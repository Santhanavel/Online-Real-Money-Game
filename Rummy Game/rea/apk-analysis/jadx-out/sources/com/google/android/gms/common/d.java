package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class d extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<d> CREATOR = new o();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    private final int f3554b;
    private final long c;

    public d(String str, int i, long j) {
        this.a = str;
        this.f3554b = i;
        this.c = j;
    }

    public d(String str, long j) {
        this.a = str;
        this.c = j;
        this.f3554b = -1;
    }

    public String G() {
        return this.a;
    }

    public long H() {
        long j = this.c;
        return j == -1 ? this.f3554b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (((G() != null && G().equals(dVar.G())) || (G() == null && dVar.G() == null)) && H() == dVar.H()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return com.google.android.gms.common.internal.p.c(G(), Long.valueOf(H()));
    }

    public final String toString() {
        com.google.android.gms.common.internal.p.a aVarD = com.google.android.gms.common.internal.p.d(this);
        aVarD.a("name", G());
        aVarD.a(Constants.VERSION, Long.valueOf(H()));
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 1, G(), false);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 2, this.f3554b);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 3, H());
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
