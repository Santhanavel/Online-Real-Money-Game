package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: DynamicLinkDataCreator.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements Parcelable.Creator<b> {
    static void c(b bVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 1, bVar.L(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, bVar.H(), false);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 3, bVar.a0());
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 4, bVar.G());
        com.google.android.gms.common.internal.safeparcel.b.e(parcel, 5, bVar.T(), false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 6, bVar.i0(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        String strE2 = null;
        Bundle bundleA = null;
        Uri uri = null;
        long jT = 0;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    strE = SafeParcelReader.e(parcel, iQ);
                    break;
                case 2:
                    strE2 = SafeParcelReader.e(parcel, iQ);
                    break;
                case 3:
                    iS = SafeParcelReader.s(parcel, iQ);
                    break;
                case 4:
                    jT = SafeParcelReader.t(parcel, iQ);
                    break;
                case 5:
                    bundleA = SafeParcelReader.a(parcel, iQ);
                    break;
                case 6:
                    uri = (Uri) SafeParcelReader.d(parcel, iQ, Uri.CREATOR);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new b(strE, strE2, iS, jT, bundleA, uri);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b[] newArray(int i) {
        return new b[i];
    }
}
