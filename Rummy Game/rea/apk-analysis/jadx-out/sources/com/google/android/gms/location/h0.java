package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 implements Parcelable.Creator<h> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ h createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        boolean zL4 = false;
        boolean zL5 = false;
        boolean zL6 = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    zL = SafeParcelReader.l(parcel, iQ);
                    break;
                case 2:
                    zL2 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 3:
                    zL3 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 4:
                    zL4 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 5:
                    zL5 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 6:
                    zL6 = SafeParcelReader.l(parcel, iQ);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new h(zL, zL2, zL3, zL4, zL5, zL6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ h[] newArray(int i) {
        return new h[i];
    }
}
