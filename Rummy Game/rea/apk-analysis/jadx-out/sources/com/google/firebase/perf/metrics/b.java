package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Counter.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f4844b;

    /* JADX INFO: compiled from: Counter.java */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i) {
            return new b[i];
        }
    }

    /* synthetic */ b(Parcel parcel, a aVar) {
        this(parcel);
    }

    long a() {
        return this.f4844b.get();
    }

    String b() {
        return this.a;
    }

    public void c(long j) {
        this.f4844b.addAndGet(j);
    }

    void d(long j) {
        this.f4844b.set(j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeLong(this.f4844b.get());
    }

    public b(String str) {
        this.a = str;
        this.f4844b = new AtomicLong(0L);
    }

    private b(Parcel parcel) {
        this.a = parcel.readString();
        this.f4844b = new AtomicLong(parcel.readLong());
    }
}
