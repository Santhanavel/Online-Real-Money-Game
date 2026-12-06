package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class e8 implements qb {
    private final d8 a;

    private e8(d8 d8Var) {
        b9.f(d8Var, "output");
        this.a = d8Var;
        d8Var.a = this;
    }

    public static e8 K(d8 d8Var) {
        e8 e8Var = d8Var.a;
        return e8Var != null ? e8Var : new e8(d8Var);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void A(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).intValue();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void B(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).doubleValue();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void C(int i, long j) throws IOException {
        this.a.v(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    @Deprecated
    public final void D(int i) throws IOException {
        this.a.s(i, 3);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void E(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).floatValue();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void F(int i, long j) throws IOException {
        this.a.m(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void G(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                d8 d8Var = this.a;
                long jLongValue = ((Long) list.get(i2)).longValue();
                d8Var.v(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iB += d8.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.a.u(iB);
        while (i2 < list.size()) {
            d8 d8Var2 = this.a;
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            d8Var2.w((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void H(int i, Object obj, ia iaVar) throws IOException {
        d8 d8Var = this.a;
        d8Var.s(i, 3);
        iaVar.h((x9) obj, d8Var.a);
        d8Var.s(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void I(int i, long j) throws IOException {
        this.a.v(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.measurement.qb
    @Deprecated
    public final void J(int i) throws IOException {
        this.a.s(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void a(int i, int i2) throws IOException {
        this.a.t(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void b(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).longValue();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void c(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.j(i, (w7) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void d(int i, Object obj, ia iaVar) throws IOException {
        Object obj2 = (x9) obj;
        b8 b8Var = (b8) this.a;
        b8Var.u((i << 3) | 2);
        i7 i7Var = (i7) obj2;
        int iG = i7Var.g();
        if (iG == -1) {
            iG = iaVar.e(i7Var);
            i7Var.i(iG);
        }
        b8Var.u(iG);
        iaVar.h(obj2, b8Var.a);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void e(int i, int i2) throws IOException {
        this.a.k(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void f(int i, boolean z) throws IOException {
        this.a.i(i, z);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void g(int i, w7 w7Var) throws IOException {
        this.a.j(i, w7Var);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void h(int i, int i2) throws IOException {
        this.a.t(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void i(int i, String str) throws IOException {
        this.a.r(i, str);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void j(int i, long j) throws IOException {
        this.a.v(i, j);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.qb
    public final void k(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.i(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).booleanValue();
            i3++;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.h(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void l(int i, long j) throws IOException {
        this.a.m(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void m(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.t(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += d8.a(((Integer) list.get(i3)).intValue());
        }
        this.a.u(iA);
        while (i2 < list.size()) {
            this.a.u(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void n(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).intValue();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void o(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += d8.z(((Integer) list.get(i3)).intValue());
        }
        this.a.u(iZ);
        while (i2 < list.size()) {
            this.a.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void p(int i, int i2) throws IOException {
        this.a.o(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void q(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += d8.z(((Integer) list.get(i3)).intValue());
        }
        this.a.u(iZ);
        while (i2 < list.size()) {
            this.a.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void r(int i, int i2) throws IOException {
        this.a.o(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void s(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof e9)) {
            while (i2 < list.size()) {
                this.a.r(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        e9 e9Var = (e9) list;
        while (i2 < list.size()) {
            Object objN = e9Var.N(i2);
            if (objN instanceof String) {
                this.a.r(i, (String) objN);
            } else {
                this.a.j(i, (w7) objN);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void t(int i, double d) throws IOException {
        this.a.m(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void u(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).longValue();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void v(int i, int i2) throws IOException {
        this.a.k(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void w(int i, float f) throws IOException {
        this.a.k(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void x(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                d8 d8Var = this.a;
                int iIntValue = ((Integer) list.get(i2)).intValue();
                d8Var.t(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iA += d8.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.a.u(iA);
        while (i2 < list.size()) {
            d8 d8Var2 = this.a;
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            d8Var2.u((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void y(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += d8.b(((Long) list.get(i3)).longValue());
        }
        this.a.u(iB);
        while (i2 < list.size()) {
            this.a.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final void z(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += d8.b(((Long) list.get(i3)).longValue());
        }
        this.a.u(iB);
        while (i2 < list.size()) {
            this.a.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
