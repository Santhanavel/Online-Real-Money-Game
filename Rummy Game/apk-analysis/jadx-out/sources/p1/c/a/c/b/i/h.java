package p1.c.a.c.b.i;

import android.location.Location;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface h extends IInterface {
    void C(w wVar) throws RemoteException;

    void Q1(boolean z) throws RemoteException;

    @Deprecated
    Location c() throws RemoteException;

    Location k0(String str) throws RemoteException;

    void n(com.google.android.gms.location.e eVar, j jVar, String str) throws RemoteException;

    void y0(f0 f0Var) throws RemoteException;
}
