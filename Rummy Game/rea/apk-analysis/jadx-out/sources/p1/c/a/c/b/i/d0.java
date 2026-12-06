package p1.c.a.c.b.i;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.m0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends com.google.android.gms.common.internal.safeparcel.a {
    final m0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List<com.google.android.gms.common.internal.d> f6961b;
    final String c;
    static final List<com.google.android.gms.common.internal.d> d = Collections.emptyList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final m0 f6960e = new m0();
    public static final Parcelable.Creator<d0> CREATOR = new e0();

    d0(m0 m0Var, List<com.google.android.gms.common.internal.d> list, String str) {
        this.a = m0Var;
        this.f6961b = list;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return com.google.android.gms.common.internal.p.b(this.a, d0Var.a) && com.google.android.gms.common.internal.p.b(this.f6961b, d0Var.f6961b) && com.google.android.gms.common.internal.p.b(this.c, d0Var.c);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.f6961b);
        String str = this.c;
        int length = String.valueOf(strValueOf).length();
        StringBuilder sb = new StringBuilder(length + 77 + String.valueOf(strValueOf2).length() + String.valueOf(str).length());
        sb.append("DeviceOrientationRequestInternal{deviceOrientationRequest=");
        sb.append(strValueOf);
        sb.append(", clients=");
        sb.append(strValueOf2);
        sb.append(", tag='");
        sb.append(str);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 1, this.a, i, false);
        com.google.android.gms.common.internal.safeparcel.b.t(parcel, 2, this.f6961b, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 3, this.c, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
