package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: DynamicLinkData.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<b> CREATOR = new c();
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4669b;
    private int c;
    private long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bundle f4670e;
    private Uri f;

    public b(String str, String str2, int i, long j, Bundle bundle, Uri uri) {
        this.d = 0L;
        this.f4670e = null;
        this.a = str;
        this.f4669b = str2;
        this.c = i;
        this.d = j;
        this.f4670e = bundle;
        this.f = uri;
    }

    public long G() {
        return this.d;
    }

    public String H() {
        return this.f4669b;
    }

    public String L() {
        return this.a;
    }

    public Bundle T() {
        Bundle bundle = this.f4670e;
        return bundle == null ? new Bundle() : bundle;
    }

    public int a0() {
        return this.c;
    }

    public Uri i0() {
        return this.f;
    }

    public void j0(long j) {
        this.d = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        c.c(this, parcel, i);
    }
}
