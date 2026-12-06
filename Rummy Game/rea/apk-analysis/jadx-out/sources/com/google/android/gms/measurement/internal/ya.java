package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ya implements Parcelable.Creator {
    static void a(xa xaVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, xaVar.a);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, xaVar.f4042b, false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 3, xaVar.c);
        com.google.android.gms.common.internal.safeparcel.b.n(parcel, 4, xaVar.d, false);
        com.google.android.gms.common.internal.safeparcel.b.i(parcel, 5, null, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 6, xaVar.f4043e, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 7, xaVar.f, false);
        com.google.android.gms.common.internal.safeparcel.b.g(parcel, 8, xaVar.g, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        Long lU = null;
        Float fP = null;
        String strE2 = null;
        String strE3 = null;
        Double dN = null;
        long jT = 0;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    iS = SafeParcelReader.s(parcel, iQ);
                    break;
                case 2:
                    strE = SafeParcelReader.e(parcel, iQ);
                    break;
                case 3:
                    jT = SafeParcelReader.t(parcel, iQ);
                    break;
                case 4:
                    lU = SafeParcelReader.u(parcel, iQ);
                    break;
                case 5:
                    fP = SafeParcelReader.p(parcel, iQ);
                    break;
                case 6:
                    strE2 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 7:
                    strE3 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 8:
                    dN = SafeParcelReader.n(parcel, iQ);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new xa(iS, strE, jT, lU, fP, strE2, strE3, dN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new xa[i];
    }
}
