package com.google.android.gms.location;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface v extends IInterface {
    void H(LocationResult locationResult) throws RemoteException;

    void f0(LocationAvailability locationAvailability) throws RemoteException;
}
