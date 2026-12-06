package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements Parcelable.Creator<Status> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Status createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        PendingIntent pendingIntent = null;
        com.google.android.gms.common.b bVar = null;
        int iS = 0;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                iS2 = SafeParcelReader.s(parcel, iQ);
            } else if (iK == 2) {
                strE = SafeParcelReader.e(parcel, iQ);
            } else if (iK == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.d(parcel, iQ, PendingIntent.CREATOR);
            } else if (iK == 4) {
                bVar = (com.google.android.gms.common.b) SafeParcelReader.d(parcel, iQ, com.google.android.gms.common.b.CREATOR);
            } else if (iK != 1000) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                iS = SafeParcelReader.s(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new Status(iS, iS2, strE, pendingIntent, bVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status[] newArray(int i) {
        return new Status[i];
    }
}
