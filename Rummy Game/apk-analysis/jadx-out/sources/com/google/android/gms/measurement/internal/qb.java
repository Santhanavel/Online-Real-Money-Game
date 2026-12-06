package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.wc;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class qb extends pb {
    private final com.google.android.gms.internal.measurement.n3 g;
    final /* synthetic */ b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    qb(b bVar, String str, int i, com.google.android.gms.internal.measurement.n3 n3Var) {
        super(str, i);
        this.h = bVar;
        this.g = n3Var;
    }

    @Override // com.google.android.gms.measurement.internal.pb
    final int a() {
        return this.g.x();
    }

    @Override // com.google.android.gms.measurement.internal.pb
    final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.pb
    final boolean c() {
        return true;
    }

    final boolean k(Long l, Long l2, com.google.android.gms.internal.measurement.h5 h5Var, boolean z) {
        wc.b();
        boolean zB = this.h.a.z().B(this.a, r3.W);
        boolean zD = this.g.D();
        boolean zE = this.g.E();
        boolean zF = this.g.F();
        boolean z2 = zD || zE || zF;
        Boolean boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        if (z && !z2) {
            this.h.a.b().v().c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f3971b), this.g.G() ? Integer.valueOf(this.g.x()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.h3 h3VarY = this.g.y();
        boolean zD2 = h3VarY.D();
        if (h5Var.N()) {
            if (h3VarY.F()) {
                boolJ = pb.j(pb.h(h5Var.y(), h3VarY.z()), zD2);
            } else {
                this.h.a.b().w().b("No number filter for long property. property", this.h.a.D().f(h5Var.C()));
            }
        } else if (h5Var.M()) {
            if (h3VarY.F()) {
                boolJ = pb.j(pb.g(h5Var.x(), h3VarY.z()), zD2);
            } else {
                this.h.a.b().w().b("No number filter for double property. property", this.h.a.D().f(h5Var.C()));
            }
        } else if (!h5Var.P()) {
            this.h.a.b().w().b("User property has no value, property", this.h.a.D().f(h5Var.C()));
        } else if (h3VarY.H()) {
            boolJ = pb.j(pb.f(h5Var.D(), h3VarY.A(), this.h.a.b()), zD2);
        } else if (!h3VarY.F()) {
            this.h.a.b().w().b("No string or number filter defined. property", this.h.a.D().f(h5Var.C()));
        } else if (wa.N(h5Var.D())) {
            boolJ = pb.j(pb.i(h5Var.D(), h3VarY.z()), zD2);
        } else {
            this.h.a.b().w().c("Invalid user property value for Numeric number filter. property, value", this.h.a.D().f(h5Var.C()), h5Var.D());
        }
        this.h.a.b().v().b("Property filter result", boolJ == null ? "null" : boolJ);
        if (boolJ == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (zF && !boolJ.booleanValue()) {
            return true;
        }
        if (!z || this.g.D()) {
            this.d = boolJ;
        }
        if (boolJ.booleanValue() && z2 && h5Var.O()) {
            long jZ = h5Var.z();
            if (l != null) {
                jZ = l.longValue();
            }
            if (zB && this.g.D() && !this.g.E() && l2 != null) {
                jZ = l2.longValue();
            }
            if (this.g.E()) {
                this.f = Long.valueOf(jZ);
            } else {
                this.f3972e = Long.valueOf(jZ);
            }
        }
        return true;
    }
}
