package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes2.dex */
final class k implements Writer {
    private final CodedOutputStream a;

    /* JADX INFO: compiled from: CodedOutputStreamWriter.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private k(CodedOutputStream codedOutputStream) {
        x.b(codedOutputStream, "output");
        CodedOutputStream codedOutputStream2 = codedOutputStream;
        this.a = codedOutputStream2;
        codedOutputStream2.a = this;
    }

    public static k P(CodedOutputStream codedOutputStream) {
        k kVar = codedOutputStream.a;
        return kVar != null ? kVar : new k(codedOutputStream);
    }

    private <V> void Q(int i, boolean z, V v, g0.a<Boolean, V> aVar) throws IOException {
        this.a.T0(i, 2);
        this.a.V0(g0.b(aVar, Boolean.valueOf(z), v));
        g0.e(this.a, aVar, Boolean.valueOf(z), v);
    }

    private <V> void R(int i, g0.a<Integer, V> aVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = it.next().intValue();
            i2++;
        }
        Arrays.sort(iArr);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            V v = map.get(Integer.valueOf(i4));
            this.a.T0(i, 2);
            this.a.V0(g0.b(aVar, Integer.valueOf(i4), v));
            g0.e(this.a, aVar, Integer.valueOf(i4), v);
        }
    }

    private <V> void S(int i, g0.a<Long, V> aVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr[i2] = it.next().longValue();
            i2++;
        }
        Arrays.sort(jArr);
        for (int i3 = 0; i3 < size; i3++) {
            long j = jArr[i3];
            V v = map.get(Long.valueOf(j));
            this.a.T0(i, 2);
            this.a.V0(g0.b(aVar, Long.valueOf(j), v));
            g0.e(this.a, aVar, Long.valueOf(j), v);
        }
    }

    private <K, V> void T(int i, g0.a<K, V> aVar, Map<K, V> map) throws IOException {
        switch (a.a[aVar.a.ordinal()]) {
            case 1:
                V v = map.get(Boolean.FALSE);
                if (v != null) {
                    Q(i, false, v, aVar);
                }
                V v2 = map.get(Boolean.TRUE);
                if (v2 != null) {
                    Q(i, true, v2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                R(i, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                S(i, aVar, map);
                return;
            case 12:
                U(i, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.a);
        }
    }

    private <V> void U(int i, g0.a<String, V> aVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = it.next();
            i2++;
        }
        Arrays.sort(strArr);
        for (int i3 = 0; i3 < size; i3++) {
            String str = strArr[i3];
            V v = map.get(str);
            this.a.T0(i, 2);
            this.a.V0(g0.b(aVar, str, v));
            g0.e(this.a, aVar, str, v);
        }
    }

    private void V(int i, Object obj) throws IOException {
        if (obj instanceof String) {
            this.a.R0(i, (String) obj);
        } else {
            this.a.l0(i, (h) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    public void A(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.r0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iN = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iN += CodedOutputStream.n(list.get(i3).intValue());
        }
        this.a.V0(iN);
        while (i2 < list.size()) {
            this.a.s0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void B(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.h0(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iE += CodedOutputStream.e(list.get(i3).booleanValue());
        }
        this.a.V0(iE);
        while (i2 < list.size()) {
            this.a.i0(list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public <K, V> void C(int i, g0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.a.c0()) {
            T(i, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.a.T0(i, 2);
            this.a.V0(g0.b(aVar, entry.getKey(), entry.getValue()));
            g0.e(this.a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.Writer
    public void D(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.U0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iW = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iW += CodedOutputStream.W(list.get(i3).intValue());
        }
        this.a.V0(iW);
        while (i2 < list.size()) {
            this.a.V0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void E(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.P0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR += CodedOutputStream.R(list.get(i3).longValue());
        }
        this.a.V0(iR);
        while (i2 < list.size()) {
            this.a.Q0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void F(int i, long j) throws IOException {
        this.a.P0(i, j);
    }

    @Override // com.google.protobuf.Writer
    public void G(int i, float f) throws IOException {
        this.a.v0(i, f);
    }

    @Override // com.google.protobuf.Writer
    public void H(int i) throws IOException {
        this.a.T0(i, 4);
    }

    @Override // com.google.protobuf.Writer
    public void I(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.N0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += CodedOutputStream.P(list.get(i3).intValue());
        }
        this.a.V0(iP);
        while (i2 < list.size()) {
            this.a.O0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void J(int i, int i2) throws IOException {
        this.a.p0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void K(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.D0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += CodedOutputStream.y(list.get(i3).longValue());
        }
        this.a.V0(iY);
        while (i2 < list.size()) {
            this.a.E0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void L(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.p0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iL = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iL += CodedOutputStream.l(list.get(i3).intValue());
        }
        this.a.V0(iL);
        while (i2 < list.size()) {
            this.a.q0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void M(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.n0(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += CodedOutputStream.j(list.get(i3).doubleValue());
        }
        this.a.V0(iJ);
        while (i2 < list.size()) {
            this.a.o0(list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void N(int i, int i2) throws IOException {
        this.a.N0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void O(int i, List<h> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.l0(i, list.get(i2));
        }
    }

    @Override // com.google.protobuf.Writer
    public void a(int i, List<?> list, c1 c1Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            j(i, list.get(i2), c1Var);
        }
    }

    @Override // com.google.protobuf.Writer
    public void b(int i, List<?> list, c1 c1Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            s(i, list.get(i2), c1Var);
        }
    }

    @Override // com.google.protobuf.Writer
    public void c(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v0(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR += CodedOutputStream.r(list.get(i3).floatValue());
        }
        this.a.V0(iR);
        while (i2 < list.size()) {
            this.a.w0(list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void d(int i, int i2) throws IOException {
        this.a.U0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public final void e(int i, Object obj) throws IOException {
        if (obj instanceof h) {
            this.a.I0(i, (h) obj);
        } else {
            this.a.H0(i, (n0) obj);
        }
    }

    @Override // com.google.protobuf.Writer
    public void f(int i, int i2) throws IOException {
        this.a.r0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void g(int i, double d) throws IOException {
        this.a.n0(i, d);
    }

    @Override // com.google.protobuf.Writer
    public void h(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.L0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iN = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iN += CodedOutputStream.N(list.get(i3).longValue());
        }
        this.a.V0(iN);
        while (i2 < list.size()) {
            this.a.M0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void i(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.W0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += CodedOutputStream.Y(list.get(i3).longValue());
        }
        this.a.V0(iY);
        while (i2 < list.size()) {
            this.a.X0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void j(int i, Object obj, c1 c1Var) throws IOException {
        this.a.F0(i, (n0) obj, c1Var);
    }

    @Override // com.google.protobuf.Writer
    public void k(int i, long j) throws IOException {
        this.a.t0(i, j);
    }

    @Override // com.google.protobuf.Writer
    public Writer.FieldOrder l() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // com.google.protobuf.Writer
    public void m(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof c0)) {
            while (i2 < list.size()) {
                this.a.R0(i, list.get(i2));
                i2++;
            }
        } else {
            c0 c0Var = (c0) list;
            while (i2 < list.size()) {
                V(i, c0Var.A0(i2));
                i2++;
            }
        }
    }

    @Override // com.google.protobuf.Writer
    public void n(int i, String str) throws IOException {
        this.a.R0(i, str);
    }

    @Override // com.google.protobuf.Writer
    public void o(int i, long j) throws IOException {
        this.a.W0(i, j);
    }

    @Override // com.google.protobuf.Writer
    public void p(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.B0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iW = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iW += CodedOutputStream.w(list.get(i3).intValue());
        }
        this.a.V0(iW);
        while (i2 < list.size()) {
            this.a.C0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void q(int i, long j) throws IOException {
        this.a.D0(i, j);
    }

    @Override // com.google.protobuf.Writer
    public void r(int i, boolean z) throws IOException {
        this.a.h0(i, z);
    }

    @Override // com.google.protobuf.Writer
    public void s(int i, Object obj, c1 c1Var) throws IOException {
        this.a.y0(i, (n0) obj, c1Var);
    }

    @Override // com.google.protobuf.Writer
    public void t(int i, int i2) throws IOException {
        this.a.J0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void u(int i) throws IOException {
        this.a.T0(i, 3);
    }

    @Override // com.google.protobuf.Writer
    public void v(int i, h hVar) throws IOException {
        this.a.l0(i, hVar);
    }

    @Override // com.google.protobuf.Writer
    public void w(int i, int i2) throws IOException {
        this.a.B0(i, i2);
    }

    @Override // com.google.protobuf.Writer
    public void x(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.t0(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += CodedOutputStream.p(list.get(i3).longValue());
        }
        this.a.V0(iP);
        while (i2 < list.size()) {
            this.a.u0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void y(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.J0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.T0(i, 2);
        int iL = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iL += CodedOutputStream.L(list.get(i3).intValue());
        }
        this.a.V0(iL);
        while (i2 < list.size()) {
            this.a.K0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void z(int i, long j) throws IOException {
        this.a.L0(i, j);
    }
}
