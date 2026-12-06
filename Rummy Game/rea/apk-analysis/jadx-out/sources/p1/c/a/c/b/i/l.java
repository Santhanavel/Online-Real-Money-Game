package p1.c.a.c.b.i;

import com.google.android.gms.location.LocationAvailability;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class l implements com.google.android.gms.common.api.internal.j.b<com.google.android.gms.location.b> {
    final /* synthetic */ LocationAvailability a;

    l(m mVar, LocationAvailability locationAvailability) {
        this.a = locationAvailability;
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final /* bridge */ /* synthetic */ void a(com.google.android.gms.location.b bVar) {
        bVar.a(this.a);
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final void b() {
    }
}
