package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class g extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<g> CREATOR = new r1();
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f3576b;
    int c;
    String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    IBinder f3577e;
    Scope[] f;
    Bundle g;
    Account h;
    com.google.android.gms.common.d[] i;
    com.google.android.gms.common.d[] j;
    boolean k;
    int l;
    boolean m;
    private String n;

    g(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, com.google.android.gms.common.d[] dVarArr, com.google.android.gms.common.d[] dVarArr2, boolean z, int i4, boolean z2, String str2) {
        this.a = i;
        this.f3576b = i2;
        this.c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.d = "com.google.android.gms";
        } else {
            this.d = str;
        }
        if (i < 2) {
            this.h = iBinder != null ? a.m(k.a.k(iBinder)) : null;
        } else {
            this.f3577e = iBinder;
            this.h = account;
        }
        this.f = scopeArr;
        this.g = bundle;
        this.i = dVarArr;
        this.j = dVarArr2;
        this.k = z;
        this.l = i4;
        this.m = z2;
        this.n = str2;
    }

    public final String G() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        r1.a(this, parcel, i);
    }

    public g(int i, String str) {
        this.a = 6;
        this.c = com.google.android.gms.common.f.a;
        this.f3576b = i;
        this.k = true;
        this.n = str;
    }
}
