package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class LocationAvailability extends com.google.android.gms.common.internal.safeparcel.a implements ReflectedParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new z();

    @Deprecated
    int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    int f3815b;
    long c;
    int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    i0[] f3816e;

    LocationAvailability(int i, int i2, int i3, long j, i0[] i0VarArr) {
        this.d = i;
        this.a = i2;
        this.f3815b = i3;
        this.c = j;
        this.f3816e = i0VarArr;
    }

    public boolean G() {
        return this.d < 1000;
    }

    public boolean equals(@RecentlyNonNull Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.a == locationAvailability.a && this.f3815b == locationAvailability.f3815b && this.c == locationAvailability.c && this.d == locationAvailability.d && Arrays.equals(this.f3816e, locationAvailability.f3816e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.p.c(Integer.valueOf(this.d), Integer.valueOf(this.a), Integer.valueOf(this.f3815b), Long.valueOf(this.c), this.f3816e);
    }

    @RecentlyNonNull
    public String toString() {
        boolean zG = G();
        StringBuilder sb = new StringBuilder(48);
        sb.append("LocationAvailability[isLocationAvailable: ");
        sb.append(zG);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 2, this.f3815b);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 3, this.c);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 4, this.d);
        com.google.android.gms.common.internal.safeparcel.b.s(parcel, 5, this.f3816e, i, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
