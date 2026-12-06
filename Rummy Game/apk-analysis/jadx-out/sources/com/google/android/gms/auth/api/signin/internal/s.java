package com.google.android.gms.auth.api.signin.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface s extends IInterface {
    void B0(GoogleSignInAccount googleSignInAccount, Status status) throws RemoteException;

    void V0(Status status) throws RemoteException;

    void z0(Status status) throws RemoteException;
}
