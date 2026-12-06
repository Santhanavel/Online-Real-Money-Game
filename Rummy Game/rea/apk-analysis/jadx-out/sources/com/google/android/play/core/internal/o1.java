package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o1 extends l1 implements q1 {
    o1(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetModuleService");
    }

    @Override // com.google.android.play.core.internal.q1
    public final void A1(String str, Bundle bundle, s1 s1Var) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        n1.b(parcelJ, bundle);
        n1.c(parcelJ, s1Var);
        k(5, parcelJ);
    }

    @Override // com.google.android.play.core.internal.q1
    public final void H1(String str, Bundle bundle, Bundle bundle2, s1 s1Var) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        n1.b(parcelJ, bundle);
        n1.b(parcelJ, bundle2);
        n1.c(parcelJ, s1Var);
        k(6, parcelJ);
    }

    @Override // com.google.android.play.core.internal.q1
    public final void Q(String str, Bundle bundle, Bundle bundle2, s1 s1Var) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        n1.b(parcelJ, bundle);
        n1.b(parcelJ, bundle2);
        n1.c(parcelJ, s1Var);
        k(9, parcelJ);
    }

    @Override // com.google.android.play.core.internal.q1
    public final void n0(String str, Bundle bundle, s1 s1Var) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        n1.b(parcelJ, bundle);
        n1.c(parcelJ, s1Var);
        k(10, parcelJ);
    }

    @Override // com.google.android.play.core.internal.q1
    public final void o0(String str, Bundle bundle, Bundle bundle2, s1 s1Var) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        n1.b(parcelJ, bundle);
        n1.b(parcelJ, bundle2);
        n1.c(parcelJ, s1Var);
        k(11, parcelJ);
    }

    @Override // com.google.android.play.core.internal.q1
    public final void s(String str, Bundle bundle, Bundle bundle2, s1 s1Var) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        n1.b(parcelJ, bundle);
        n1.b(parcelJ, bundle2);
        n1.c(parcelJ, s1Var);
        k(7, parcelJ);
    }

    @Override // com.google.android.play.core.internal.q1
    public final void t(String str, List<Bundle> list, Bundle bundle, s1 s1Var) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeTypedList(list);
        n1.b(parcelJ, bundle);
        n1.c(parcelJ, s1Var);
        k(14, parcelJ);
    }
}
