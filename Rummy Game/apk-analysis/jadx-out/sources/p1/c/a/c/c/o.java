package p1.c.a.c.c;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Parcelable.Creator<b> {
    static void a(b bVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, bVar.T(), false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 3, bVar.G(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 4, bVar.H(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 5, bVar.L());
        com.google.android.gms.common.internal.safeparcel.b.f(parcel, 6, bVar.a0(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ b createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        DataHolder dataHolder = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        byte[] bArrB = null;
        long jT = 0;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 2) {
                strE = SafeParcelReader.e(parcel, iQ);
            } else if (iK == 3) {
                dataHolder = (DataHolder) SafeParcelReader.d(parcel, iQ, DataHolder.CREATOR);
            } else if (iK == 4) {
                parcelFileDescriptor = (ParcelFileDescriptor) SafeParcelReader.d(parcel, iQ, ParcelFileDescriptor.CREATOR);
            } else if (iK == 5) {
                jT = SafeParcelReader.t(parcel, iQ);
            } else if (iK != 6) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                bArrB = SafeParcelReader.b(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new b(strE, dataHolder, parcelFileDescriptor, jT, bArrB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ b[] newArray(int i) {
        return new b[i];
    }
}
