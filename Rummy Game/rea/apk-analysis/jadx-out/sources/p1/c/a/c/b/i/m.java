package p1.c.a.c.b.i;

import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class m extends com.google.android.gms.location.u {
    private final com.google.android.gms.common.api.internal.j<com.google.android.gms.location.b> a;

    m(com.google.android.gms.common.api.internal.j<com.google.android.gms.location.b> jVar) {
        this.a = jVar;
    }

    public final synchronized void E() {
        this.a.a();
    }

    @Override // com.google.android.gms.location.v
    public final void H(LocationResult locationResult) {
        this.a.c(new k(this, locationResult));
    }

    @Override // com.google.android.gms.location.v
    public final void f0(LocationAvailability locationAvailability) {
        this.a.c(new l(this, locationAvailability));
    }
}
