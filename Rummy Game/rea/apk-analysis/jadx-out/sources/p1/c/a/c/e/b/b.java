package p1.c.a.c.e.b;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.google.android.gms.common.internal.safeparcel.a implements com.google.android.gms.common.api.i {
    public static final Parcelable.Creator<b> CREATOR = new c();
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6983b;
    private Intent c;

    public b() {
        this(2, 0, null);
    }

    @Override // com.google.android.gms.common.api.i
    public final Status getStatus() {
        return this.f6983b == 0 ? Status.f : Status.j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 2, this.f6983b);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 3, this.c, i, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    b(int i, int i2, Intent intent) {
        this.a = i;
        this.f6983b = i2;
        this.c = intent;
    }
}
