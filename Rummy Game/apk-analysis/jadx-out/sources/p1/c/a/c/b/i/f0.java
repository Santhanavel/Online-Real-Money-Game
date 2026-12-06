package p1.c.a.c.b.i;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<f0> CREATOR = new g0();
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d0 f6962b;
    final com.google.android.gms.location.s c;
    final f d;

    f0(int i, d0 d0Var, IBinder iBinder, IBinder iBinder2) {
        this.a = i;
        this.f6962b = d0Var;
        f dVar = null;
        this.c = iBinder == null ? null : com.google.android.gms.location.r.k(iBinder);
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            dVar = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new d(iBinder2);
        }
        this.d = dVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 2, this.f6962b, i, false);
        com.google.android.gms.location.s sVar = this.c;
        com.google.android.gms.common.internal.safeparcel.b.j(parcel, 3, sVar == null ? null : sVar.asBinder(), false);
        f fVar = this.d;
        com.google.android.gms.common.internal.safeparcel.b.j(parcel, 4, fVar != null ? fVar.asBinder() : null, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
