package p1.c.a.c.b.i;

import android.location.Location;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class o implements com.google.android.gms.common.api.internal.j.b<com.google.android.gms.location.c> {
    final /* synthetic */ Location a;

    o(p pVar, Location location) {
        this.a = location;
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final /* bridge */ /* synthetic */ void a(com.google.android.gms.location.c cVar) {
        cVar.onLocationChanged(this.a);
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final void b() {
    }
}
