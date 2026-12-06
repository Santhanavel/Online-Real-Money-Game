package p1.c.a.c.b.i;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<w> CREATOR = new x();
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final u f6967b;
    final com.google.android.gms.location.y c;
    final PendingIntent d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final com.google.android.gms.location.v f6968e;
    final f f;

    w(int i, u uVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        this.a = i;
        this.f6967b = uVar;
        f dVar = null;
        this.c = iBinder == null ? null : com.google.android.gms.location.x.k(iBinder);
        this.d = pendingIntent;
        this.f6968e = iBinder2 == null ? null : com.google.android.gms.location.u.k(iBinder2);
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            dVar = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new d(iBinder3);
        }
        this.f = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.os.IBinder, com.google.android.gms.location.y] */
    public static w G(com.google.android.gms.location.y yVar, f fVar) {
        if (fVar == null) {
            fVar = null;
        }
        return new w(2, null, yVar, null, null, fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.os.IBinder, com.google.android.gms.location.v] */
    public static w H(com.google.android.gms.location.v vVar, f fVar) {
        if (fVar == null) {
            fVar = null;
        }
        return new w(2, null, null, null, vVar, fVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 2, this.f6967b, i, false);
        com.google.android.gms.location.y yVar = this.c;
        com.google.android.gms.common.internal.safeparcel.b.j(parcel, 3, yVar == null ? null : yVar.asBinder(), false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 4, this.d, i, false);
        com.google.android.gms.location.v vVar = this.f6968e;
        com.google.android.gms.common.internal.safeparcel.b.j(parcel, 5, vVar == null ? null : vVar.asBinder(), false);
        f fVar = this.f;
        com.google.android.gms.common.internal.safeparcel.b.j(parcel, 6, fVar != null ? fVar.asBinder() : null, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
