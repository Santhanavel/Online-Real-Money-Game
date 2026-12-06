package p1.c.a.c.c;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<a> CREATOR = new h();
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6973b;
    public final int c;

    public a(String str, byte[] bArr, int i) {
        this.a = str;
        this.f6973b = bArr;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, this.a, false);
        com.google.android.gms.common.internal.safeparcel.b.f(parcel, 3, this.f6973b, false);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 4, this.c);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
