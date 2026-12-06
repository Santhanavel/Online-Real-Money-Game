package p1.c.a.c.b.j;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends a implements h {
    i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.safetynet.internal.ISafetyNetService");
    }

    @Override // p1.c.a.c.b.j.h
    public final void D() throws RemoteException {
        k(13, j());
    }

    @Override // p1.c.a.c.b.j.h
    public final void L0(f fVar) throws RemoteException {
        Parcel parcelJ = j();
        c.b(parcelJ, fVar);
        k(12, parcelJ);
    }

    @Override // p1.c.a.c.b.j.h
    public final void X(f fVar, byte[] bArr, String str) throws RemoteException {
        Parcel parcelJ = j();
        c.b(parcelJ, fVar);
        parcelJ.writeByteArray(bArr);
        parcelJ.writeString(str);
        k(7, parcelJ);
    }
}
