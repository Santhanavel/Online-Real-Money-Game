package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r1 extends m1 implements s1 {
    public r1() {
        super("com.google.android.play.core.assetpacks.protocol.IAssetModuleServiceCallback");
    }

    @Override // com.google.android.play.core.internal.m1
    protected final boolean j(int i, Parcel parcel) throws RemoteException {
        switch (i) {
            case 2:
                N0(parcel.readInt(), (Bundle) n1.a(parcel, Bundle.CREATOR));
                return true;
            case 3:
                int i2 = parcel.readInt();
                b0(i2);
                return true;
            case 4:
                int i3 = parcel.readInt();
                F0(i3);
                return true;
            case 5:
                B1(parcel.createTypedArrayList(Bundle.CREATOR));
                return true;
            case 6:
                Bundle bundle = (Bundle) n1.a(parcel, Bundle.CREATOR);
                a0(bundle);
                return true;
            case 7:
                x1((Bundle) n1.a(parcel, Bundle.CREATOR));
                return true;
            case 8:
                Bundle bundle2 = (Bundle) n1.a(parcel, Bundle.CREATOR);
                d1(bundle2);
                return true;
            case 9:
            default:
                return false;
            case 10:
                Bundle bundle3 = (Bundle) n1.a(parcel, Bundle.CREATOR);
                K0(bundle3);
                return true;
            case 11:
                j1((Bundle) n1.a(parcel, Bundle.CREATOR), (Bundle) n1.a(parcel, Bundle.CREATOR));
                return true;
            case 12:
                y1((Bundle) n1.a(parcel, Bundle.CREATOR), (Bundle) n1.a(parcel, Bundle.CREATOR));
                return true;
            case 13:
                I1((Bundle) n1.a(parcel, Bundle.CREATOR), (Bundle) n1.a(parcel, Bundle.CREATOR));
                return true;
            case 14:
                U0();
                return true;
            case 15:
                P1();
                return true;
        }
    }
}
