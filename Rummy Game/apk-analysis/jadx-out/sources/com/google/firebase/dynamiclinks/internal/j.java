package com.google.firebase.dynamiclinks.internal;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ShortDynamicLinkImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends com.google.android.gms.common.internal.safeparcel.a implements com.google.firebase.dynamiclinks.d {
    public static final Parcelable.Creator<j> CREATOR = new k();
    private final Uri a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f4675b;
    private final List<a> c;

    /* JADX INFO: compiled from: ShortDynamicLinkImpl.java */
    public static class a extends com.google.android.gms.common.internal.safeparcel.a {
        public static final Parcelable.Creator<a> CREATOR = new l();
        private final String a;

        public a(String str) {
            this.a = str;
        }

        public String G() {
            return this.a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            l.c(this, parcel, i);
        }
    }

    public j(Uri uri, Uri uri2, List<a> list) {
        this.a = uri;
        this.f4675b = uri2;
        this.c = list == null ? new ArrayList<>() : list;
    }

    public Uri G() {
        return this.f4675b;
    }

    public List<a> H() {
        return this.c;
    }

    @Override // com.google.firebase.dynamiclinks.d
    public Uri w() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        k.c(this, parcel, i);
    }
}
