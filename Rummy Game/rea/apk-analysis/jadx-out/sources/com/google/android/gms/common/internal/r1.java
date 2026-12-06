package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class r1 implements Parcelable.Creator<g> {
    static void a(g gVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, gVar.a);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 2, gVar.f3576b);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 3, gVar.c);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 4, gVar.d, false);
        com.google.android.gms.common.internal.safeparcel.b.j(parcel, 5, gVar.f3577e, false);
        com.google.android.gms.common.internal.safeparcel.b.s(parcel, 6, gVar.f, i, false);
        com.google.android.gms.common.internal.safeparcel.b.e(parcel, 7, gVar.g, false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 8, gVar.h, i, false);
        com.google.android.gms.common.internal.safeparcel.b.s(parcel, 10, gVar.i, i, false);
        com.google.android.gms.common.internal.safeparcel.b.s(parcel, 11, gVar.j, i, false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 12, gVar.k);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 13, gVar.l);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 14, gVar.m);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 15, gVar.G(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ g createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strE = null;
        IBinder iBinderR = null;
        Scope[] scopeArr = null;
        Bundle bundleA = null;
        Account account = null;
        com.google.android.gms.common.d[] dVarArr = null;
        com.google.android.gms.common.d[] dVarArr2 = null;
        String strE2 = null;
        int iS = 0;
        int iS2 = 0;
        int iS3 = 0;
        boolean zL = false;
        int iS4 = 0;
        boolean zL2 = false;
        while (parcel.dataPosition() < iX) {
            int iQ = SafeParcelReader.q(parcel);
            switch (SafeParcelReader.k(iQ)) {
                case 1:
                    iS = SafeParcelReader.s(parcel, iQ);
                    break;
                case 2:
                    iS2 = SafeParcelReader.s(parcel, iQ);
                    break;
                case 3:
                    iS3 = SafeParcelReader.s(parcel, iQ);
                    break;
                case 4:
                    strE = SafeParcelReader.e(parcel, iQ);
                    break;
                case 5:
                    iBinderR = SafeParcelReader.r(parcel, iQ);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.h(parcel, iQ, Scope.CREATOR);
                    break;
                case 7:
                    bundleA = SafeParcelReader.a(parcel, iQ);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.d(parcel, iQ, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.w(parcel, iQ);
                    break;
                case 10:
                    dVarArr = (com.google.android.gms.common.d[]) SafeParcelReader.h(parcel, iQ, com.google.android.gms.common.d.CREATOR);
                    break;
                case 11:
                    dVarArr2 = (com.google.android.gms.common.d[]) SafeParcelReader.h(parcel, iQ, com.google.android.gms.common.d.CREATOR);
                    break;
                case 12:
                    zL = SafeParcelReader.l(parcel, iQ);
                    break;
                case 13:
                    iS4 = SafeParcelReader.s(parcel, iQ);
                    break;
                case 14:
                    zL2 = SafeParcelReader.l(parcel, iQ);
                    break;
                case 15:
                    strE2 = SafeParcelReader.e(parcel, iQ);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new g(iS, iS2, iS3, strE, iBinderR, scopeArr, bundleA, account, dVarArr, dVarArr2, zL, iS4, zL2, strE2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ g[] newArray(int i) {
        return new g[i];
    }
}
