package p1.c.a.c.b.i;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends com.google.android.gms.common.internal.safeparcel.a {
    final LocationRequest a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List<com.google.android.gms.common.internal.d> f6965b;
    final String c;
    final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f6966e;
    final boolean f;
    final String g;
    final boolean h;
    boolean i;
    String j;
    long k;
    static final List<com.google.android.gms.common.internal.d> l = Collections.emptyList();
    public static final Parcelable.Creator<u> CREATOR = new v();

    u(LocationRequest locationRequest, List<com.google.android.gms.common.internal.d> list, String str, boolean z, boolean z2, boolean z3, String str2, boolean z4, boolean z5, String str3, long j) {
        this.a = locationRequest;
        this.f6965b = list;
        this.c = str;
        this.d = z;
        this.f6966e = z2;
        this.f = z3;
        this.g = str2;
        this.h = z4;
        this.i = z5;
        this.j = str3;
        this.k = j;
    }

    public static u G(String str, LocationRequest locationRequest) {
        return new u(locationRequest, l, null, false, false, false, null, false, false, null, Long.MAX_VALUE);
    }

    public final u H(String str) {
        this.j = str;
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (com.google.android.gms.common.internal.p.b(this.a, uVar.a) && com.google.android.gms.common.internal.p.b(this.f6965b, uVar.f6965b) && com.google.android.gms.common.internal.p.b(this.c, uVar.c) && this.d == uVar.d && this.f6966e == uVar.f6966e && this.f == uVar.f && com.google.android.gms.common.internal.p.b(this.g, uVar.g) && this.h == uVar.h && this.i == uVar.i && com.google.android.gms.common.internal.p.b(this.j, uVar.j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        if (this.c != null) {
            sb.append(" tag=");
            sb.append(this.c);
        }
        if (this.g != null) {
            sb.append(" moduleId=");
            sb.append(this.g);
        }
        if (this.j != null) {
            sb.append(" contextAttributionTag=");
            sb.append(this.j);
        }
        sb.append(" hideAppOps=");
        sb.append(this.d);
        sb.append(" clients=");
        sb.append(this.f6965b);
        sb.append(" forceCoarseLocation=");
        sb.append(this.f6966e);
        if (this.f) {
            sb.append(" exemptFromBackgroundThrottle");
        }
        if (this.h) {
            sb.append(" locationSettingsIgnored");
        }
        if (this.i) {
            sb.append(" inaccurateLocationsDelayed");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 1, this.a, i, false);
        com.google.android.gms.common.internal.safeparcel.b.t(parcel, 5, this.f6965b, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 6, this.c, false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 7, this.d);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 8, this.f6966e);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 9, this.f);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 10, this.g, false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 11, this.h);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 12, this.i);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 13, this.j, false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 14, this.k);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
