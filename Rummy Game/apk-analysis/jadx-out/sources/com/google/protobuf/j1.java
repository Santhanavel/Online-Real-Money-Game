package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j1 {
    private static final j1 f = new j1(0, new int[0], new Object[0], false);
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f4949b;
    private Object[] c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4950e;

    private j1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b() {
        int i = this.a;
        if (i == this.f4949b.length) {
            int i2 = this.a + (i < 4 ? 8 : i >> 1);
            this.f4949b = Arrays.copyOf(this.f4949b, i2);
            this.c = Arrays.copyOf(this.c, i2);
        }
    }

    public static j1 c() {
        return f;
    }

    private static int f(int[] iArr, int i) {
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        return i2;
    }

    private static int g(Object[] objArr, int i) {
        int iHashCode = 17;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + objArr[i2].hashCode();
        }
        return iHashCode;
    }

    static j1 i(j1 j1Var, j1 j1Var2) {
        int i = j1Var.a + j1Var2.a;
        int[] iArrCopyOf = Arrays.copyOf(j1Var.f4949b, i);
        System.arraycopy(j1Var2.f4949b, 0, iArrCopyOf, j1Var.a, j1Var2.a);
        Object[] objArrCopyOf = Arrays.copyOf(j1Var.c, i);
        System.arraycopy(j1Var2.c, 0, objArrCopyOf, j1Var.a, j1Var2.a);
        return new j1(i, iArrCopyOf, objArrCopyOf, true);
    }

    static j1 j() {
        return new j1();
    }

    private static boolean k(Object[] objArr, Object[] objArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    private static boolean n(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static void p(int i, Object obj, Writer writer) throws IOException {
        int iA = WireFormat.a(i);
        int iB = WireFormat.b(i);
        if (iB == 0) {
            writer.q(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            writer.k(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            writer.v(iA, (h) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            writer.f(iA, ((Integer) obj).intValue());
        } else if (writer.l() == Writer.FieldOrder.ASCENDING) {
            writer.u(iA);
            ((j1) obj).q(writer);
            writer.H(iA);
        } else {
            writer.H(iA);
            ((j1) obj).q(writer);
            writer.u(iA);
        }
    }

    void a() {
        if (!this.f4950e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iX;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.f4949b[i3];
            int iA = WireFormat.a(i4);
            int iB = WireFormat.b(i4);
            if (iB == 0) {
                iX = CodedOutputStream.X(iA, ((Long) this.c[i3]).longValue());
            } else if (iB == 1) {
                iX = CodedOutputStream.o(iA, ((Long) this.c[i3]).longValue());
            } else if (iB == 2) {
                iX = CodedOutputStream.g(iA, (h) this.c[i3]);
            } else if (iB == 3) {
                iX = (CodedOutputStream.U(iA) * 2) + ((j1) this.c[i3]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iX = CodedOutputStream.m(iA, ((Integer) this.c[i3]).intValue());
            }
            i2 += iX;
        }
        this.d = i2;
        return i2;
    }

    public int e() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int I = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            I += CodedOutputStream.I(WireFormat.a(this.f4949b[i2]), (h) this.c[i2]);
        }
        this.d = I;
        return I;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        int i = this.a;
        return i == j1Var.a && n(this.f4949b, j1Var.f4949b, i) && k(this.c, j1Var.c, this.a);
    }

    public void h() {
        this.f4950e = false;
    }

    public int hashCode() {
        int i = this.a;
        return ((((527 + i) * 31) + f(this.f4949b, i)) * 31) + g(this.c, this.a);
    }

    final void l(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            p0.c(sb, i, String.valueOf(WireFormat.a(this.f4949b[i2])), this.c[i2]);
        }
    }

    void m(int i, Object obj) {
        a();
        b();
        int[] iArr = this.f4949b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    void o(Writer writer) throws IOException {
        if (writer.l() == Writer.FieldOrder.DESCENDING) {
            for (int i = this.a - 1; i >= 0; i--) {
                writer.e(WireFormat.a(this.f4949b[i]), this.c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            writer.e(WireFormat.a(this.f4949b[i2]), this.c[i2]);
        }
    }

    public void q(Writer writer) throws IOException {
        if (this.a == 0) {
            return;
        }
        if (writer.l() == Writer.FieldOrder.ASCENDING) {
            for (int i = 0; i < this.a; i++) {
                p(this.f4949b[i], this.c[i], writer);
            }
            return;
        }
        for (int i2 = this.a - 1; i2 >= 0; i2--) {
            p(this.f4949b[i2], this.c[i2], writer);
        }
    }

    private j1(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.f4949b = iArr;
        this.c = objArr;
        this.f4950e = z;
    }
}
