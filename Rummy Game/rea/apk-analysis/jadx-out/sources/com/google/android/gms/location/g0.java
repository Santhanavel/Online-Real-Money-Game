package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 implements Parcelable.Creator<g> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ g createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        Status status = null;
        h hVar = null;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                status = (Status) SafeParcelReader.d(parcel, iQ, Status.CREATOR);
            } else if (iK != 2) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                hVar = (h) SafeParcelReader.d(parcel, iQ, h.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new g(status, hVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ g[] newArray(int i) {
        return new g[i];
    }
}
