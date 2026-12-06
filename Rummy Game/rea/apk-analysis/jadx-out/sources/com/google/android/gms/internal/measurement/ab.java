package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ab {
    private static final ab f = new ab(0, new int[0], new Object[0], false);
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f3660b;
    private Object[] c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3661e;

    private ab() {
        this(0, new int[8], new Object[8], true);
    }

    private ab(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.f3660b = iArr;
        this.c = objArr;
        this.f3661e = z;
    }

    public static ab c() {
        return f;
    }

    static ab d(ab abVar, ab abVar2) {
        int i = abVar.a + abVar2.a;
        int[] iArrCopyOf = Arrays.copyOf(abVar.f3660b, i);
        System.arraycopy(abVar2.f3660b, 0, iArrCopyOf, abVar.a, abVar2.a);
        Object[] objArrCopyOf = Arrays.copyOf(abVar.c, i);
        System.arraycopy(abVar2.c, 0, objArrCopyOf, abVar.a, abVar2.a);
        return new ab(i, iArrCopyOf, objArrCopyOf, true);
    }

    static ab e() {
        return new ab(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iA;
        int iB;
        int iA2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA3 = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.f3660b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        w7 w7Var = (w7) this.c[i2];
                        int iA4 = d8.a(i4 << 3);
                        int iD = w7Var.d();
                        iA3 += iA4 + d8.a(iD) + iD;
                    } else if (i5 == 3) {
                        int iD2 = d8.D(i4);
                        iA = iD2 + iD2;
                        iB = ((ab) this.c[i2]).a();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(zzkm.a());
                        }
                        ((Integer) this.c[i2]).intValue();
                        iA2 = d8.a(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).longValue();
                    iA2 = d8.a(i4 << 3) + 8;
                }
                iA3 += iA2;
            } else {
                long jLongValue = ((Long) this.c[i2]).longValue();
                iA = d8.a(i4 << 3);
                iB = d8.b(jLongValue);
            }
            iA2 = iA + iB;
            iA3 += iA2;
        }
        this.d = iA3;
        return iA3;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.f3660b[i2];
            w7 w7Var = (w7) this.c[i2];
            int iA2 = d8.a(8);
            int iD = w7Var.d();
            iA += iA2 + iA2 + d8.a(16) + d8.a(i3 >>> 3) + d8.a(24) + d8.a(iD) + iD;
        }
        this.d = iA;
        return iA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ab)) {
            return false;
        }
        ab abVar = (ab) obj;
        int i = this.a;
        if (i == abVar.a) {
            int[] iArr = this.f3660b;
            int[] iArr2 = abVar.f3660b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = abVar.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f() {
        this.f3661e = false;
    }

    final void g(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            z9.b(sb, i, String.valueOf(this.f3660b[i2] >>> 3), this.c[i2]);
        }
    }

    final void h(int i, Object obj) {
        if (!this.f3661e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.a;
        int[] iArr = this.f3660b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.f3660b = Arrays.copyOf(iArr, i3);
            this.c = Arrays.copyOf(this.c, i3);
        }
        int[] iArr2 = this.f3660b;
        int i4 = this.a;
        iArr2[i4] = i;
        this.c[i4] = obj;
        this.a = i4 + 1;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f3660b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void i(qb qbVar) throws IOException {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.f3660b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    qbVar.j(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    qbVar.F(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    qbVar.g(i3, (w7) obj);
                } else if (i4 == 3) {
                    qbVar.D(i3);
                    ((ab) obj).i(qbVar);
                    qbVar.J(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(zzkm.a());
                    }
                    qbVar.e(i3, ((Integer) obj).intValue());
                }
            }
        }
    }
}
