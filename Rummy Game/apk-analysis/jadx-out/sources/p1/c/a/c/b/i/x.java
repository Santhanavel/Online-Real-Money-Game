package p1.c.a.c.b.i;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements Parcelable.Creator<w> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ w createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        u uVar = null;
        IBinder iBinderR = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderR2 = null;
        IBinder iBinderR3 = null;
        int iS = 1;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    iS = SafeParcelReader.s(parcel, iQ);
                    break;
                case 2:
                    uVar = (u) SafeParcelReader.d(parcel, iQ, u.CREATOR);
                    break;
                case 3:
                    iBinderR = SafeParcelReader.r(parcel, iQ);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.d(parcel, iQ, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderR2 = SafeParcelReader.r(parcel, iQ);
                    break;
                case 6:
                    iBinderR3 = SafeParcelReader.r(parcel, iQ);
                    break;
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new w(iS, uVar, iBinderR, pendingIntent, iBinderR2, iBinderR3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ w[] newArray(int i) {
        return new w[i];
    }
}
