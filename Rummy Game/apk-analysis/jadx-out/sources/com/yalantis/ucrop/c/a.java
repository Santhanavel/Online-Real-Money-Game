package com.yalantis.ucrop.c;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: AspectRatio.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0314a();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f5542b;
    private final float c;

    /* JADX INFO: renamed from: com.yalantis.ucrop.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AspectRatio.java */
    static class C0314a implements Parcelable.Creator<a> {
        C0314a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    public a(String str, float f, float f3) {
        this.a = str;
        this.f5542b = f;
        this.c = f3;
    }

    public String a() {
        return this.a;
    }

    public float b() {
        return this.f5542b;
    }

    public float c() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeFloat(this.f5542b);
        parcel.writeFloat(this.c);
    }

    protected a(Parcel parcel) {
        this.a = parcel.readString();
        this.f5542b = parcel.readFloat();
        this.c = parcel.readFloat();
    }
}
