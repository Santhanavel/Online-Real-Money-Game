package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Parcelable.Creator<DataHolder> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ DataHolder createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String[] strArrF = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleA = null;
        int iS = 0;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                strArrF = SafeParcelReader.f(parcel, iQ);
            } else if (iK == 2) {
                cursorWindowArr = (CursorWindow[]) SafeParcelReader.h(parcel, iQ, CursorWindow.CREATOR);
            } else if (iK == 3) {
                iS2 = SafeParcelReader.s(parcel, iQ);
            } else if (iK == 4) {
                bundleA = SafeParcelReader.a(parcel, iQ);
            } else if (iK != 1000) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                iS = SafeParcelReader.s(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        DataHolder dataHolder = new DataHolder(iS, strArrF, cursorWindowArr, iS2, bundleA);
        dataHolder.L();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder[] newArray(int i) {
        return new DataHolder[i];
    }
}
