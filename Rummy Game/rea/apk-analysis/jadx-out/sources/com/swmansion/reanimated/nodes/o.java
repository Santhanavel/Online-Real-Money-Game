package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: OperatorNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class o extends com.swmansion.reanimated.nodes.m {
    private final int[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.swmansion.reanimated.nodes.m[] f5289b;
    private final g0 c;
    private static final g0 d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final g0 f5286e = new v();
    private static final g0 f = new y();
    private static final g0 g = new z();
    private static final g0 h = new a0();
    private static final g0 i = new b0();
    private static final g0 j = new c0();
    private static final g0 k = new d0();
    private static final g0 l = new e0();
    private static final g0 m = new a();
    private static final g0 n = new b();
    private static final g0 o = new c();
    private static final g0 p = new d();
    private static final g0 q = new e();
    private static final g0 r = new f();
    private static final g0 s = new g();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final g0 f5287t = new h();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final g0 f5288u = new i();
    private static final g0 v = new j();
    private static final g0 w = new l();
    private static final g0 x = new m();
    private static final g0 y = new n();
    private static final g0 z = new C0307o();
    private static final g0 A = new p();
    private static final g0 B = new q();
    private static final g0 C = new r();
    private static final g0 D = new s();
    private static final g0 E = new t();
    private static final g0 F = new u();
    private static final g0 G = new w();
    private static final g0 H = new x();

    /* JADX INFO: compiled from: OperatorNode.java */
    static class a extends i0 {
        a() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.cos(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class a0 extends h0 {
        a0() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.h0
        public double b(Double d, Double d3) {
            return Math.pow(d.doubleValue(), d3.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class b extends i0 {
        b() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.tan(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class b0 extends h0 {
        b0() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.h0
        public double b(Double d, Double d3) {
            return ((d.doubleValue() % d3.doubleValue()) + d3.doubleValue()) % d3.doubleValue();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class c extends i0 {
        c() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.acos(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class c0 extends i0 {
        c0() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.sqrt(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class d extends i0 {
        d() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.asin(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class d0 extends i0 {
        d0() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.log(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class e extends i0 {
        e() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.atan(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class e0 extends i0 {
        e0() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.sin(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class f extends i0 {
        f() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.exp(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    private static abstract class f0 implements g0 {
        private f0() {
        }

        @Override // com.swmansion.reanimated.nodes.o.g0
        public double a(com.swmansion.reanimated.nodes.m[] mVarArr) {
            return b((Double) mVarArr[0].value(), (Double) mVarArr[1].value()) ? 1.0d : 0.0d;
        }

        public abstract boolean b(Double d, Double d3);

        /* synthetic */ f0(k kVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class g extends i0 {
        g() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.round(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    private interface g0 {
        double a(com.swmansion.reanimated.nodes.m[] mVarArr);
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class h extends i0 {
        h() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.abs(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    private static abstract class h0 implements g0 {
        private h0() {
        }

        @Override // com.swmansion.reanimated.nodes.o.g0
        public double a(com.swmansion.reanimated.nodes.m[] mVarArr) {
            double dDoubleValue = mVarArr[0].doubleValue().doubleValue();
            for (int i = 1; i < mVarArr.length; i++) {
                dDoubleValue = b(Double.valueOf(dDoubleValue), mVarArr[i].doubleValue());
            }
            return dDoubleValue;
        }

        public abstract double b(Double d, Double d3);

        /* synthetic */ h0(k kVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class i extends i0 {
        i() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.floor(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    private static abstract class i0 implements g0 {
        private i0() {
        }

        @Override // com.swmansion.reanimated.nodes.o.g0
        public double a(com.swmansion.reanimated.nodes.m[] mVarArr) {
            return b((Double) mVarArr[0].value());
        }

        public abstract double b(Double d);

        /* synthetic */ i0(k kVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class j extends i0 {
        j() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.i0
        public double b(Double d) {
            return Math.ceil(d.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class k extends h0 {
        k() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.h0
        public double b(Double d, Double d3) {
            return d.doubleValue() + d3.doubleValue();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class l extends h0 {
        l() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.h0
        public double b(Double d, Double d3) {
            return Math.min(d.doubleValue(), d3.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class m extends h0 {
        m() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.h0
        public double b(Double d, Double d3) {
            return Math.max(d.doubleValue(), d3.doubleValue());
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class n implements g0 {
        n() {
        }

        @Override // com.swmansion.reanimated.nodes.o.g0
        public double a(com.swmansion.reanimated.nodes.m[] mVarArr) {
            boolean zD = o.d(mVarArr[0].value());
            for (int i = 1; i < mVarArr.length && zD; i++) {
                zD = zD && o.d(mVarArr[i].value());
            }
            return zD ? 1.0d : 0.0d;
        }
    }

    /* JADX INFO: renamed from: com.swmansion.reanimated.nodes.o$o, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OperatorNode.java */
    static class C0307o implements g0 {
        C0307o() {
        }

        @Override // com.swmansion.reanimated.nodes.o.g0
        public double a(com.swmansion.reanimated.nodes.m[] mVarArr) {
            boolean zD = o.d(mVarArr[0].value());
            for (int i = 1; i < mVarArr.length && !zD; i++) {
                zD = zD || o.d(mVarArr[i].value());
            }
            return zD ? 1.0d : 0.0d;
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class p implements g0 {
        p() {
        }

        @Override // com.swmansion.reanimated.nodes.o.g0
        public double a(com.swmansion.reanimated.nodes.m[] mVarArr) {
            return o.d(mVarArr[0].value()) ? 0.0d : 1.0d;
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class q implements g0 {
        q() {
        }

        @Override // com.swmansion.reanimated.nodes.o.g0
        public double a(com.swmansion.reanimated.nodes.m[] mVarArr) {
            Object objValue = mVarArr[0].value();
            return (objValue == null || ((objValue instanceof Double) && ((Double) objValue).isNaN())) ? 0.0d : 1.0d;
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class r extends f0 {
        r() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.f0
        public boolean b(Double d, Double d3) {
            return (d == null || d3 == null || d.doubleValue() >= d3.doubleValue()) ? false : true;
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class s extends f0 {
        s() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.f0
        public boolean b(Double d, Double d3) {
            if (d == null || d3 == null) {
                return d == d3;
            }
            return d.doubleValue() == d3.doubleValue();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class t extends f0 {
        t() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.f0
        public boolean b(Double d, Double d3) {
            return (d == null || d3 == null || d.doubleValue() <= d3.doubleValue()) ? false : true;
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class u extends f0 {
        u() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.f0
        public boolean b(Double d, Double d3) {
            return d.doubleValue() <= d3.doubleValue();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class v extends h0 {
        v() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.h0
        public double b(Double d, Double d3) {
            return d.doubleValue() - d3.doubleValue();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class w extends f0 {
        w() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.f0
        public boolean b(Double d, Double d3) {
            return d.doubleValue() >= d3.doubleValue();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class x extends f0 {
        x() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.f0
        public boolean b(Double d, Double d3) {
            if (d == null || d3 == null) {
                return d == d3;
            }
            return d.doubleValue() != d3.doubleValue();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class y extends h0 {
        y() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.h0
        public double b(Double d, Double d3) {
            return d.doubleValue() * d3.doubleValue();
        }
    }

    /* JADX INFO: compiled from: OperatorNode.java */
    static class z extends h0 {
        z() {
            super(null);
        }

        @Override // com.swmansion.reanimated.nodes.o.h0
        public double b(Double d, Double d3) {
            return d.doubleValue() / d3.doubleValue();
        }
    }

    public o(int i2, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i2, readableMap, bVar);
        int[] iArrA = com.swmansion.reanimated.e.a(readableMap.getArray("input"));
        this.a = iArrA;
        this.f5289b = new com.swmansion.reanimated.nodes.m[iArrA.length];
        String string = readableMap.getString("op");
        if ("add".equals(string)) {
            this.c = d;
            return;
        }
        if ("sub".equals(string)) {
            this.c = f5286e;
            return;
        }
        if ("multiply".equals(string)) {
            this.c = f;
            return;
        }
        if ("divide".equals(string)) {
            this.c = g;
            return;
        }
        if ("pow".equals(string)) {
            this.c = h;
            return;
        }
        if ("modulo".equals(string)) {
            this.c = i;
            return;
        }
        if ("sqrt".equals(string)) {
            this.c = j;
            return;
        }
        if ("log".equals(string)) {
            this.c = k;
            return;
        }
        if ("sin".equals(string)) {
            this.c = l;
            return;
        }
        if ("cos".equals(string)) {
            this.c = m;
            return;
        }
        if ("tan".equals(string)) {
            this.c = n;
            return;
        }
        if ("acos".equals(string)) {
            this.c = o;
            return;
        }
        if ("asin".equals(string)) {
            this.c = p;
            return;
        }
        if ("atan".equals(string)) {
            this.c = q;
            return;
        }
        if ("exp".equals(string)) {
            this.c = r;
            return;
        }
        if ("round".equals(string)) {
            this.c = s;
            return;
        }
        if ("and".equals(string)) {
            this.c = y;
            return;
        }
        if ("or".equals(string)) {
            this.c = z;
            return;
        }
        if ("not".equals(string)) {
            this.c = A;
            return;
        }
        if ("defined".equals(string)) {
            this.c = B;
            return;
        }
        if ("lessThan".equals(string)) {
            this.c = C;
            return;
        }
        if ("eq".equals(string)) {
            this.c = D;
            return;
        }
        if ("greaterThan".equals(string)) {
            this.c = E;
            return;
        }
        if ("lessOrEq".equals(string)) {
            this.c = F;
            return;
        }
        if ("greaterOrEq".equals(string)) {
            this.c = G;
            return;
        }
        if ("neq".equals(string)) {
            this.c = H;
            return;
        }
        if ("abs".equals(string)) {
            this.c = f5287t;
            return;
        }
        if ("floor".equals(string)) {
            this.c = f5288u;
            return;
        }
        if ("ceil".equals(string)) {
            this.c = v;
            return;
        }
        if ("max".equals(string)) {
            this.c = x;
        } else {
            if ("min".equals(string)) {
                this.c = w;
                return;
            }
            throw new JSApplicationIllegalArgumentException("Unrecognized operator " + string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(Object obj) {
        return (obj == null || obj.equals(Double.valueOf(0.0d))) ? false : true;
    }

    @Override // com.swmansion.reanimated.nodes.m
    protected Object evaluate() {
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                return Double.valueOf(this.c.a(this.f5289b));
            }
            this.f5289b[i2] = this.mNodesManager.o(iArr[i2], com.swmansion.reanimated.nodes.m.class);
            i2++;
        }
    }
}
