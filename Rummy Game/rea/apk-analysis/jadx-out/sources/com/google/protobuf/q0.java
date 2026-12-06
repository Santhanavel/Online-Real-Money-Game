package com.google.protobuf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MessageSchema.java */
/* JADX INFO: loaded from: classes2.dex */
final class q0<T> implements c1<T> {
    private static final int[] r = new int[0];
    private static final Unsafe s = m1.D();
    private final int[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f4959b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n0 f4960e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final int[] j;
    private final int k;
    private final int l;
    private final s0 m;
    private final d0 n;
    private final i1<?, ?> o;
    private final p<?> p;
    private final i0 q;

    private q0(int[] iArr, Object[] objArr, int i, int i2, n0 n0Var, boolean z, boolean z2, int[] iArr2, int i3, int i4, s0 s0Var, d0 d0Var, i1<?, ?> i1Var, p<?> pVar, i0 i0Var) {
        this.a = iArr;
        this.f4959b = objArr;
        this.c = i;
        this.d = i2;
        this.g = n0Var instanceof GeneratedMessageLite;
        this.h = z;
        this.f = pVar != null && pVar.e(n0Var);
        this.i = z2;
        this.j = iArr2;
        this.k = i3;
        this.l = i4;
        this.m = s0Var;
        this.n = d0Var;
        this.o = i1Var;
        this.p = pVar;
        this.f4960e = n0Var;
        this.q = i0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean A(Object obj, int i, c1 c1Var) {
        return c1Var.d(m1.C(obj, R(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean B(Object obj, int i, int i2) {
        List list = (List) m1.C(obj, R(i));
        if (list.isEmpty()) {
            return true;
        }
        c1 c1VarS = s(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!c1VarS.d(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.protobuf.c1] */
    private boolean C(T t2, int i, int i2) {
        Map<?, ?> mapH = this.q.h(m1.C(t2, R(i)));
        if (mapH.isEmpty()) {
            return true;
        }
        if (this.q.c(r(i2)).c.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        ?? D = 0;
        for (Object obj : mapH.values()) {
            D = D;
            if (D == 0) {
                D = y0.a().d(obj.getClass());
            }
            if (!D.d(obj)) {
                return false;
            }
        }
        return true;
    }

    private boolean D(T t2, T t3, int i) {
        long jY = Y(i) & 1048575;
        return m1.z(t2, jY) == m1.z(t3, jY);
    }

    private boolean E(T t2, int i, int i2) {
        return m1.z(t2, (long) (Y(i2) & 1048575)) == i;
    }

    private static boolean F(int i) {
        return (i & 268435456) != 0;
    }

    private static List<?> G(Object obj, long j) {
        return (List) m1.C(obj, j);
    }

    private static <T> long H(T t2, long j) {
        return m1.A(t2, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.b<ET>> void I(i1<UT, UB> i1Var, p<ET> pVar, T t2, b1 b1Var, o oVar) throws IOException {
        Object objN = null;
        Object objD = null;
        while (true) {
            try {
                int iB = b1Var.B();
                int iX = X(iB);
                if (iX >= 0) {
                    int iJ0 = j0(iX);
                    try {
                        switch (i0(iJ0)) {
                            case 0:
                                m1.O(t2, R(iJ0), b1Var.readDouble());
                                e0(t2, iX);
                                break;
                            case 1:
                                m1.P(t2, R(iJ0), b1Var.readFloat());
                                e0(t2, iX);
                                break;
                            case 2:
                                m1.R(t2, R(iJ0), b1Var.N());
                                e0(t2, iX);
                                break;
                            case 3:
                                m1.R(t2, R(iJ0), b1Var.c());
                                e0(t2, iX);
                                break;
                            case 4:
                                m1.Q(t2, R(iJ0), b1Var.I());
                                e0(t2, iX);
                                break;
                            case 5:
                                m1.R(t2, R(iJ0), b1Var.d());
                                e0(t2, iX);
                                break;
                            case 6:
                                m1.Q(t2, R(iJ0), b1Var.j());
                                e0(t2, iX);
                                break;
                            case 7:
                                m1.I(t2, R(iJ0), b1Var.k());
                                e0(t2, iX);
                                break;
                            case 8:
                                b0(t2, iJ0, b1Var);
                                e0(t2, iX);
                                break;
                            case 9:
                                if (y(t2, iX)) {
                                    m1.S(t2, R(iJ0), x.h(m1.C(t2, R(iJ0)), b1Var.D(s(iX), oVar)));
                                } else {
                                    m1.S(t2, R(iJ0), b1Var.D(s(iX), oVar));
                                    e0(t2, iX);
                                }
                                break;
                            case 10:
                                m1.S(t2, R(iJ0), b1Var.G());
                                e0(t2, iX);
                                break;
                            case 11:
                                m1.Q(t2, R(iJ0), b1Var.p());
                                e0(t2, iX);
                                break;
                            case 12:
                                int iU = b1Var.u();
                                x.e eVarQ = q(iX);
                                if (eVarQ == null || eVarQ.a(iU)) {
                                    m1.Q(t2, R(iJ0), iU);
                                    e0(t2, iX);
                                } else {
                                    objN = e1.L(iB, iU, objN, i1Var);
                                }
                                break;
                            case 13:
                                m1.Q(t2, R(iJ0), b1Var.K());
                                e0(t2, iX);
                                break;
                            case 14:
                                m1.R(t2, R(iJ0), b1Var.m());
                                e0(t2, iX);
                                break;
                            case 15:
                                m1.Q(t2, R(iJ0), b1Var.w());
                                e0(t2, iX);
                                break;
                            case 16:
                                m1.R(t2, R(iJ0), b1Var.x());
                                e0(t2, iX);
                                break;
                            case 17:
                                if (y(t2, iX)) {
                                    m1.S(t2, R(iJ0), x.h(m1.C(t2, R(iJ0)), b1Var.o(s(iX), oVar)));
                                } else {
                                    m1.S(t2, R(iJ0), b1Var.o(s(iX), oVar));
                                    e0(t2, iX);
                                }
                                break;
                            case 18:
                                b1Var.M(this.n.e(t2, R(iJ0)));
                                break;
                            case 19:
                                b1Var.H(this.n.e(t2, R(iJ0)));
                                break;
                            case 20:
                                b1Var.q(this.n.e(t2, R(iJ0)));
                                break;
                            case 21:
                                b1Var.n(this.n.e(t2, R(iJ0)));
                                break;
                            case 22:
                                b1Var.s(this.n.e(t2, R(iJ0)));
                                break;
                            case 23:
                                b1Var.P(this.n.e(t2, R(iJ0)));
                                break;
                            case 24:
                                b1Var.v(this.n.e(t2, R(iJ0)));
                                break;
                            case 25:
                                b1Var.y(this.n.e(t2, R(iJ0)));
                                break;
                            case 26:
                                c0(t2, iJ0, b1Var);
                                break;
                            case 27:
                                a0(t2, iJ0, b1Var, s(iX), oVar);
                                break;
                            case 28:
                                b1Var.L(this.n.e(t2, R(iJ0)));
                                break;
                            case 29:
                                b1Var.h(this.n.e(t2, R(iJ0)));
                                break;
                            case 30:
                                List<Integer> listE = this.n.e(t2, R(iJ0));
                                b1Var.t(listE);
                                objN = e1.A(iB, listE, q(iX), objN, i1Var);
                                break;
                            case 31:
                                b1Var.e(this.n.e(t2, R(iJ0)));
                                break;
                            case 32:
                                b1Var.r(this.n.e(t2, R(iJ0)));
                                break;
                            case 33:
                                b1Var.b(this.n.e(t2, R(iJ0)));
                                break;
                            case 34:
                                b1Var.f(this.n.e(t2, R(iJ0)));
                                break;
                            case 35:
                                b1Var.M(this.n.e(t2, R(iJ0)));
                                break;
                            case 36:
                                b1Var.H(this.n.e(t2, R(iJ0)));
                                break;
                            case 37:
                                b1Var.q(this.n.e(t2, R(iJ0)));
                                break;
                            case 38:
                                b1Var.n(this.n.e(t2, R(iJ0)));
                                break;
                            case 39:
                                b1Var.s(this.n.e(t2, R(iJ0)));
                                break;
                            case 40:
                                b1Var.P(this.n.e(t2, R(iJ0)));
                                break;
                            case 41:
                                b1Var.v(this.n.e(t2, R(iJ0)));
                                break;
                            case 42:
                                b1Var.y(this.n.e(t2, R(iJ0)));
                                break;
                            case 43:
                                b1Var.h(this.n.e(t2, R(iJ0)));
                                break;
                            case 44:
                                List<Integer> listE2 = this.n.e(t2, R(iJ0));
                                b1Var.t(listE2);
                                objN = e1.A(iB, listE2, q(iX), objN, i1Var);
                                break;
                            case 45:
                                b1Var.e(this.n.e(t2, R(iJ0)));
                                break;
                            case 46:
                                b1Var.r(this.n.e(t2, R(iJ0)));
                                break;
                            case 47:
                                b1Var.b(this.n.e(t2, R(iJ0)));
                                break;
                            case 48:
                                b1Var.f(this.n.e(t2, R(iJ0)));
                                break;
                            case 49:
                                Z(t2, R(iJ0), b1Var, s(iX), oVar);
                                break;
                            case 50:
                                J(t2, iX, r(iX), oVar, b1Var);
                                break;
                            case 51:
                                m1.S(t2, R(iJ0), Double.valueOf(b1Var.readDouble()));
                                f0(t2, iB, iX);
                                break;
                            case 52:
                                m1.S(t2, R(iJ0), Float.valueOf(b1Var.readFloat()));
                                f0(t2, iB, iX);
                                break;
                            case 53:
                                m1.S(t2, R(iJ0), Long.valueOf(b1Var.N()));
                                f0(t2, iB, iX);
                                break;
                            case 54:
                                m1.S(t2, R(iJ0), Long.valueOf(b1Var.c()));
                                f0(t2, iB, iX);
                                break;
                            case 55:
                                m1.S(t2, R(iJ0), Integer.valueOf(b1Var.I()));
                                f0(t2, iB, iX);
                                break;
                            case 56:
                                m1.S(t2, R(iJ0), Long.valueOf(b1Var.d()));
                                f0(t2, iB, iX);
                                break;
                            case 57:
                                m1.S(t2, R(iJ0), Integer.valueOf(b1Var.j()));
                                f0(t2, iB, iX);
                                break;
                            case 58:
                                m1.S(t2, R(iJ0), Boolean.valueOf(b1Var.k()));
                                f0(t2, iB, iX);
                                break;
                            case 59:
                                b0(t2, iJ0, b1Var);
                                f0(t2, iB, iX);
                                break;
                            case 60:
                                if (E(t2, iB, iX)) {
                                    m1.S(t2, R(iJ0), x.h(m1.C(t2, R(iJ0)), b1Var.D(s(iX), oVar)));
                                } else {
                                    m1.S(t2, R(iJ0), b1Var.D(s(iX), oVar));
                                    e0(t2, iX);
                                }
                                f0(t2, iB, iX);
                                break;
                            case 61:
                                m1.S(t2, R(iJ0), b1Var.G());
                                f0(t2, iB, iX);
                                break;
                            case 62:
                                m1.S(t2, R(iJ0), Integer.valueOf(b1Var.p()));
                                f0(t2, iB, iX);
                                break;
                            case 63:
                                int iU2 = b1Var.u();
                                x.e eVarQ2 = q(iX);
                                if (eVarQ2 == null || eVarQ2.a(iU2)) {
                                    m1.S(t2, R(iJ0), Integer.valueOf(iU2));
                                    f0(t2, iB, iX);
                                } else {
                                    objN = e1.L(iB, iU2, objN, i1Var);
                                }
                                break;
                            case 64:
                                m1.S(t2, R(iJ0), Integer.valueOf(b1Var.K()));
                                f0(t2, iB, iX);
                                break;
                            case 65:
                                m1.S(t2, R(iJ0), Long.valueOf(b1Var.m()));
                                f0(t2, iB, iX);
                                break;
                            case 66:
                                m1.S(t2, R(iJ0), Integer.valueOf(b1Var.w()));
                                f0(t2, iB, iX);
                                break;
                            case 67:
                                m1.S(t2, R(iJ0), Long.valueOf(b1Var.x()));
                                f0(t2, iB, iX);
                                break;
                            case 68:
                                m1.S(t2, R(iJ0), b1Var.o(s(iX), oVar));
                                f0(t2, iB, iX);
                                break;
                            default:
                                if (objN == null) {
                                    objN = i1Var.n();
                                }
                                if (!i1Var.m(objN, b1Var)) {
                                    for (int i = this.k; i < this.l; i++) {
                                        objN = n(t2, this.j[i], objN, i1Var);
                                    }
                                    if (objN != null) {
                                        i1Var.o(t2, objN);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!i1Var.q(b1Var)) {
                            if (objN == null) {
                                objN = i1Var.f(t2);
                            }
                            if (!i1Var.m(objN, b1Var)) {
                                for (int i2 = this.k; i2 < this.l; i2++) {
                                    objN = n(t2, this.j[i2], objN, i1Var);
                                }
                                if (objN != null) {
                                    i1Var.o(t2, objN);
                                    return;
                                }
                                return;
                            }
                        } else if (!b1Var.J()) {
                            for (int i3 = this.k; i3 < this.l; i3++) {
                                objN = n(t2, this.j[i3], objN, i1Var);
                            }
                            if (objN != null) {
                                i1Var.o(t2, objN);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (iB == Integer.MAX_VALUE) {
                        for (int i4 = this.k; i4 < this.l; i4++) {
                            objN = n(t2, this.j[i4], objN, i1Var);
                        }
                        if (objN != null) {
                            i1Var.o(t2, objN);
                            return;
                        }
                        return;
                    }
                    Object objB = !this.f ? null : pVar.b(oVar, this.f4960e, iB);
                    if (objB != null) {
                        if (objD == null) {
                            objD = pVar.d(t2);
                        }
                        objN = pVar.g(b1Var, objB, oVar, objD, objN, i1Var);
                    } else if (!i1Var.q(b1Var)) {
                        if (objN == null) {
                            objN = i1Var.f(t2);
                        }
                        if (i1Var.m(objN, b1Var)) {
                        }
                    } else if (b1Var.J()) {
                    }
                }
            } catch (Throwable th) {
                for (int i5 = this.k; i5 < this.l; i5++) {
                    objN = n(t2, this.j[i5], objN, i1Var);
                }
                if (objN != null) {
                    i1Var.o(t2, objN);
                }
                throw th;
            }
        }
        for (int i6 = this.k; i6 < this.l; i6++) {
            objN = n(t2, this.j[i6], objN, i1Var);
        }
        if (objN != null) {
            i1Var.o(t2, objN);
        }
    }

    private final <K, V> void J(Object obj, int i, Object obj2, o oVar, b1 b1Var) throws IOException {
        long jR = R(j0(i));
        Object objC = m1.C(obj, jR);
        if (objC == null) {
            objC = this.q.e(obj2);
            m1.S(obj, jR, objC);
        } else if (this.q.g(objC)) {
            Object objE = this.q.e(obj2);
            this.q.a(objE, objC);
            m1.S(obj, jR, objE);
            objC = objE;
        }
        b1Var.E(this.q.d(objC), this.q.c(obj2), oVar);
    }

    private void K(T t2, T t3, int i) {
        long jR = R(j0(i));
        if (y(t3, i)) {
            Object objC = m1.C(t2, jR);
            Object objC2 = m1.C(t3, jR);
            if (objC != null && objC2 != null) {
                m1.S(t2, jR, x.h(objC, objC2));
                e0(t2, i);
            } else if (objC2 != null) {
                m1.S(t2, jR, objC2);
                e0(t2, i);
            }
        }
    }

    private void L(T t2, T t3, int i) {
        int iJ0 = j0(i);
        int iQ = Q(i);
        long jR = R(iJ0);
        if (E(t3, iQ, i)) {
            Object objC = E(t2, iQ, i) ? m1.C(t2, jR) : null;
            Object objC2 = m1.C(t3, jR);
            if (objC != null && objC2 != null) {
                m1.S(t2, jR, x.h(objC, objC2));
                f0(t2, iQ, i);
            } else if (objC2 != null) {
                m1.S(t2, jR, objC2);
                f0(t2, iQ, i);
            }
        }
    }

    private void M(T t2, T t3, int i) {
        int iJ0 = j0(i);
        long jR = R(iJ0);
        int iQ = Q(i);
        switch (i0(iJ0)) {
            case 0:
                if (y(t3, i)) {
                    m1.O(t2, jR, m1.x(t3, jR));
                    e0(t2, i);
                }
                break;
            case 1:
                if (y(t3, i)) {
                    m1.P(t2, jR, m1.y(t3, jR));
                    e0(t2, i);
                }
                break;
            case 2:
                if (y(t3, i)) {
                    m1.R(t2, jR, m1.A(t3, jR));
                    e0(t2, i);
                }
                break;
            case 3:
                if (y(t3, i)) {
                    m1.R(t2, jR, m1.A(t3, jR));
                    e0(t2, i);
                }
                break;
            case 4:
                if (y(t3, i)) {
                    m1.Q(t2, jR, m1.z(t3, jR));
                    e0(t2, i);
                }
                break;
            case 5:
                if (y(t3, i)) {
                    m1.R(t2, jR, m1.A(t3, jR));
                    e0(t2, i);
                }
                break;
            case 6:
                if (y(t3, i)) {
                    m1.Q(t2, jR, m1.z(t3, jR));
                    e0(t2, i);
                }
                break;
            case 7:
                if (y(t3, i)) {
                    m1.I(t2, jR, m1.r(t3, jR));
                    e0(t2, i);
                }
                break;
            case 8:
                if (y(t3, i)) {
                    m1.S(t2, jR, m1.C(t3, jR));
                    e0(t2, i);
                }
                break;
            case 9:
                K(t2, t3, i);
                break;
            case 10:
                if (y(t3, i)) {
                    m1.S(t2, jR, m1.C(t3, jR));
                    e0(t2, i);
                }
                break;
            case 11:
                if (y(t3, i)) {
                    m1.Q(t2, jR, m1.z(t3, jR));
                    e0(t2, i);
                }
                break;
            case 12:
                if (y(t3, i)) {
                    m1.Q(t2, jR, m1.z(t3, jR));
                    e0(t2, i);
                }
                break;
            case 13:
                if (y(t3, i)) {
                    m1.Q(t2, jR, m1.z(t3, jR));
                    e0(t2, i);
                }
                break;
            case 14:
                if (y(t3, i)) {
                    m1.R(t2, jR, m1.A(t3, jR));
                    e0(t2, i);
                }
                break;
            case 15:
                if (y(t3, i)) {
                    m1.Q(t2, jR, m1.z(t3, jR));
                    e0(t2, i);
                }
                break;
            case 16:
                if (y(t3, i)) {
                    m1.R(t2, jR, m1.A(t3, jR));
                    e0(t2, i);
                }
                break;
            case 17:
                K(t2, t3, i);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.n.d(t2, t3, jR);
                break;
            case 50:
                e1.F(this.q, t2, t3, jR);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (E(t3, iQ, i)) {
                    m1.S(t2, jR, m1.C(t3, jR));
                    f0(t2, iQ, i);
                }
                break;
            case 60:
                L(t2, t3, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (E(t3, iQ, i)) {
                    m1.S(t2, jR, m1.C(t3, jR));
                    f0(t2, iQ, i);
                }
                break;
            case 68:
                L(t2, t3, i);
                break;
        }
    }

    static <T> q0<T> N(Class<T> cls, l0 l0Var, s0 s0Var, d0 d0Var, i1<?, ?> i1Var, p<?> pVar, i0 i0Var) {
        return l0Var instanceof a1 ? P((a1) l0Var, s0Var, d0Var, i1Var, pVar, i0Var) : O((g1) l0Var, s0Var, d0Var, i1Var, pVar, i0Var);
    }

    static <T> q0<T> O(g1 g1Var, s0 s0Var, d0 d0Var, i1<?, ?> i1Var, p<?> pVar, i0 i0Var) {
        int iD;
        int iD2;
        boolean z = g1Var.c() == ProtoSyntax.PROTO3;
        s[] sVarArrE = g1Var.e();
        if (sVarArrE.length == 0) {
            iD = 0;
            iD2 = 0;
        } else {
            iD = sVarArrE[0].d();
            iD2 = sVarArrE[sVarArrE.length - 1].d();
        }
        int length = sVarArrE.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i = 0;
        int i2 = 0;
        for (s sVar : sVarArrE) {
            if (sVar.j() == FieldType.MAP) {
                i++;
            } else if (sVar.j().id() >= 18 && sVar.j().id() <= 49) {
                i2++;
            }
        }
        int[] iArr2 = i > 0 ? new int[i] : null;
        int[] iArr3 = i2 > 0 ? new int[i2] : null;
        int[] iArrD = g1Var.d();
        if (iArrD == null) {
            iArrD = r;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i3 < sVarArrE.length) {
            s sVar2 = sVarArrE[i3];
            int iD3 = sVar2.d();
            h0(sVar2, iArr, i4, objArr);
            if (i5 < iArrD.length && iArrD[i5] == iD3) {
                iArrD[i5] = i4;
                i5++;
            }
            if (sVar2.j() == FieldType.MAP) {
                iArr2[i6] = i4;
                i6++;
            } else {
                if (sVar2.j().id() >= 18 && sVar2.j().id() <= 49) {
                    iArr3[i7] = (int) m1.H(sVar2.c());
                    i7++;
                }
                i3++;
                i4 += 3;
            }
            i3++;
            i4 += 3;
        }
        if (iArr2 == null) {
            iArr2 = r;
        }
        if (iArr3 == null) {
            iArr3 = r;
        }
        int[] iArr4 = new int[iArrD.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrD, 0, iArr4, 0, iArrD.length);
        System.arraycopy(iArr2, 0, iArr4, iArrD.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrD.length + iArr2.length, iArr3.length);
        return new q0<>(iArr, objArr, iD, iD2, g1Var.b(), z, true, iArr4, iArrD.length, iArrD.length + iArr2.length, s0Var, d0Var, i1Var, pVar, i0Var);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x024d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0250  */
    /* JADX WARN: Code duplicated, block: B:126:0x0268  */
    /* JADX WARN: Code duplicated, block: B:127:0x026b  */
    /* JADX WARN: Code duplicated, block: B:161:0x031a  */
    /* JADX WARN: Code duplicated, block: B:162:0x031c  */
    /* JADX WARN: Code duplicated, block: B:164:0x031f  */
    /* JADX WARN: Code duplicated, block: B:179:0x036e  */
    /* JADX WARN: Code duplicated, block: B:182:0x037c  */
    static <T> q0<T> P(a1 a1Var, s0 s0Var, d0 d0Var, i1<?, ?> i1Var, p<?> pVar, i0 i0Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int iCharAt5;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        char cCharAt;
        int i5;
        char cCharAt2;
        int i6;
        char cCharAt3;
        int i7;
        char cCharAt4;
        int i8;
        char cCharAt5;
        int i9;
        char cCharAt6;
        int i10;
        char cCharAt7;
        int i11;
        char cCharAt8;
        int i12;
        int i13;
        int i14;
        int i15;
        int iObjectFieldOffset;
        boolean z;
        int iObjectFieldOffset2;
        int i16;
        int i17;
        Field fieldD0;
        char cCharAt9;
        int i18;
        int i19;
        int i20;
        Object obj;
        Field fieldD1;
        int i21;
        Object obj2;
        Field fieldD2;
        int i22;
        char cCharAt10;
        int i23;
        char cCharAt11;
        int i24;
        char cCharAt12;
        int i25;
        char cCharAt13;
        boolean z2 = a1Var.c() == ProtoSyntax.PROTO3;
        String strE = a1Var.e();
        int length = strE.length();
        char c = 55296;
        if (strE.charAt(0) >= 55296) {
            int i26 = 1;
            while (true) {
                i = i26 + 1;
                if (strE.charAt(i26) < 55296) {
                    break;
                }
                i26 = i;
            }
        } else {
            i = 1;
        }
        int i27 = i + 1;
        int iCharAt6 = strE.charAt(i);
        if (iCharAt6 >= 55296) {
            int i28 = iCharAt6 & 8191;
            int i29 = 13;
            while (true) {
                i25 = i27 + 1;
                cCharAt13 = strE.charAt(i27);
                if (cCharAt13 < 55296) {
                    break;
                }
                i28 |= (cCharAt13 & 8191) << i29;
                i29 += 13;
                i27 = i25;
            }
            iCharAt6 = i28 | (cCharAt13 << i29);
            i27 = i25;
        }
        if (iCharAt6 == 0) {
            iArr = r;
            i3 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            iCharAt4 = 0;
            iCharAt5 = 0;
            i2 = 0;
        } else {
            int i30 = i27 + 1;
            int iCharAt7 = strE.charAt(i27);
            if (iCharAt7 >= 55296) {
                int i31 = iCharAt7 & 8191;
                int i32 = 13;
                while (true) {
                    i11 = i30 + 1;
                    cCharAt8 = strE.charAt(i30);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i31 |= (cCharAt8 & 8191) << i32;
                    i32 += 13;
                    i30 = i11;
                }
                iCharAt7 = i31 | (cCharAt8 << i32);
                i30 = i11;
            }
            int i33 = i30 + 1;
            int iCharAt8 = strE.charAt(i30);
            if (iCharAt8 >= 55296) {
                int i34 = iCharAt8 & 8191;
                int i35 = 13;
                while (true) {
                    i10 = i33 + 1;
                    cCharAt7 = strE.charAt(i33);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i34 |= (cCharAt7 & 8191) << i35;
                    i35 += 13;
                    i33 = i10;
                }
                iCharAt8 = i34 | (cCharAt7 << i35);
                i33 = i10;
            }
            int i36 = i33 + 1;
            iCharAt = strE.charAt(i33);
            if (iCharAt >= 55296) {
                int i37 = iCharAt & 8191;
                int i38 = 13;
                while (true) {
                    i9 = i36 + 1;
                    cCharAt6 = strE.charAt(i36);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt6 & 8191) << i38;
                    i38 += 13;
                    i36 = i9;
                }
                iCharAt = i37 | (cCharAt6 << i38);
                i36 = i9;
            }
            int i39 = i36 + 1;
            iCharAt2 = strE.charAt(i36);
            if (iCharAt2 >= 55296) {
                int i40 = iCharAt2 & 8191;
                int i41 = 13;
                while (true) {
                    i8 = i39 + 1;
                    cCharAt5 = strE.charAt(i39);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt5 & 8191) << i41;
                    i41 += 13;
                    i39 = i8;
                }
                iCharAt2 = i40 | (cCharAt5 << i41);
                i39 = i8;
            }
            int i42 = i39 + 1;
            iCharAt3 = strE.charAt(i39);
            if (iCharAt3 >= 55296) {
                int i43 = iCharAt3 & 8191;
                int i44 = 13;
                while (true) {
                    i7 = i42 + 1;
                    cCharAt4 = strE.charAt(i42);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt4 & 8191) << i44;
                    i44 += 13;
                    i42 = i7;
                }
                iCharAt3 = i43 | (cCharAt4 << i44);
                i42 = i7;
            }
            int i45 = i42 + 1;
            iCharAt4 = strE.charAt(i42);
            if (iCharAt4 >= 55296) {
                int i46 = iCharAt4 & 8191;
                int i47 = 13;
                while (true) {
                    i6 = i45 + 1;
                    cCharAt3 = strE.charAt(i45);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt3 & 8191) << i47;
                    i47 += 13;
                    i45 = i6;
                }
                iCharAt4 = i46 | (cCharAt3 << i47);
                i45 = i6;
            }
            int i48 = i45 + 1;
            int iCharAt9 = strE.charAt(i45);
            if (iCharAt9 >= 55296) {
                int i49 = iCharAt9 & 8191;
                int i50 = 13;
                while (true) {
                    i5 = i48 + 1;
                    cCharAt2 = strE.charAt(i48);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt2 & 8191) << i50;
                    i50 += 13;
                    i48 = i5;
                }
                iCharAt9 = i49 | (cCharAt2 << i50);
                i48 = i5;
            }
            int i51 = i48 + 1;
            iCharAt5 = strE.charAt(i48);
            if (iCharAt5 >= 55296) {
                int i52 = iCharAt5 & 8191;
                int i53 = 13;
                while (true) {
                    i4 = i51 + 1;
                    cCharAt = strE.charAt(i51);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i52 |= (cCharAt & 8191) << i53;
                    i53 += 13;
                    i51 = i4;
                }
                iCharAt5 = i52 | (cCharAt << i53);
                i51 = i4;
            }
            iArr = new int[iCharAt5 + iCharAt4 + iCharAt9];
            i2 = (iCharAt7 * 2) + iCharAt8;
            i3 = iCharAt7;
            i27 = i51;
        }
        Unsafe unsafe = s;
        Object[] objArrD = a1Var.d();
        Class<?> cls = a1Var.b().getClass();
        int[] iArr2 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 * 2];
        int i54 = iCharAt5 + iCharAt4;
        int i55 = iCharAt5;
        int i56 = i54;
        int i57 = 0;
        int i58 = 0;
        while (i27 < length) {
            int i59 = i27 + 1;
            int iCharAt10 = strE.charAt(i27);
            if (iCharAt10 >= c) {
                int i60 = iCharAt10 & 8191;
                int i61 = i59;
                int i62 = 13;
                while (true) {
                    i24 = i61 + 1;
                    cCharAt12 = strE.charAt(i61);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i60 |= (cCharAt12 & 8191) << i62;
                    i62 += 13;
                    i61 = i24;
                }
                iCharAt10 = i60 | (cCharAt12 << i62);
                i12 = i24;
            } else {
                i12 = i59;
            }
            int i63 = i12 + 1;
            int iCharAt11 = strE.charAt(i12);
            if (iCharAt11 >= c) {
                int i64 = iCharAt11 & 8191;
                int i65 = i63;
                int i66 = 13;
                while (true) {
                    i23 = i65 + 1;
                    cCharAt11 = strE.charAt(i65);
                    i13 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt11 & 8191) << i66;
                    i66 += 13;
                    i65 = i23;
                    length = i13;
                }
                iCharAt11 = i64 | (cCharAt11 << i66);
                i14 = i23;
            } else {
                i13 = length;
                i14 = i63;
            }
            int i67 = iCharAt11 & 255;
            int i68 = iCharAt5;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i57] = i58;
                i57++;
            }
            int i69 = i57;
            if (i67 >= 51) {
                int i70 = i14 + 1;
                int iCharAt12 = strE.charAt(i14);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i71 = iCharAt12 & 8191;
                    int i72 = 13;
                    while (true) {
                        i22 = i70 + 1;
                        cCharAt10 = strE.charAt(i70);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i71 |= (cCharAt10 & 8191) << i72;
                        i72 += 13;
                        i70 = i22;
                        c2 = 55296;
                    }
                    iCharAt12 = i71 | (cCharAt10 << i72);
                    i70 = i22;
                }
                int i73 = i67 - 51;
                int i74 = i70;
                if (i73 == 9 || i73 == 17) {
                    i19 = i2 + 1;
                    objArr[((i58 / 3) * 2) + 1] = objArrD[i2];
                } else {
                    if (i73 == 12 && !z2) {
                        i19 = i2 + 1;
                        objArr[((i58 / 3) * 2) + 1] = objArrD[i2];
                    }
                    i20 = iCharAt12 * 2;
                    obj = objArrD[i20];
                    if (obj instanceof Field) {
                        fieldD1 = (Field) obj;
                    } else {
                        fieldD1 = d0(cls, (String) obj);
                        objArrD[i20] = fieldD1;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldD1);
                    i21 = i20 + 1;
                    obj2 = objArrD[i21];
                    if (obj2 instanceof Field) {
                        fieldD2 = (Field) obj2;
                    } else {
                        fieldD2 = d0(cls, (String) obj2);
                        objArrD[i21] = fieldD2;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldD2);
                    strE = strE;
                    z2 = z2;
                    objArr = objArr;
                    i16 = i74;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i17 = 0;
                }
                i2 = i19;
                i20 = iCharAt12 * 2;
                obj = objArrD[i20];
                if (obj instanceof Field) {
                    fieldD1 = (Field) obj;
                } else {
                    fieldD1 = d0(cls, (String) obj);
                    objArrD[i20] = fieldD1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldD1);
                i21 = i20 + 1;
                obj2 = objArrD[i21];
                if (obj2 instanceof Field) {
                    fieldD2 = (Field) obj2;
                } else {
                    fieldD2 = d0(cls, (String) obj2);
                    objArrD[i21] = fieldD2;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldD2);
                strE = strE;
                z2 = z2;
                objArr = objArr;
                i16 = i74;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                iObjectFieldOffset = iObjectFieldOffset5;
                i17 = 0;
            } else {
                int i75 = i2 + 1;
                Field fieldD3 = d0(cls, (String) objArrD[i2]);
                if (i67 == 9 || i67 == 17) {
                    objArr[((i58 / 3) * 2) + 1] = fieldD3.getType();
                } else {
                    if (i67 == 27 || i67 == 49) {
                        i18 = i75 + 1;
                        objArr[((i58 / 3) * 2) + 1] = objArrD[i75];
                    } else if (i67 == 12 || i67 == 30 || i67 == 44) {
                        if (!z2) {
                            i18 = i75 + 1;
                            objArr[((i58 / 3) * 2) + 1] = objArrD[i75];
                        }
                    } else if (i67 == 50) {
                        int i76 = i55 + 1;
                        iArr[i55] = i58;
                        int i77 = (i58 / 3) * 2;
                        int i78 = i75 + 1;
                        objArr[i77] = objArrD[i75];
                        if ((iCharAt11 & 2048) != 0) {
                            i75 = i78 + 1;
                            objArr[i77 + 1] = objArrD[i78];
                            i55 = i76;
                        } else {
                            i55 = i76;
                            i15 = i78;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                        int i79 = i15;
                        if ((iCharAt11 & 4096) == 4096) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z || i67 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i16 = i14;
                            i17 = 0;
                        } else {
                            int i80 = i14 + 1;
                            int iCharAt13 = strE.charAt(i14);
                            if (iCharAt13 >= 55296) {
                                int i81 = iCharAt13 & 8191;
                                int i82 = 13;
                                while (true) {
                                    i16 = i80 + 1;
                                    cCharAt9 = strE.charAt(i80);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i81 |= (cCharAt9 & 8191) << i82;
                                    i82 += 13;
                                    i80 = i16;
                                }
                                iCharAt13 = i81 | (cCharAt9 << i82);
                            } else {
                                i16 = i80;
                            }
                            int i83 = (i3 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrD[i83];
                            if (obj3 instanceof Field) {
                                fieldD0 = (Field) obj3;
                            } else {
                                fieldD0 = d0(cls, (String) obj3);
                                objArrD[i83] = fieldD0;
                            }
                            i17 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldD0);
                        }
                        if (i67 >= 18 && i67 <= 49) {
                            iArr[i56] = iObjectFieldOffset;
                            i56++;
                        }
                        i2 = i79;
                    }
                    i15 = i18;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                    int i710 = i15;
                    if ((iCharAt11 & 4096) == 4096) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        iObjectFieldOffset2 = 1048575;
                        i16 = i14;
                        i17 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i16 = i14;
                        i17 = 0;
                    }
                    if (i67 >= 18) {
                        iArr[i56] = iObjectFieldOffset;
                        i56++;
                    }
                    i2 = i710;
                }
                i15 = i75;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                int i711 = i15;
                if ((iCharAt11 & 4096) == 4096) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    iObjectFieldOffset2 = 1048575;
                    i16 = i14;
                    i17 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i16 = i14;
                    i17 = 0;
                }
                if (i67 >= 18) {
                    iArr[i56] = iObjectFieldOffset;
                    i56++;
                }
                i2 = i711;
            }
            int i84 = i58 + 1;
            iArr2[i58] = iCharAt10;
            int i85 = i84 + 1;
            iArr2[i84] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i67 << 20) | iObjectFieldOffset;
            i58 = i85 + 1;
            iArr2[i85] = (i17 << 20) | iObjectFieldOffset2;
            z2 = z2;
            objArr = objArr;
            iCharAt = iCharAt;
            iCharAt5 = i68;
            length = i13;
            i27 = i16;
            i57 = i69;
            strE = strE;
            iCharAt2 = iCharAt2;
            c = 55296;
        }
        return new q0<>(iArr2, objArr, iCharAt, iCharAt2, a1Var.b(), z2, false, iArr, iCharAt5, i54, s0Var, d0Var, i1Var, pVar, i0Var);
    }

    private int Q(int i) {
        return this.a[i];
    }

    private static long R(int i) {
        return i & 1048575;
    }

    private static <T> boolean S(T t2, long j) {
        return ((Boolean) m1.C(t2, j)).booleanValue();
    }

    private static <T> double T(T t2, long j) {
        return ((Double) m1.C(t2, j)).doubleValue();
    }

    private static <T> float U(T t2, long j) {
        return ((Float) m1.C(t2, j)).floatValue();
    }

    private static <T> int V(T t2, long j) {
        return ((Integer) m1.C(t2, j)).intValue();
    }

    private static <T> long W(T t2, long j) {
        return ((Long) m1.C(t2, j)).longValue();
    }

    private int X(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return g0(i, 0);
    }

    private int Y(int i) {
        return this.a[i + 2];
    }

    private <E> void Z(Object obj, long j, b1 b1Var, c1<E> c1Var, o oVar) throws IOException {
        b1Var.g(this.n.e(obj, j), c1Var, oVar);
    }

    private <E> void a0(Object obj, int i, b1 b1Var, c1<E> c1Var, o oVar) throws IOException {
        b1Var.l(this.n.e(obj, R(i)), c1Var, oVar);
    }

    private void b0(Object obj, int i, b1 b1Var) throws IOException {
        if (x(i)) {
            m1.S(obj, R(i), b1Var.O());
        } else if (this.g) {
            m1.S(obj, R(i), b1Var.z());
        } else {
            m1.S(obj, R(i), b1Var.G());
        }
    }

    private void c0(Object obj, int i, b1 b1Var) throws IOException {
        if (x(i)) {
            b1Var.F(this.n.e(obj, R(i)));
        } else {
            b1Var.C(this.n.e(obj, R(i)));
        }
    }

    private static Field d0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void e0(T t2, int i) {
        int iY = Y(i);
        long j = 1048575 & iY;
        if (j == 1048575) {
            return;
        }
        m1.Q(t2, j, (1 << (iY >>> 20)) | m1.z(t2, j));
    }

    private void f0(T t2, int i, int i2) {
        m1.Q(t2, Y(i2) & 1048575, i);
    }

    private int g0(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iQ = Q(i4);
            if (i == iQ) {
                return i4;
            }
            if (i < iQ) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    private static void h0(s sVar, int[] iArr, int i, Object[] objArr) {
        int iH;
        int iId;
        long jH;
        int iH2;
        int iNumberOfTrailingZeros;
        int i2;
        Class<?> clsF;
        int i3;
        v0 v0VarG = sVar.g();
        if (v0VarG == null) {
            FieldType fieldTypeJ = sVar.j();
            iH = (int) m1.H(sVar.c());
            iId = fieldTypeJ.id();
            if (fieldTypeJ.isList() || fieldTypeJ.isMap()) {
                if (sVar.a() == null) {
                    iH2 = 0;
                } else {
                    jH = m1.H(sVar.a());
                }
                iNumberOfTrailingZeros = 0;
            } else {
                Field fieldH = sVar.h();
                iH2 = fieldH == null ? 1048575 : (int) m1.H(fieldH);
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(sVar.i());
            }
            iArr[i] = sVar.d();
            int i4 = i + 1;
            if (sVar.k()) {
                i2 = 536870912;
            } else {
                i2 = 0;
            }
            iArr[i4] = (sVar.l() ? 268435456 : 0) | i2 | (iId << 20) | iH;
            iArr[i + 2] = iH2 | (iNumberOfTrailingZeros << 20);
            clsF = sVar.f();
            if (sVar.e() != null) {
                if (clsF != null) {
                    objArr[((i / 3) * 2) + 1] = clsF;
                    return;
                } else {
                    if (sVar.b() != null) {
                        objArr[((i / 3) * 2) + 1] = sVar.b();
                        return;
                    }
                    return;
                }
            }
            i3 = (i / 3) * 2;
            objArr[i3] = sVar.e();
            if (clsF != null) {
                objArr[i3 + 1] = clsF;
            } else if (sVar.b() != null) {
                objArr[i3 + 1] = sVar.b();
            }
        }
        iId = sVar.j().id() + 51;
        iH = (int) m1.H(v0VarG.b());
        jH = m1.H(v0VarG.a());
        iH2 = (int) jH;
        iNumberOfTrailingZeros = 0;
        iArr[i] = sVar.d();
        int i5 = i + 1;
        if (sVar.k()) {
            i2 = 536870912;
        } else {
            i2 = 0;
        }
        iArr[i5] = (sVar.l() ? 268435456 : 0) | i2 | (iId << 20) | iH;
        iArr[i + 2] = iH2 | (iNumberOfTrailingZeros << 20);
        clsF = sVar.f();
        if (sVar.e() != null) {
            if (clsF != null) {
                objArr[((i / 3) * 2) + 1] = clsF;
                return;
            } else {
                if (sVar.b() != null) {
                    objArr[((i / 3) * 2) + 1] = sVar.b();
                    return;
                }
                return;
            }
        }
        i3 = (i / 3) * 2;
        objArr[i3] = sVar.e();
        if (clsF != null) {
            objArr[i3 + 1] = clsF;
        } else if (sVar.b() != null) {
            objArr[i3 + 1] = sVar.b();
        }
    }

    private static int i0(int i) {
        return (i & 267386880) >>> 20;
    }

    private boolean j(T t2, T t3, int i) {
        return y(t2, i) == y(t3, i);
    }

    private int j0(int i) {
        return this.a[i + 1];
    }

    private static <T> boolean k(T t2, long j) {
        return m1.r(t2, j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void k0(T t2, Writer writer) throws IOException {
        Iterator itS;
        Map.Entry<?, ?> entry;
        int i;
        if (this.f) {
            t<T> tVarC = this.p.c(t2);
            if (tVarC.n()) {
                itS = null;
                entry = null;
            } else {
                itS = tVarC.s();
                entry = (Map.Entry) itS.next();
            }
        } else {
            itS = null;
            entry = null;
        }
        int length = this.a.length;
        Unsafe unsafe = s;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 1048575;
        int i5 = 0;
        while (i3 < length) {
            int iJ0 = j0(i3);
            int iQ = Q(i3);
            int iI0 = i0(iJ0);
            if (iI0 <= 17) {
                int i6 = this.a[i3 + 2];
                int i7 = i6 & i2;
                if (i7 != i4) {
                    i5 = unsafe.getInt(t2, i7);
                    i4 = i7;
                }
                i = 1 << (i6 >>> 20);
            } else {
                i = 0;
            }
            while (entry != null && this.p.a(entry) <= iQ) {
                this.p.j(writer, entry);
                entry = itS.hasNext() ? (Map.Entry) itS.next() : null;
            }
            long jR = R(iJ0);
            switch (iI0) {
                case 0:
                    if ((i & i5) != 0) {
                        writer.g(iQ, l(t2, jR));
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 1:
                    if ((i & i5) != 0) {
                        writer.G(iQ, p(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 2:
                    if ((i & i5) != 0) {
                        writer.q(iQ, unsafe.getLong(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 3:
                    if ((i & i5) != 0) {
                        writer.o(iQ, unsafe.getLong(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 4:
                    if ((i & i5) != 0) {
                        writer.w(iQ, unsafe.getInt(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 5:
                    if ((i & i5) != 0) {
                        writer.k(iQ, unsafe.getLong(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 6:
                    if ((i & i5) != 0) {
                        writer.f(iQ, unsafe.getInt(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 7:
                    if ((i & i5) != 0) {
                        writer.r(iQ, k(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 8:
                    if ((i & i5) != 0) {
                        o0(iQ, unsafe.getObject(t2, jR), writer);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 9:
                    if ((i & i5) != 0) {
                        writer.j(iQ, unsafe.getObject(t2, jR), s(i3));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 10:
                    if ((i & i5) != 0) {
                        writer.v(iQ, (h) unsafe.getObject(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 11:
                    if ((i & i5) != 0) {
                        writer.d(iQ, unsafe.getInt(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 12:
                    if ((i & i5) != 0) {
                        writer.J(iQ, unsafe.getInt(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 13:
                    if ((i & i5) != 0) {
                        writer.t(iQ, unsafe.getInt(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 14:
                    if ((i & i5) != 0) {
                        writer.z(iQ, unsafe.getLong(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 15:
                    if ((i & i5) != 0) {
                        writer.N(iQ, unsafe.getInt(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 16:
                    if ((i & i5) != 0) {
                        writer.F(iQ, unsafe.getLong(t2, jR));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 17:
                    if ((i & i5) != 0) {
                        writer.s(iQ, unsafe.getObject(t2, jR), s(i3));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 18:
                    e1.P(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 19:
                    e1.T(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 20:
                    e1.W(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 21:
                    e1.e0(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 22:
                    e1.V(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 23:
                    e1.S(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 24:
                    e1.R(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 25:
                    e1.N(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 26:
                    e1.c0(Q(i3), (List) unsafe.getObject(t2, jR), writer);
                    break;
                case 27:
                    e1.X(Q(i3), (List) unsafe.getObject(t2, jR), writer, s(i3));
                    break;
                case 28:
                    e1.O(Q(i3), (List) unsafe.getObject(t2, jR), writer);
                    break;
                case 29:
                    e1.d0(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 30:
                    e1.Q(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 31:
                    e1.Y(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 32:
                    e1.Z(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 33:
                    e1.a0(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 34:
                    e1.b0(Q(i3), (List) unsafe.getObject(t2, jR), writer, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 35:
                    e1.P(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 36:
                    e1.T(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 37:
                    e1.W(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 38:
                    e1.e0(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 39:
                    e1.V(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 40:
                    e1.S(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 41:
                    e1.R(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 42:
                    e1.N(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 43:
                    e1.d0(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 44:
                    e1.Q(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 45:
                    e1.Y(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 46:
                    e1.Z(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 47:
                    e1.a0(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 48:
                    e1.b0(Q(i3), (List) unsafe.getObject(t2, jR), writer, true);
                    break;
                case 49:
                    e1.U(Q(i3), (List) unsafe.getObject(t2, jR), writer, s(i3));
                    break;
                case 50:
                    n0(writer, iQ, unsafe.getObject(t2, jR), i3);
                    break;
                case 51:
                    if (E(t2, iQ, i3)) {
                        writer.g(iQ, T(t2, jR));
                    }
                    break;
                case 52:
                    if (E(t2, iQ, i3)) {
                        writer.G(iQ, U(t2, jR));
                    }
                    break;
                case 53:
                    if (E(t2, iQ, i3)) {
                        writer.q(iQ, W(t2, jR));
                    }
                    break;
                case 54:
                    if (E(t2, iQ, i3)) {
                        writer.o(iQ, W(t2, jR));
                    }
                    break;
                case 55:
                    if (E(t2, iQ, i3)) {
                        writer.w(iQ, V(t2, jR));
                    }
                    break;
                case 56:
                    if (E(t2, iQ, i3)) {
                        writer.k(iQ, W(t2, jR));
                    }
                    break;
                case 57:
                    if (E(t2, iQ, i3)) {
                        writer.f(iQ, V(t2, jR));
                    }
                    break;
                case 58:
                    if (E(t2, iQ, i3)) {
                        writer.r(iQ, S(t2, jR));
                    }
                    break;
                case 59:
                    if (E(t2, iQ, i3)) {
                        o0(iQ, unsafe.getObject(t2, jR), writer);
                    }
                    break;
                case 60:
                    if (E(t2, iQ, i3)) {
                        writer.j(iQ, unsafe.getObject(t2, jR), s(i3));
                    }
                    break;
                case 61:
                    if (E(t2, iQ, i3)) {
                        writer.v(iQ, (h) unsafe.getObject(t2, jR));
                    }
                    break;
                case 62:
                    if (E(t2, iQ, i3)) {
                        writer.d(iQ, V(t2, jR));
                    }
                    break;
                case 63:
                    if (E(t2, iQ, i3)) {
                        writer.J(iQ, V(t2, jR));
                    }
                    break;
                case 64:
                    if (E(t2, iQ, i3)) {
                        writer.t(iQ, V(t2, jR));
                    }
                    break;
                case 65:
                    if (E(t2, iQ, i3)) {
                        writer.z(iQ, W(t2, jR));
                    }
                    break;
                case 66:
                    if (E(t2, iQ, i3)) {
                        writer.N(iQ, V(t2, jR));
                    }
                    break;
                case 67:
                    if (E(t2, iQ, i3)) {
                        writer.F(iQ, W(t2, jR));
                    }
                    break;
                case 68:
                    if (E(t2, iQ, i3)) {
                        writer.s(iQ, unsafe.getObject(t2, jR), s(i3));
                    }
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        while (entry != null) {
            this.p.j(writer, entry);
            entry = itS.hasNext() ? (Map.Entry) itS.next() : null;
        }
        p0(this.o, t2, writer);
    }

    private static <T> double l(T t2, long j) {
        return m1.x(t2, j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    private void l0(T t2, Writer writer) throws IOException {
        Iterator itS;
        Map.Entry<?, ?> entry;
        if (this.f) {
            t<T> tVarC = this.p.c(t2);
            if (tVarC.n()) {
                itS = null;
                entry = null;
            } else {
                itS = tVarC.s();
                entry = (Map.Entry) itS.next();
            }
        } else {
            itS = null;
            entry = null;
        }
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int iJ0 = j0(i);
            int iQ = Q(i);
            while (entry != null && this.p.a(entry) <= iQ) {
                this.p.j(writer, entry);
                entry = itS.hasNext() ? (Map.Entry) itS.next() : null;
            }
            switch (i0(iJ0)) {
                case 0:
                    if (y(t2, i)) {
                        writer.g(iQ, l(t2, R(iJ0)));
                    }
                    break;
                case 1:
                    if (y(t2, i)) {
                        writer.G(iQ, p(t2, R(iJ0)));
                    }
                    break;
                case 2:
                    if (y(t2, i)) {
                        writer.q(iQ, H(t2, R(iJ0)));
                    }
                    break;
                case 3:
                    if (y(t2, i)) {
                        writer.o(iQ, H(t2, R(iJ0)));
                    }
                    break;
                case 4:
                    if (y(t2, i)) {
                        writer.w(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 5:
                    if (y(t2, i)) {
                        writer.k(iQ, H(t2, R(iJ0)));
                    }
                    break;
                case 6:
                    if (y(t2, i)) {
                        writer.f(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 7:
                    if (y(t2, i)) {
                        writer.r(iQ, k(t2, R(iJ0)));
                    }
                    break;
                case 8:
                    if (y(t2, i)) {
                        o0(iQ, m1.C(t2, R(iJ0)), writer);
                    }
                    break;
                case 9:
                    if (y(t2, i)) {
                        writer.j(iQ, m1.C(t2, R(iJ0)), s(i));
                    }
                    break;
                case 10:
                    if (y(t2, i)) {
                        writer.v(iQ, (h) m1.C(t2, R(iJ0)));
                    }
                    break;
                case 11:
                    if (y(t2, i)) {
                        writer.d(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 12:
                    if (y(t2, i)) {
                        writer.J(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 13:
                    if (y(t2, i)) {
                        writer.t(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 14:
                    if (y(t2, i)) {
                        writer.z(iQ, H(t2, R(iJ0)));
                    }
                    break;
                case 15:
                    if (y(t2, i)) {
                        writer.N(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 16:
                    if (y(t2, i)) {
                        writer.F(iQ, H(t2, R(iJ0)));
                    }
                    break;
                case 17:
                    if (y(t2, i)) {
                        writer.s(iQ, m1.C(t2, R(iJ0)), s(i));
                    }
                    break;
                case 18:
                    e1.P(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 19:
                    e1.T(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 20:
                    e1.W(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 21:
                    e1.e0(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 22:
                    e1.V(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 23:
                    e1.S(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 24:
                    e1.R(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 25:
                    e1.N(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 26:
                    e1.c0(Q(i), (List) m1.C(t2, R(iJ0)), writer);
                    break;
                case 27:
                    e1.X(Q(i), (List) m1.C(t2, R(iJ0)), writer, s(i));
                    break;
                case 28:
                    e1.O(Q(i), (List) m1.C(t2, R(iJ0)), writer);
                    break;
                case 29:
                    e1.d0(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 30:
                    e1.Q(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 31:
                    e1.Y(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 32:
                    e1.Z(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 33:
                    e1.a0(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 34:
                    e1.b0(Q(i), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 35:
                    e1.P(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 36:
                    e1.T(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 37:
                    e1.W(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 38:
                    e1.e0(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 39:
                    e1.V(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 40:
                    e1.S(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 41:
                    e1.R(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 42:
                    e1.N(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 43:
                    e1.d0(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 44:
                    e1.Q(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 45:
                    e1.Y(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 46:
                    e1.Z(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 47:
                    e1.a0(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 48:
                    e1.b0(Q(i), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 49:
                    e1.U(Q(i), (List) m1.C(t2, R(iJ0)), writer, s(i));
                    break;
                case 50:
                    n0(writer, iQ, m1.C(t2, R(iJ0)), i);
                    break;
                case 51:
                    if (E(t2, iQ, i)) {
                        writer.g(iQ, T(t2, R(iJ0)));
                    }
                    break;
                case 52:
                    if (E(t2, iQ, i)) {
                        writer.G(iQ, U(t2, R(iJ0)));
                    }
                    break;
                case 53:
                    if (E(t2, iQ, i)) {
                        writer.q(iQ, W(t2, R(iJ0)));
                    }
                    break;
                case 54:
                    if (E(t2, iQ, i)) {
                        writer.o(iQ, W(t2, R(iJ0)));
                    }
                    break;
                case 55:
                    if (E(t2, iQ, i)) {
                        writer.w(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 56:
                    if (E(t2, iQ, i)) {
                        writer.k(iQ, W(t2, R(iJ0)));
                    }
                    break;
                case 57:
                    if (E(t2, iQ, i)) {
                        writer.f(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 58:
                    if (E(t2, iQ, i)) {
                        writer.r(iQ, S(t2, R(iJ0)));
                    }
                    break;
                case 59:
                    if (E(t2, iQ, i)) {
                        o0(iQ, m1.C(t2, R(iJ0)), writer);
                    }
                    break;
                case 60:
                    if (E(t2, iQ, i)) {
                        writer.j(iQ, m1.C(t2, R(iJ0)), s(i));
                    }
                    break;
                case 61:
                    if (E(t2, iQ, i)) {
                        writer.v(iQ, (h) m1.C(t2, R(iJ0)));
                    }
                    break;
                case 62:
                    if (E(t2, iQ, i)) {
                        writer.d(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 63:
                    if (E(t2, iQ, i)) {
                        writer.J(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 64:
                    if (E(t2, iQ, i)) {
                        writer.t(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 65:
                    if (E(t2, iQ, i)) {
                        writer.z(iQ, W(t2, R(iJ0)));
                    }
                    break;
                case 66:
                    if (E(t2, iQ, i)) {
                        writer.N(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 67:
                    if (E(t2, iQ, i)) {
                        writer.F(iQ, W(t2, R(iJ0)));
                    }
                    break;
                case 68:
                    if (E(t2, iQ, i)) {
                        writer.s(iQ, m1.C(t2, R(iJ0)), s(i));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.p.j(writer, entry);
            entry = itS.hasNext() ? (Map.Entry) itS.next() : null;
        }
        p0(this.o, t2, writer);
    }

    private boolean m(T t2, T t3, int i) {
        int iJ0 = j0(i);
        long jR = R(iJ0);
        switch (i0(iJ0)) {
            case 0:
                return j(t2, t3, i) && Double.doubleToLongBits(m1.x(t2, jR)) == Double.doubleToLongBits(m1.x(t3, jR));
            case 1:
                return j(t2, t3, i) && Float.floatToIntBits(m1.y(t2, jR)) == Float.floatToIntBits(m1.y(t3, jR));
            case 2:
                return j(t2, t3, i) && m1.A(t2, jR) == m1.A(t3, jR);
            case 3:
                return j(t2, t3, i) && m1.A(t2, jR) == m1.A(t3, jR);
            case 4:
                return j(t2, t3, i) && m1.z(t2, jR) == m1.z(t3, jR);
            case 5:
                return j(t2, t3, i) && m1.A(t2, jR) == m1.A(t3, jR);
            case 6:
                return j(t2, t3, i) && m1.z(t2, jR) == m1.z(t3, jR);
            case 7:
                return j(t2, t3, i) && m1.r(t2, jR) == m1.r(t3, jR);
            case 8:
                return j(t2, t3, i) && e1.K(m1.C(t2, jR), m1.C(t3, jR));
            case 9:
                return j(t2, t3, i) && e1.K(m1.C(t2, jR), m1.C(t3, jR));
            case 10:
                return j(t2, t3, i) && e1.K(m1.C(t2, jR), m1.C(t3, jR));
            case 11:
                return j(t2, t3, i) && m1.z(t2, jR) == m1.z(t3, jR);
            case 12:
                return j(t2, t3, i) && m1.z(t2, jR) == m1.z(t3, jR);
            case 13:
                return j(t2, t3, i) && m1.z(t2, jR) == m1.z(t3, jR);
            case 14:
                return j(t2, t3, i) && m1.A(t2, jR) == m1.A(t3, jR);
            case 15:
                return j(t2, t3, i) && m1.z(t2, jR) == m1.z(t3, jR);
            case 16:
                return j(t2, t3, i) && m1.A(t2, jR) == m1.A(t3, jR);
            case 17:
                return j(t2, t3, i) && e1.K(m1.C(t2, jR), m1.C(t3, jR));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return e1.K(m1.C(t2, jR), m1.C(t3, jR));
            case 50:
                return e1.K(m1.C(t2, jR), m1.C(t3, jR));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return D(t2, t3, i) && e1.K(m1.C(t2, jR), m1.C(t3, jR));
            default:
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void m0(T t2, Writer writer) throws IOException {
        Iterator itG;
        Map.Entry<?, ?> entry;
        p0(this.o, t2, writer);
        if (this.f) {
            t<T> tVarC = this.p.c(t2);
            if (tVarC.n()) {
                itG = null;
                entry = null;
            } else {
                itG = tVarC.g();
                entry = (Map.Entry) itG.next();
            }
        } else {
            itG = null;
            entry = null;
        }
        for (int length = this.a.length - 3; length >= 0; length -= 3) {
            int iJ0 = j0(length);
            int iQ = Q(length);
            while (entry != null && this.p.a(entry) > iQ) {
                this.p.j(writer, entry);
                entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
            }
            switch (i0(iJ0)) {
                case 0:
                    if (y(t2, length)) {
                        writer.g(iQ, l(t2, R(iJ0)));
                    }
                    break;
                case 1:
                    if (y(t2, length)) {
                        writer.G(iQ, p(t2, R(iJ0)));
                    }
                    break;
                case 2:
                    if (y(t2, length)) {
                        writer.q(iQ, H(t2, R(iJ0)));
                    }
                    break;
                case 3:
                    if (y(t2, length)) {
                        writer.o(iQ, H(t2, R(iJ0)));
                    }
                    break;
                case 4:
                    if (y(t2, length)) {
                        writer.w(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 5:
                    if (y(t2, length)) {
                        writer.k(iQ, H(t2, R(iJ0)));
                    }
                    break;
                case 6:
                    if (y(t2, length)) {
                        writer.f(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 7:
                    if (y(t2, length)) {
                        writer.r(iQ, k(t2, R(iJ0)));
                    }
                    break;
                case 8:
                    if (y(t2, length)) {
                        o0(iQ, m1.C(t2, R(iJ0)), writer);
                    }
                    break;
                case 9:
                    if (y(t2, length)) {
                        writer.j(iQ, m1.C(t2, R(iJ0)), s(length));
                    }
                    break;
                case 10:
                    if (y(t2, length)) {
                        writer.v(iQ, (h) m1.C(t2, R(iJ0)));
                    }
                    break;
                case 11:
                    if (y(t2, length)) {
                        writer.d(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 12:
                    if (y(t2, length)) {
                        writer.J(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 13:
                    if (y(t2, length)) {
                        writer.t(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 14:
                    if (y(t2, length)) {
                        writer.z(iQ, H(t2, R(iJ0)));
                    }
                    break;
                case 15:
                    if (y(t2, length)) {
                        writer.N(iQ, w(t2, R(iJ0)));
                    }
                    break;
                case 16:
                    if (y(t2, length)) {
                        writer.F(iQ, H(t2, R(iJ0)));
                    }
                    break;
                case 17:
                    if (y(t2, length)) {
                        writer.s(iQ, m1.C(t2, R(iJ0)), s(length));
                    }
                    break;
                case 18:
                    e1.P(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 19:
                    e1.T(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 20:
                    e1.W(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 21:
                    e1.e0(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 22:
                    e1.V(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 23:
                    e1.S(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 24:
                    e1.R(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 25:
                    e1.N(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 26:
                    e1.c0(Q(length), (List) m1.C(t2, R(iJ0)), writer);
                    break;
                case 27:
                    e1.X(Q(length), (List) m1.C(t2, R(iJ0)), writer, s(length));
                    break;
                case 28:
                    e1.O(Q(length), (List) m1.C(t2, R(iJ0)), writer);
                    break;
                case 29:
                    e1.d0(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 30:
                    e1.Q(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 31:
                    e1.Y(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 32:
                    e1.Z(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 33:
                    e1.a0(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 34:
                    e1.b0(Q(length), (List) m1.C(t2, R(iJ0)), writer, false);
                    break;
                case 35:
                    e1.P(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 36:
                    e1.T(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 37:
                    e1.W(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 38:
                    e1.e0(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 39:
                    e1.V(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 40:
                    e1.S(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 41:
                    e1.R(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 42:
                    e1.N(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 43:
                    e1.d0(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 44:
                    e1.Q(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 45:
                    e1.Y(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 46:
                    e1.Z(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 47:
                    e1.a0(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 48:
                    e1.b0(Q(length), (List) m1.C(t2, R(iJ0)), writer, true);
                    break;
                case 49:
                    e1.U(Q(length), (List) m1.C(t2, R(iJ0)), writer, s(length));
                    break;
                case 50:
                    n0(writer, iQ, m1.C(t2, R(iJ0)), length);
                    break;
                case 51:
                    if (E(t2, iQ, length)) {
                        writer.g(iQ, T(t2, R(iJ0)));
                    }
                    break;
                case 52:
                    if (E(t2, iQ, length)) {
                        writer.G(iQ, U(t2, R(iJ0)));
                    }
                    break;
                case 53:
                    if (E(t2, iQ, length)) {
                        writer.q(iQ, W(t2, R(iJ0)));
                    }
                    break;
                case 54:
                    if (E(t2, iQ, length)) {
                        writer.o(iQ, W(t2, R(iJ0)));
                    }
                    break;
                case 55:
                    if (E(t2, iQ, length)) {
                        writer.w(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 56:
                    if (E(t2, iQ, length)) {
                        writer.k(iQ, W(t2, R(iJ0)));
                    }
                    break;
                case 57:
                    if (E(t2, iQ, length)) {
                        writer.f(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 58:
                    if (E(t2, iQ, length)) {
                        writer.r(iQ, S(t2, R(iJ0)));
                    }
                    break;
                case 59:
                    if (E(t2, iQ, length)) {
                        o0(iQ, m1.C(t2, R(iJ0)), writer);
                    }
                    break;
                case 60:
                    if (E(t2, iQ, length)) {
                        writer.j(iQ, m1.C(t2, R(iJ0)), s(length));
                    }
                    break;
                case 61:
                    if (E(t2, iQ, length)) {
                        writer.v(iQ, (h) m1.C(t2, R(iJ0)));
                    }
                    break;
                case 62:
                    if (E(t2, iQ, length)) {
                        writer.d(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 63:
                    if (E(t2, iQ, length)) {
                        writer.J(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 64:
                    if (E(t2, iQ, length)) {
                        writer.t(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 65:
                    if (E(t2, iQ, length)) {
                        writer.z(iQ, W(t2, R(iJ0)));
                    }
                    break;
                case 66:
                    if (E(t2, iQ, length)) {
                        writer.N(iQ, V(t2, R(iJ0)));
                    }
                    break;
                case 67:
                    if (E(t2, iQ, length)) {
                        writer.F(iQ, W(t2, R(iJ0)));
                    }
                    break;
                case 68:
                    if (E(t2, iQ, length)) {
                        writer.s(iQ, m1.C(t2, R(iJ0)), s(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.p.j(writer, entry);
            entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
        }
    }

    private final <UT, UB> UB n(Object obj, int i, UB ub, i1<UT, UB> i1Var) {
        x.e eVarQ;
        int iQ = Q(i);
        Object objC = m1.C(obj, R(j0(i)));
        return (objC == null || (eVarQ = q(i)) == null) ? ub : (UB) o(i, iQ, this.q.d(objC), eVarQ, ub, i1Var);
    }

    private <K, V> void n0(Writer writer, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            writer.C(i, this.q.c(r(i2)), this.q.h(obj));
        }
    }

    private final <K, V, UT, UB> UB o(int i, int i2, Map<K, V> map, x.e eVar, UB ub, i1<UT, UB> i1Var) {
        g0.a<?, ?> aVarC = this.q.c(r(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = i1Var.n();
                }
                h.g gVarO = h.o(g0.b(aVarC, next.getKey(), next.getValue()));
                try {
                    g0.e(gVarO.b(), aVarC, next.getKey(), next.getValue());
                    i1Var.d(ub, i2, gVarO.a());
                    it.remove();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        return ub;
    }

    private void o0(int i, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.n(i, (String) obj);
        } else {
            writer.v(i, (h) obj);
        }
    }

    private static <T> float p(T t2, long j) {
        return m1.y(t2, j);
    }

    private <UT, UB> void p0(i1<UT, UB> i1Var, T t2, Writer writer) throws IOException {
        i1Var.t(i1Var.g(t2), writer);
    }

    private x.e q(int i) {
        return (x.e) this.f4959b[((i / 3) * 2) + 1];
    }

    private Object r(int i) {
        return this.f4959b[(i / 3) * 2];
    }

    private c1 s(int i) {
        int i2 = (i / 3) * 2;
        c1 c1Var = (c1) this.f4959b[i2];
        if (c1Var != null) {
            return c1Var;
        }
        c1<T> c1VarD = y0.a().d((Class) this.f4959b[i2 + 1]);
        this.f4959b[i2] = c1VarD;
        return c1VarD;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:184:0x041e A[PHI: r6
  0x041e: PHI (r6v4 int) = 
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v7 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v8 int)
  (r6v1 int)
 binds: [B:20:0x005f, B:223:0x04c5, B:220:0x04ba, B:214:0x049e, B:211:0x048d, B:208:0x047e, B:205:0x0471, B:202:0x0464, B:198:0x0459, B:195:0x0450, B:192:0x0443, B:189:0x0436, B:186:0x0423, B:160:0x0334, B:154:0x0317, B:148:0x02fa, B:142:0x02dd, B:136:0x02bf, B:130:0x02a1, B:124:0x0283, B:118:0x0265, B:112:0x0247, B:106:0x0229, B:100:0x020b, B:94:0x01ed, B:88:0x01cf, B:82:0x01b1, B:77:0x017d, B:74:0x0171, B:71:0x0161, B:68:0x0151, B:65:0x0141, B:62:0x0135, B:59:0x0128, B:56:0x011b, B:50:0x00fd, B:47:0x00e9, B:44:0x00d7, B:41:0x00c7, B:38:0x00b7, B:200:0x0460, B:35:0x00aa, B:32:0x009e, B:29:0x008e, B:26:0x007e, B:183:0x041d, B:23:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    private int t(T t2) {
        int i;
        int i2;
        int i3;
        int iD;
        int iK;
        int i4;
        int iU;
        int iW;
        Unsafe unsafe = s;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        int i9 = 0;
        while (i6 < this.a.length) {
            int iJ0 = j0(i6);
            int iQ = Q(i6);
            int iI0 = i0(iJ0);
            if (iI0 <= 17) {
                i = this.a[i6 + 2];
                int i10 = i & i5;
                i2 = 1 << (i >>> 20);
                if (i10 != i8) {
                    i9 = unsafe.getInt(t2, i10);
                    i8 = i10;
                }
            } else {
                i = (!this.i || iI0 < FieldType.DOUBLE_LIST_PACKED.id() || iI0 > FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.a[i6 + 2] & i5;
                i2 = 0;
            }
            long jR = R(iJ0);
            switch (iI0) {
                case 0:
                    if ((i9 & i2) != 0) {
                        i3 = CodedOutputStream.i(iQ, 0.0d);
                        i7 += i3;
                    }
                    break;
                case 1:
                    if ((i9 & i2) != 0) {
                        i3 = CodedOutputStream.q(iQ, 0.0f);
                        i7 += i3;
                    }
                    break;
                case 2:
                    if ((i9 & i2) != 0) {
                        i3 = CodedOutputStream.x(iQ, unsafe.getLong(t2, jR));
                        i7 += i3;
                    }
                    break;
                case 3:
                    if ((i9 & i2) != 0) {
                        i3 = CodedOutputStream.X(iQ, unsafe.getLong(t2, jR));
                        i7 += i3;
                    }
                    break;
                case 4:
                    if ((i9 & i2) != 0) {
                        i3 = CodedOutputStream.v(iQ, unsafe.getInt(t2, jR));
                        i7 += i3;
                    }
                    break;
                case 5:
                    if ((i9 & i2) != 0) {
                        i3 = CodedOutputStream.o(iQ, 0L);
                        i7 += i3;
                    }
                    break;
                case 6:
                    if ((i9 & i2) != 0) {
                        i3 = CodedOutputStream.m(iQ, 0);
                        i7 += i3;
                    }
                    break;
                case 7:
                    if ((i9 & i2) != 0) {
                        iD = CodedOutputStream.d(iQ, true);
                        i7 += iD;
                    }
                    break;
                case 8:
                    if ((i9 & i2) != 0) {
                        Object object = unsafe.getObject(t2, jR);
                        iD = object instanceof h ? CodedOutputStream.g(iQ, (h) object) : CodedOutputStream.S(iQ, (String) object);
                        i7 += iD;
                    }
                    break;
                case 9:
                    if ((i9 & i2) != 0) {
                        iD = e1.o(iQ, unsafe.getObject(t2, jR), s(i6));
                        i7 += iD;
                    }
                    break;
                case 10:
                    if ((i9 & i2) != 0) {
                        iD = CodedOutputStream.g(iQ, (h) unsafe.getObject(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 11:
                    if ((i9 & i2) != 0) {
                        iD = CodedOutputStream.V(iQ, unsafe.getInt(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 12:
                    if ((i9 & i2) != 0) {
                        iD = CodedOutputStream.k(iQ, unsafe.getInt(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 13:
                    if ((i9 & i2) != 0) {
                        iK = CodedOutputStream.K(iQ, 0);
                        i7 += iK;
                    }
                    break;
                case 14:
                    if ((i9 & i2) != 0) {
                        iD = CodedOutputStream.M(iQ, 0L);
                        i7 += iD;
                    }
                    break;
                case 15:
                    if ((i9 & i2) != 0) {
                        iD = CodedOutputStream.O(iQ, unsafe.getInt(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 16:
                    if ((i9 & i2) != 0) {
                        iD = CodedOutputStream.Q(iQ, unsafe.getLong(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 17:
                    if ((i9 & i2) != 0) {
                        iD = CodedOutputStream.s(iQ, (n0) unsafe.getObject(t2, jR), s(i6));
                        i7 += iD;
                    }
                    break;
                case 18:
                    iD = e1.h(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 19:
                    iD = e1.f(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 20:
                    iD = e1.m(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 21:
                    iD = e1.x(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 22:
                    iD = e1.k(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 23:
                    iD = e1.h(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 24:
                    iD = e1.f(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 25:
                    iD = e1.a(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 26:
                    iD = e1.u(iQ, (List) unsafe.getObject(t2, jR));
                    i7 += iD;
                    break;
                case 27:
                    iD = e1.p(iQ, (List) unsafe.getObject(t2, jR), s(i6));
                    i7 += iD;
                    break;
                case 28:
                    iD = e1.c(iQ, (List) unsafe.getObject(t2, jR));
                    i7 += iD;
                    break;
                case 29:
                    iD = e1.v(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 30:
                    iD = e1.d(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 31:
                    iD = e1.f(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 32:
                    iD = e1.h(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 33:
                    iD = e1.q(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 34:
                    iD = e1.s(iQ, (List) unsafe.getObject(t2, jR), false);
                    i7 += iD;
                    break;
                case 35:
                    i4 = e1.i((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 36:
                    i4 = e1.g((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 37:
                    i4 = e1.n((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 38:
                    i4 = e1.y((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 39:
                    i4 = e1.l((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 40:
                    i4 = e1.i((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 41:
                    i4 = e1.g((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 42:
                    i4 = e1.b((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 43:
                    i4 = e1.w((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 44:
                    i4 = e1.e((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 45:
                    i4 = e1.g((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 46:
                    i4 = e1.i((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 47:
                    i4 = e1.r((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 48:
                    i4 = e1.t((List) unsafe.getObject(t2, jR));
                    if (i4 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i, i4);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i4);
                        iK = iU + iW + i4;
                        i7 += iK;
                    }
                    break;
                case 49:
                    iD = e1.j(iQ, (List) unsafe.getObject(t2, jR), s(i6));
                    i7 += iD;
                    break;
                case 50:
                    iD = this.q.f(iQ, unsafe.getObject(t2, jR), r(i6));
                    i7 += iD;
                    break;
                case 51:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.i(iQ, 0.0d);
                        i7 += iD;
                    }
                    break;
                case 52:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.q(iQ, 0.0f);
                        i7 += iD;
                    }
                    break;
                case 53:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.x(iQ, W(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 54:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.X(iQ, W(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 55:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.v(iQ, V(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 56:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.o(iQ, 0L);
                        i7 += iD;
                    }
                    break;
                case 57:
                    if (E(t2, iQ, i6)) {
                        iK = CodedOutputStream.m(iQ, 0);
                        i7 += iK;
                    }
                    break;
                case 58:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.d(iQ, true);
                        i7 += iD;
                    }
                    break;
                case 59:
                    if (E(t2, iQ, i6)) {
                        Object object2 = unsafe.getObject(t2, jR);
                        iD = object2 instanceof h ? CodedOutputStream.g(iQ, (h) object2) : CodedOutputStream.S(iQ, (String) object2);
                        i7 += iD;
                    }
                    break;
                case 60:
                    if (E(t2, iQ, i6)) {
                        iD = e1.o(iQ, unsafe.getObject(t2, jR), s(i6));
                        i7 += iD;
                    }
                    break;
                case 61:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.g(iQ, (h) unsafe.getObject(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 62:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.V(iQ, V(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 63:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.k(iQ, V(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 64:
                    if (E(t2, iQ, i6)) {
                        iK = CodedOutputStream.K(iQ, 0);
                        i7 += iK;
                    }
                    break;
                case 65:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.M(iQ, 0L);
                        i7 += iD;
                    }
                    break;
                case 66:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.O(iQ, V(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 67:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.Q(iQ, W(t2, jR));
                        i7 += iD;
                    }
                    break;
                case 68:
                    if (E(t2, iQ, i6)) {
                        iD = CodedOutputStream.s(iQ, (n0) unsafe.getObject(t2, jR), s(i6));
                        i7 += iD;
                    }
                    break;
                default:
                    break;
            }
            i6 += 3;
            i5 = 1048575;
        }
        int iV = i7 + v(this.o, t2);
        return this.f ? iV + this.p.c(t2).l() : iV;
    }

    private int u(T t2) {
        int i;
        int i2;
        int iU;
        int iW;
        Unsafe unsafe = s;
        int i3 = 0;
        for (int i4 = 0; i4 < this.a.length; i4 += 3) {
            int iJ0 = j0(i4);
            int iI0 = i0(iJ0);
            int iQ = Q(i4);
            long jR = R(iJ0);
            int i5 = (iI0 < FieldType.DOUBLE_LIST_PACKED.id() || iI0 > FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.a[i4 + 2] & 1048575;
            switch (iI0) {
                case 0:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.i(iQ, 0.0d);
                        i3 += i;
                    }
                    break;
                case 1:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.q(iQ, 0.0f);
                        i3 += i;
                    }
                    break;
                case 2:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.x(iQ, m1.A(t2, jR));
                        i3 += i;
                    }
                    break;
                case 3:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.X(iQ, m1.A(t2, jR));
                        i3 += i;
                    }
                    break;
                case 4:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.v(iQ, m1.z(t2, jR));
                        i3 += i;
                    }
                    break;
                case 5:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.o(iQ, 0L);
                        i3 += i;
                    }
                    break;
                case 6:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.m(iQ, 0);
                        i3 += i;
                    }
                    break;
                case 7:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.d(iQ, true);
                        i3 += i;
                    }
                    break;
                case 8:
                    if (y(t2, i4)) {
                        Object objC = m1.C(t2, jR);
                        i = objC instanceof h ? CodedOutputStream.g(iQ, (h) objC) : CodedOutputStream.S(iQ, (String) objC);
                        i3 += i;
                    }
                    break;
                case 9:
                    if (y(t2, i4)) {
                        i = e1.o(iQ, m1.C(t2, jR), s(i4));
                        i3 += i;
                    }
                    break;
                case 10:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.g(iQ, (h) m1.C(t2, jR));
                        i3 += i;
                    }
                    break;
                case 11:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.V(iQ, m1.z(t2, jR));
                        i3 += i;
                    }
                    break;
                case 12:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.k(iQ, m1.z(t2, jR));
                        i3 += i;
                    }
                    break;
                case 13:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.K(iQ, 0);
                        i3 += i;
                    }
                    break;
                case 14:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.M(iQ, 0L);
                        i3 += i;
                    }
                    break;
                case 15:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.O(iQ, m1.z(t2, jR));
                        i3 += i;
                    }
                    break;
                case 16:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.Q(iQ, m1.A(t2, jR));
                        i3 += i;
                    }
                    break;
                case 17:
                    if (y(t2, i4)) {
                        i = CodedOutputStream.s(iQ, (n0) m1.C(t2, jR), s(i4));
                        i3 += i;
                    }
                    break;
                case 18:
                    i = e1.h(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 19:
                    i = e1.f(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 20:
                    i = e1.m(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 21:
                    i = e1.x(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 22:
                    i = e1.k(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 23:
                    i = e1.h(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 24:
                    i = e1.f(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 25:
                    i = e1.a(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 26:
                    i = e1.u(iQ, G(t2, jR));
                    i3 += i;
                    break;
                case 27:
                    i = e1.p(iQ, G(t2, jR), s(i4));
                    i3 += i;
                    break;
                case 28:
                    i = e1.c(iQ, G(t2, jR));
                    i3 += i;
                    break;
                case 29:
                    i = e1.v(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 30:
                    i = e1.d(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 31:
                    i = e1.f(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 32:
                    i = e1.h(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 33:
                    i = e1.q(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 34:
                    i = e1.s(iQ, G(t2, jR), false);
                    i3 += i;
                    break;
                case 35:
                    i2 = e1.i((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 36:
                    i2 = e1.g((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 37:
                    i2 = e1.n((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 38:
                    i2 = e1.y((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 39:
                    i2 = e1.l((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 40:
                    i2 = e1.i((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 41:
                    i2 = e1.g((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 42:
                    i2 = e1.b((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 43:
                    i2 = e1.w((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 44:
                    i2 = e1.e((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 45:
                    i2 = e1.g((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 46:
                    i2 = e1.i((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 47:
                    i2 = e1.r((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 48:
                    i2 = e1.t((List) unsafe.getObject(t2, jR));
                    if (i2 > 0) {
                        if (this.i) {
                            unsafe.putInt(t2, i5, i2);
                        }
                        iU = CodedOutputStream.U(iQ);
                        iW = CodedOutputStream.W(i2);
                        i = iU + iW + i2;
                        i3 += i;
                    }
                    break;
                case 49:
                    i = e1.j(iQ, G(t2, jR), s(i4));
                    i3 += i;
                    break;
                case 50:
                    i = this.q.f(iQ, m1.C(t2, jR), r(i4));
                    i3 += i;
                    break;
                case 51:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.i(iQ, 0.0d);
                        i3 += i;
                    }
                    break;
                case 52:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.q(iQ, 0.0f);
                        i3 += i;
                    }
                    break;
                case 53:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.x(iQ, W(t2, jR));
                        i3 += i;
                    }
                    break;
                case 54:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.X(iQ, W(t2, jR));
                        i3 += i;
                    }
                    break;
                case 55:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.v(iQ, V(t2, jR));
                        i3 += i;
                    }
                    break;
                case 56:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.o(iQ, 0L);
                        i3 += i;
                    }
                    break;
                case 57:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.m(iQ, 0);
                        i3 += i;
                    }
                    break;
                case 58:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.d(iQ, true);
                        i3 += i;
                    }
                    break;
                case 59:
                    if (E(t2, iQ, i4)) {
                        Object objC2 = m1.C(t2, jR);
                        i = objC2 instanceof h ? CodedOutputStream.g(iQ, (h) objC2) : CodedOutputStream.S(iQ, (String) objC2);
                        i3 += i;
                    }
                    break;
                case 60:
                    if (E(t2, iQ, i4)) {
                        i = e1.o(iQ, m1.C(t2, jR), s(i4));
                        i3 += i;
                    }
                    break;
                case 61:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.g(iQ, (h) m1.C(t2, jR));
                        i3 += i;
                    }
                    break;
                case 62:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.V(iQ, V(t2, jR));
                        i3 += i;
                    }
                    break;
                case 63:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.k(iQ, V(t2, jR));
                        i3 += i;
                    }
                    break;
                case 64:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.K(iQ, 0);
                        i3 += i;
                    }
                    break;
                case 65:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.M(iQ, 0L);
                        i3 += i;
                    }
                    break;
                case 66:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.O(iQ, V(t2, jR));
                        i3 += i;
                    }
                    break;
                case 67:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.Q(iQ, W(t2, jR));
                        i3 += i;
                    }
                    break;
                case 68:
                    if (E(t2, iQ, i4)) {
                        i = CodedOutputStream.s(iQ, (n0) m1.C(t2, jR), s(i4));
                        i3 += i;
                    }
                    break;
            }
        }
        return i3 + v(this.o, t2);
    }

    private <UT, UB> int v(i1<UT, UB> i1Var, T t2) {
        return i1Var.h(i1Var.g(t2));
    }

    private static <T> int w(T t2, long j) {
        return m1.z(t2, j);
    }

    private static boolean x(int i) {
        return (i & 536870912) != 0;
    }

    private boolean y(T t2, int i) {
        int iY = Y(i);
        long j = 1048575 & iY;
        if (j != 1048575) {
            return (m1.z(t2, j) & (1 << (iY >>> 20))) != 0;
        }
        int iJ0 = j0(i);
        long jR = R(iJ0);
        switch (i0(iJ0)) {
            case 0:
                return m1.x(t2, jR) != 0.0d;
            case 1:
                return m1.y(t2, jR) != 0.0f;
            case 2:
                return m1.A(t2, jR) != 0;
            case 3:
                return m1.A(t2, jR) != 0;
            case 4:
                return m1.z(t2, jR) != 0;
            case 5:
                return m1.A(t2, jR) != 0;
            case 6:
                return m1.z(t2, jR) != 0;
            case 7:
                return m1.r(t2, jR);
            case 8:
                Object objC = m1.C(t2, jR);
                if (objC instanceof String) {
                    return !((String) objC).isEmpty();
                }
                if (objC instanceof h) {
                    return !h.f4941b.equals(objC);
                }
                throw new IllegalArgumentException();
            case 9:
                return m1.C(t2, jR) != null;
            case 10:
                return !h.f4941b.equals(m1.C(t2, jR));
            case 11:
                return m1.z(t2, jR) != 0;
            case 12:
                return m1.z(t2, jR) != 0;
            case 13:
                return m1.z(t2, jR) != 0;
            case 14:
                return m1.A(t2, jR) != 0;
            case 15:
                return m1.z(t2, jR) != 0;
            case 16:
                return m1.A(t2, jR) != 0;
            case 17:
                return m1.C(t2, jR) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean z(T t2, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return y(t2, i);
        }
        return (i3 & i4) != 0;
    }

    @Override // com.google.protobuf.c1
    public void a(T t2, T t3) {
        if (t3 == null) {
            throw null;
        }
        for (int i = 0; i < this.a.length; i += 3) {
            M(t2, t3, i);
        }
        e1.G(this.o, t2, t3);
        if (this.f) {
            e1.E(this.p, t2, t3);
        }
    }

    @Override // com.google.protobuf.c1
    public void b(T t2, Writer writer) throws IOException {
        if (writer.l() == Writer.FieldOrder.DESCENDING) {
            m0(t2, writer);
        } else if (this.h) {
            l0(t2, writer);
        } else {
            k0(t2, writer);
        }
    }

    @Override // com.google.protobuf.c1
    public void c(T t2) {
        int i;
        int i2 = this.k;
        while (true) {
            i = this.l;
            if (i2 >= i) {
                break;
            }
            long jR = R(j0(this.j[i2]));
            Object objC = m1.C(t2, jR);
            if (objC != null) {
                m1.S(t2, jR, this.q.b(objC));
            }
            i2++;
        }
        int length = this.j.length;
        while (i < length) {
            this.n.c(t2, this.j[i]);
            i++;
        }
        this.o.j(t2);
        if (this.f) {
            this.p.f(t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac A[SYNTHETIC] */
    @Override // com.google.protobuf.c1
    public final boolean d(T t2) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.k) {
            int i6 = this.j[i5];
            int iQ = Q(i6);
            int iJ0 = j0(i6);
            int i7 = this.a[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i4 = s.getInt(t2, i8);
                }
                i2 = i4;
                i = i8;
            } else {
                i = i3;
                i2 = i4;
            }
            if (F(iJ0) && !z(t2, i6, i, i2, i9)) {
                return false;
            }
            int iI0 = i0(iJ0);
            if (iI0 == 9 || iI0 == 17) {
                if (z(t2, i6, i, i2, i9) && !A(t2, iJ0, s(i6))) {
                    return false;
                }
            } else if (iI0 == 27) {
                if (!B(t2, iJ0, i6)) {
                    return false;
                }
            } else if (iI0 == 60 || iI0 == 68) {
                if (E(t2, iQ, i6) && !A(t2, iJ0, s(i6))) {
                    return false;
                }
            } else if (iI0 != 49) {
                if (iI0 == 50 && !C(t2, iJ0, i6)) {
                    return false;
                }
            } else if (!B(t2, iJ0, i6)) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        return !this.f || this.p.c(t2).p();
    }

    @Override // com.google.protobuf.c1
    public void e(T t2, b1 b1Var, o oVar) throws IOException {
        if (oVar == null) {
            throw null;
        }
        I(this.o, this.p, t2, b1Var, oVar);
    }

    @Override // com.google.protobuf.c1
    public boolean f(T t2, T t3) {
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            if (!m(t2, t3, i)) {
                return false;
            }
        }
        if (!this.o.g(t2).equals(this.o.g(t3))) {
            return false;
        }
        if (this.f) {
            return this.p.c(t2).equals(this.p.c(t3));
        }
        return true;
    }

    @Override // com.google.protobuf.c1
    public int g(T t2) {
        return this.h ? u(t2) : t(t2);
    }

    @Override // com.google.protobuf.c1
    public T h() {
        return (T) this.m.a(this.f4960e);
    }

    @Override // com.google.protobuf.c1
    public int i(T t2) {
        int i;
        int iF;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iJ0 = j0(i3);
            int iQ = Q(i3);
            long jR = R(iJ0);
            int iHashCode = 37;
            switch (i0(iJ0)) {
                case 0:
                    i = i2 * 53;
                    iF = x.f(Double.doubleToLongBits(m1.x(t2, jR)));
                    i2 = i + iF;
                    break;
                case 1:
                    i = i2 * 53;
                    iF = Float.floatToIntBits(m1.y(t2, jR));
                    i2 = i + iF;
                    break;
                case 2:
                    i = i2 * 53;
                    iF = x.f(m1.A(t2, jR));
                    i2 = i + iF;
                    break;
                case 3:
                    i = i2 * 53;
                    iF = x.f(m1.A(t2, jR));
                    i2 = i + iF;
                    break;
                case 4:
                    i = i2 * 53;
                    iF = m1.z(t2, jR);
                    i2 = i + iF;
                    break;
                case 5:
                    i = i2 * 53;
                    iF = x.f(m1.A(t2, jR));
                    i2 = i + iF;
                    break;
                case 6:
                    i = i2 * 53;
                    iF = m1.z(t2, jR);
                    i2 = i + iF;
                    break;
                case 7:
                    i = i2 * 53;
                    iF = x.c(m1.r(t2, jR));
                    i2 = i + iF;
                    break;
                case 8:
                    i = i2 * 53;
                    iF = ((String) m1.C(t2, jR)).hashCode();
                    i2 = i + iF;
                    break;
                case 9:
                    Object objC = m1.C(t2, jR);
                    if (objC != null) {
                        iHashCode = objC.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iF = m1.C(t2, jR).hashCode();
                    i2 = i + iF;
                    break;
                case 11:
                    i = i2 * 53;
                    iF = m1.z(t2, jR);
                    i2 = i + iF;
                    break;
                case 12:
                    i = i2 * 53;
                    iF = m1.z(t2, jR);
                    i2 = i + iF;
                    break;
                case 13:
                    i = i2 * 53;
                    iF = m1.z(t2, jR);
                    i2 = i + iF;
                    break;
                case 14:
                    i = i2 * 53;
                    iF = x.f(m1.A(t2, jR));
                    i2 = i + iF;
                    break;
                case 15:
                    i = i2 * 53;
                    iF = m1.z(t2, jR);
                    i2 = i + iF;
                    break;
                case 16:
                    i = i2 * 53;
                    iF = x.f(m1.A(t2, jR));
                    i2 = i + iF;
                    break;
                case 17:
                    Object objC2 = m1.C(t2, jR);
                    if (objC2 != null) {
                        iHashCode = objC2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iF = m1.C(t2, jR).hashCode();
                    i2 = i + iF;
                    break;
                case 50:
                    i = i2 * 53;
                    iF = m1.C(t2, jR).hashCode();
                    i2 = i + iF;
                    break;
                case 51:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = x.f(Double.doubleToLongBits(T(t2, jR)));
                        i2 = i + iF;
                    }
                    break;
                case 52:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = Float.floatToIntBits(U(t2, jR));
                        i2 = i + iF;
                    }
                    break;
                case 53:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = x.f(W(t2, jR));
                        i2 = i + iF;
                    }
                    break;
                case 54:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = x.f(W(t2, jR));
                        i2 = i + iF;
                    }
                    break;
                case 55:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = V(t2, jR);
                        i2 = i + iF;
                    }
                    break;
                case 56:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = x.f(W(t2, jR));
                        i2 = i + iF;
                    }
                    break;
                case 57:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = V(t2, jR);
                        i2 = i + iF;
                    }
                    break;
                case 58:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = x.c(S(t2, jR));
                        i2 = i + iF;
                    }
                    break;
                case 59:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = ((String) m1.C(t2, jR)).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 60:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = m1.C(t2, jR).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 61:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = m1.C(t2, jR).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 62:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = V(t2, jR);
                        i2 = i + iF;
                    }
                    break;
                case 63:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = V(t2, jR);
                        i2 = i + iF;
                    }
                    break;
                case 64:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = V(t2, jR);
                        i2 = i + iF;
                    }
                    break;
                case 65:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = x.f(W(t2, jR));
                        i2 = i + iF;
                    }
                    break;
                case 66:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = V(t2, jR);
                        i2 = i + iF;
                    }
                    break;
                case 67:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = x.f(W(t2, jR));
                        i2 = i + iF;
                    }
                    break;
                case 68:
                    if (E(t2, iQ, i3)) {
                        i = i2 * 53;
                        iF = m1.C(t2, jR).hashCode();
                        i2 = i + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.o.g(t2).hashCode();
        return this.f ? (iHashCode2 * 53) + this.p.c(t2).hashCode() : iHashCode2;
    }
}
