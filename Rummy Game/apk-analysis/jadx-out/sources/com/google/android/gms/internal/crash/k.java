package com.google.android.gms.internal.crash;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface k extends IInterface {
    boolean F() throws RemoteException;

    void J0(com.google.android.gms.dynamic.a aVar) throws RemoteException;

    void O1(com.google.android.gms.dynamic.a aVar, i iVar) throws RemoteException;

    void d(String str) throws RemoteException;

    void i0(boolean z) throws RemoteException;

    void l1(boolean z) throws RemoteException;

    void m0(List<String> list) throws RemoteException;

    void o1(String str, long j, Bundle bundle) throws RemoteException;
}
