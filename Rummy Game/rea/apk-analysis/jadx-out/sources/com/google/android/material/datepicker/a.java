package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: CalendarConstraints.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0233a();
    private final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f4137b;
    private final k c;
    private final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4138e;
    private final int f;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CalendarConstraints.java */
    static class C0233a implements Parcelable.Creator<a> {
        C0233a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a((k) parcel.readParcelable(k.class.getClassLoader()), (k) parcel.readParcelable(k.class.getClassLoader()), (k) parcel.readParcelable(k.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    }

    /* JADX INFO: compiled from: CalendarConstraints.java */
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f4139e = q.a(k.b(1900, 0).g);
        static final long f = q.a(k.b(2100, 11).g);
        private long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f4140b;
        private Long c;
        private c d;

        b(a aVar) {
            this.a = f4139e;
            this.f4140b = f;
            this.d = f.a(Long.MIN_VALUE);
            this.a = aVar.a.g;
            this.f4140b = aVar.f4137b.g;
            this.c = Long.valueOf(aVar.c.g);
            this.d = aVar.d;
        }

        public a a() {
            if (this.c == null) {
                long jL = h.L();
                if (this.a > jL || jL > this.f4140b) {
                    jL = this.a;
                }
                this.c = Long.valueOf(jL);
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.d);
            return new a(k.c(this.a), k.c(this.f4140b), k.c(this.c.longValue()), (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY"), null);
        }

        public b b(long j) {
            this.c = Long.valueOf(j);
            return this;
        }
    }

    /* JADX INFO: compiled from: CalendarConstraints.java */
    public interface c extends Parcelable {
        boolean c1(long j);
    }

    /* synthetic */ a(k kVar, k kVar2, k kVar3, c cVar, C0233a c0233a) {
        this(kVar, kVar2, kVar3, cVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public c e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a.equals(aVar.a) && this.f4137b.equals(aVar.f4137b) && this.c.equals(aVar.c) && this.d.equals(aVar.d);
    }

    k f() {
        return this.f4137b;
    }

    int g() {
        return this.f;
    }

    k h() {
        return this.c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.f4137b, this.c, this.d});
    }

    k i() {
        return this.a;
    }

    int j() {
        return this.f4138e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, 0);
        parcel.writeParcelable(this.f4137b, 0);
        parcel.writeParcelable(this.c, 0);
        parcel.writeParcelable(this.d, 0);
    }

    private a(k kVar, k kVar2, k kVar3, c cVar) {
        this.a = kVar;
        this.f4137b = kVar2;
        this.c = kVar3;
        this.d = cVar;
        if (kVar.compareTo(kVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (kVar3.compareTo(kVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f = kVar.i(kVar2) + 1;
        this.f4138e = (kVar2.d - kVar.d) + 1;
    }
}
