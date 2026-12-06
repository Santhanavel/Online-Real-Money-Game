package p1.c.a.c.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends p1.c.a.c.b.g.a implements f {
    h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.flags.IFlagProvider");
    }

    @Override // p1.c.a.c.a.f
    public final boolean getBooleanFlagValue(String str, boolean z, int i) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        p1.c.a.c.b.g.c.a(parcelJ, z);
        parcelJ.writeInt(i);
        Parcel parcelK = k(2, parcelJ);
        boolean zC = p1.c.a.c.b.g.c.c(parcelK);
        parcelK.recycle();
        return zC;
    }

    @Override // p1.c.a.c.a.f
    public final int getIntFlagValue(String str, int i, int i2) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeInt(i);
        parcelJ.writeInt(i2);
        Parcel parcelK = k(3, parcelJ);
        int i3 = parcelK.readInt();
        parcelK.recycle();
        return i3;
    }

    @Override // p1.c.a.c.a.f
    public final long getLongFlagValue(String str, long j, int i) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeLong(j);
        parcelJ.writeInt(i);
        Parcel parcelK = k(4, parcelJ);
        long j2 = parcelK.readLong();
        parcelK.recycle();
        return j2;
    }

    @Override // p1.c.a.c.a.f
    public final String getStringFlagValue(String str, String str2, int i) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        parcelJ.writeInt(i);
        Parcel parcelK = k(5, parcelJ);
        String string = parcelK.readString();
        parcelK.recycle();
        return string;
    }

    @Override // p1.c.a.c.a.f
    public final void init(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelJ = j();
        p1.c.a.c.b.g.c.b(parcelJ, aVar);
        m(1, parcelJ);
    }
}
