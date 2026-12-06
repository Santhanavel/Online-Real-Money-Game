package com.google.android.gms.location;

import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a extends com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> {
    public a(@RecentlyNonNull Context context) {
        super(context, d.a, com.google.android.gms.common.api.a.d.F, new com.google.android.gms.common.api.internal.a());
    }

    private final Task<Void> z(final p1.c.a.c.b.i.u uVar, final b bVar, Looper looper, final n nVar, int i) {
        final com.google.android.gms.common.api.internal.j jVarA = com.google.android.gms.common.api.internal.k.a(bVar, p1.c.a.c.b.i.z.a(looper), b.class.getSimpleName());
        final k kVar = new k(this, jVarA);
        com.google.android.gms.common.api.internal.p pVar = new com.google.android.gms.common.api.internal.p(this, kVar, bVar, nVar, uVar, jVarA) { // from class: com.google.android.gms.location.j
            private final a a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final p f3828b;
            private final b c;
            private final n d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final p1.c.a.c.b.i.u f3829e;
            private final com.google.android.gms.common.api.internal.j f;

            {
                this.a = this;
                this.f3828b = kVar;
                this.c = bVar;
                this.d = nVar;
                this.f3829e = uVar;
                this.f = jVarA;
            }

            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                this.a.x(this.f3828b, this.c, this.d, this.f3829e, this.f, (p1.c.a.c.b.i.s) obj, (com.google.android.gms.tasks.f) obj2);
            }
        };
        com.google.android.gms.common.api.internal.o.a aVarA = com.google.android.gms.common.api.internal.o.a();
        aVarA.b(pVar);
        aVarA.d(kVar);
        aVarA.e(jVarA);
        aVarA.c(i);
        return g(aVarA.a());
    }

    @RecentlyNonNull
    public Task<Location> u() {
        com.google.android.gms.common.api.internal.t.a aVarA = com.google.android.gms.common.api.internal.t.a();
        aVarA.b(new com.google.android.gms.common.api.internal.p(this) { // from class: com.google.android.gms.location.p0
            private final a a;

            {
                this.a = this;
            }

            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                this.a.y((p1.c.a.c.b.i.s) obj, (com.google.android.gms.tasks.f) obj2);
            }
        });
        aVarA.e(2414);
        return f(aVarA.a());
    }

    @RecentlyNonNull
    public Task<Void> v(@RecentlyNonNull b bVar) {
        return com.google.android.gms.common.api.internal.u.c(h(com.google.android.gms.common.api.internal.k.b(bVar, b.class.getSimpleName())));
    }

    @RecentlyNonNull
    public Task<Void> w(@RecentlyNonNull LocationRequest locationRequest, @RecentlyNonNull b bVar, @RecentlyNonNull Looper looper) {
        return z(p1.c.a.c.b.i.u.G(null, locationRequest), bVar, looper, null, 2436);
    }

    final /* synthetic */ void x(final p pVar, final b bVar, final n nVar, p1.c.a.c.b.i.u uVar, com.google.android.gms.common.api.internal.j jVar, p1.c.a.c.b.i.s sVar, com.google.android.gms.tasks.f fVar) throws RemoteException {
        m mVar = new m(fVar, new n(this, pVar, bVar, nVar) { // from class: com.google.android.gms.location.q0
            private final a a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final p f3836b;
            private final b c;
            private final n d;

            {
                this.a = this;
                this.f3836b = pVar;
                this.c = bVar;
                this.d = nVar;
            }

            @Override // com.google.android.gms.location.n
            public final void zza() {
                a aVar = this.a;
                p pVar2 = this.f3836b;
                b bVar2 = this.c;
                n nVar2 = this.d;
                pVar2.c(false);
                aVar.v(bVar2);
                if (nVar2 != null) {
                    nVar2.zza();
                }
            }
        });
        uVar.H(n());
        sVar.r0(uVar, jVar, mVar);
    }

    final /* synthetic */ void y(p1.c.a.c.b.i.s sVar, com.google.android.gms.tasks.f fVar) throws RemoteException {
        fVar.c(sVar.u0(n()));
    }
}
