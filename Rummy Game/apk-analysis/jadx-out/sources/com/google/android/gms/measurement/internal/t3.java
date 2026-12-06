package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t3 extends com.google.android.gms.internal.measurement.o0 implements u3 {
    public t3() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.o0
    protected final boolean j(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                w wVar = (w) com.google.android.gms.internal.measurement.p0.a(parcel, w.CREATOR);
                hb hbVar = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                u0(wVar, hbVar);
                parcel2.writeNoException();
                return true;
            case 2:
                xa xaVar = (xa) com.google.android.gms.internal.measurement.p0.a(parcel, xa.CREATOR);
                hb hbVar2 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                t0(xaVar, hbVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                hb hbVar3 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                A0(hbVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                w wVar2 = (w) com.google.android.gms.internal.measurement.p0.a(parcel, w.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                com.google.android.gms.internal.measurement.p0.c(parcel);
                P0(wVar2, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                hb hbVar4 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                r(hbVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                hb hbVar5 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                boolean zG = com.google.android.gms.internal.measurement.p0.g(parcel);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                List listL = L(hbVar5, zG);
                parcel2.writeNoException();
                parcel2.writeTypedList(listL);
                return true;
            case 9:
                w wVar3 = (w) com.google.android.gms.internal.measurement.p0.a(parcel, w.CREATOR);
                String string3 = parcel.readString();
                com.google.android.gms.internal.measurement.p0.c(parcel);
                byte[] bArrN = N(wVar3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrN);
                return true;
            case 10:
                long j = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                com.google.android.gms.internal.measurement.p0.c(parcel);
                M0(j, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                hb hbVar6 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                String strR = R(hbVar6);
                parcel2.writeNoException();
                parcel2.writeString(strR);
                return true;
            case 12:
                d dVar = (d) com.google.android.gms.internal.measurement.p0.a(parcel, d.CREATOR);
                hb hbVar7 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                z1(dVar, hbVar7);
                parcel2.writeNoException();
                return true;
            case 13:
                d dVar2 = (d) com.google.android.gms.internal.measurement.p0.a(parcel, d.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                I(dVar2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zG2 = com.google.android.gms.internal.measurement.p0.g(parcel);
                hb hbVar8 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                List listI1 = i1(string7, string8, zG2, hbVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listI1);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zG3 = com.google.android.gms.internal.measurement.p0.g(parcel);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                List listA = A(string9, string10, string11, zG3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listA);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                hb hbVar9 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                List listC0 = C0(string12, string13, hbVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listC0);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                com.google.android.gms.internal.measurement.p0.c(parcel);
                List listY = Y(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listY);
                return true;
            case 18:
                hb hbVar10 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                r1(hbVar10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) com.google.android.gms.internal.measurement.p0.a(parcel, Bundle.CREATOR);
                hb hbVar11 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                y(bundle, hbVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                hb hbVar12 = (hb) com.google.android.gms.internal.measurement.p0.a(parcel, hb.CREATOR);
                com.google.android.gms.internal.measurement.p0.c(parcel);
                e1(hbVar12);
                parcel2.writeNoException();
                return true;
        }
    }
}
