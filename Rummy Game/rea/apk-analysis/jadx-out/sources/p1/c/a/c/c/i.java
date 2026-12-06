package p1.c.a.c.c;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<i> CREATOR = new j();
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a[] f6977b;
    public final int c;
    private final boolean d;

    public i(long j, a[] aVarArr, int i, boolean z) {
        this.a = j;
        this.f6977b = aVarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 2, this.a);
        com.google.android.gms.common.internal.safeparcel.b.s(parcel, 3, this.f6977b, i, false);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 4, this.c);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 5, this.d);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
