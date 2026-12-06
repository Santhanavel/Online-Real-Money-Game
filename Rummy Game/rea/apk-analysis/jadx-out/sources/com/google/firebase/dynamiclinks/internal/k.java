package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShortDynamicLinkImplCreator.java */
/* JADX INFO: loaded from: classes2.dex */
public class k implements Parcelable.Creator<j> {
    static void c(j jVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 1, jVar.w(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 2, jVar.G(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.t(parcel, 3, jVar.H(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public j createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        Uri uri = null;
        Uri uri2 = null;
        ArrayList arrayListI = null;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            int iK = SafeParcelReader.k(iQ);
            if (iK == 1) {
                uri = (Uri) SafeParcelReader.d(parcel, iQ, Uri.CREATOR);
            } else if (iK == 2) {
                uri2 = (Uri) SafeParcelReader.d(parcel, iQ, Uri.CREATOR);
            } else if (iK != 3) {
                SafeParcelReader.w(parcel, iQ);
            } else {
                arrayListI = SafeParcelReader.i(parcel, iQ, j.a.CREATOR);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new j(uri, uri2, arrayListI);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j[] newArray(int i) {
        return new j[i];
    }
}
