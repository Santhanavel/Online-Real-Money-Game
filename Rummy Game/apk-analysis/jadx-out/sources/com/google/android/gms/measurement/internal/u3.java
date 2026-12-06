package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface u3 extends IInterface {
    List A(String str, String str2, String str3, boolean z) throws RemoteException;

    void A0(hb hbVar) throws RemoteException;

    List C0(String str, String str2, hb hbVar) throws RemoteException;

    void I(d dVar) throws RemoteException;

    List L(hb hbVar, boolean z) throws RemoteException;

    void M0(long j, String str, String str2, String str3) throws RemoteException;

    byte[] N(w wVar, String str) throws RemoteException;

    void P0(w wVar, String str, String str2) throws RemoteException;

    String R(hb hbVar) throws RemoteException;

    List Y(String str, String str2, String str3) throws RemoteException;

    void e1(hb hbVar) throws RemoteException;

    List i1(String str, String str2, boolean z, hb hbVar) throws RemoteException;

    void r(hb hbVar) throws RemoteException;

    void r1(hb hbVar) throws RemoteException;

    void t0(xa xaVar, hb hbVar) throws RemoteException;

    void u0(w wVar, hb hbVar) throws RemoteException;

    void y(Bundle bundle, hb hbVar) throws RemoteException;

    void z1(d dVar, hb hbVar) throws RemoteException;
}
