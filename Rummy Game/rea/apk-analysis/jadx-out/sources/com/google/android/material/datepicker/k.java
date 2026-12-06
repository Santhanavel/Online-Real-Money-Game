package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: Month.java */
/* JADX INFO: loaded from: classes2.dex */
final class k implements Comparable<k>, Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new a();
    private final Calendar a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4149b;
    final int c;
    final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f4150e;
    final int f;
    final long g;

    /* JADX INFO: compiled from: Month.java */
    static class a implements Parcelable.Creator<k> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k createFromParcel(Parcel parcel) {
            return k.b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k[] newArray(int i) {
            return new k[i];
        }
    }

    private k(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarD = q.d(calendar);
        this.a = calendarD;
        this.c = calendarD.get(2);
        this.d = this.a.get(1);
        this.f4150e = this.a.getMaximum(7);
        this.f = this.a.getActualMaximum(5);
        this.f4149b = q.n().format(this.a.getTime());
        this.g = this.a.getTimeInMillis();
    }

    static k b(int i, int i2) {
        Calendar calendarK = q.k();
        calendarK.set(1, i);
        calendarK.set(2, i2);
        return new k(calendarK);
    }

    static k c(long j) {
        Calendar calendarK = q.k();
        calendarK.setTimeInMillis(j);
        return new k(calendarK);
    }

    static k j() {
        return new k(q.i());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(k kVar) {
        return this.a.compareTo(kVar.a);
    }

    int d() {
        int firstDayOfWeek = this.a.get(7) - this.a.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f4150e : firstDayOfWeek;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    long e(int i) {
        Calendar calendarD = q.d(this.a);
        calendarD.set(5, i);
        return calendarD.getTimeInMillis();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.c == kVar.c && this.d == kVar.d;
    }

    String f() {
        return this.f4149b;
    }

    long g() {
        return this.a.getTimeInMillis();
    }

    k h(int i) {
        Calendar calendarD = q.d(this.a);
        calendarD.add(2, i);
        return new k(calendarD);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    int i(k kVar) {
        if (this.a instanceof GregorianCalendar) {
            return ((kVar.d - this.d) * 12) + (kVar.c - this.c);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.d);
        parcel.writeInt(this.c);
    }
}
