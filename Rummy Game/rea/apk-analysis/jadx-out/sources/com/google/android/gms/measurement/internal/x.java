package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements Parcelable.Creator {
    static void a(w wVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, wVar.a, false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 3, wVar.f4032b, i, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 4, wVar.c, false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 5, wVar.d);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        u uVar = null;
        String strE2 = null;
        long jT = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 2) {
                strE = SafeParcelReader.e(parcel, iQ);
            } else if (iK == 3) {
                uVar = (u) SafeParcelReader.d(parcel, iQ, u.CREATOR);
            } else if (iK == 4) {
                strE2 = SafeParcelReader.e(parcel, iQ);
            } else if (iK != 5) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                jT = SafeParcelReader.t(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new w(strE, uVar, strE2, jT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new w[i];
    }
}
