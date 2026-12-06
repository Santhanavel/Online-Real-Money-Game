package p1.c.a.c.e.b;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements Parcelable.Creator<h> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ h createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        ArrayList<String> arrayListG = null;
        String strE = null;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                arrayListG = SafeParcelReader.g(parcel, iQ);
            } else if (iK != 2) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                strE = SafeParcelReader.e(parcel, iQ);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new h(arrayListG, strE);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ h[] newArray(int i) {
        return new h[i];
    }
}
