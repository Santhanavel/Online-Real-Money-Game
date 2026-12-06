package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
public class g extends f {
    static final byte[] N;
    private b A;
    private c B;
    private int C;
    private d D;
    int E;
    d F;
    k G;
    k H;
    r I;
    r J;
    private boolean K;
    private boolean L;
    boolean M;
    e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5639b;
    int c;
    final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    o[] f5640e;
    int f;
    final o g;
    final o h;
    final o i;
    final o j;
    o[] k;
    private short l;
    private int m;
    private int n;
    String o;
    private int p;
    private int q;
    private int r;
    private int[] s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5641t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f5642u;
    private int v;
    private int w;
    private b x;
    private b y;
    private b z;

    static {
        k();
        byte[] bArr = new byte[220];
        for (int i = 0; i < 220; i++) {
            bArr[i] = (byte) ("AAAAAAAAAAAAAAAABCLMMDDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAADDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAANAAAAAAAAAAAAAAAAAAAAJJJJJJJJJJJJJJJJDOPAAAAAAGGGGGGGHIFBFAAFFAARQJJKKJJJJJJJJJJJJJJJJJJ".charAt(i) - 'A');
        }
        N = bArr;
    }

    public g(int i) {
        super(327680);
        this.c = 1;
        this.d = new d();
        o[] oVarArr = new o[256];
        this.f5640e = oVarArr;
        this.f = (int) (((double) oVarArr.length) * 0.75d);
        this.g = new o();
        this.h = new o();
        this.i = new o();
        this.j = new o();
        this.K = (i & 1) != 0;
        this.L = (i & 2) != 0;
    }

    private o A(String str) {
        this.h.e(8, str, null, null);
        o oVarY = y(this.h);
        if (oVarY != null) {
            return oVarY;
        }
        this.d.c(8, N(str));
        int i = this.c;
        this.c = i + 1;
        o oVar = new o(i, this.h);
        C(oVar);
        return oVar;
    }

    private void B(int i, int i2, int i3) {
        d dVar = this.d;
        dVar.a(i, i2);
        dVar.i(i3);
    }

    private void C(o oVar) {
        if (this.c + this.l > this.f) {
            int length = this.f5640e.length;
            int i = (length * 2) + 1;
            o[] oVarArr = new o[i];
            for (int i2 = length - 1; i2 >= 0; i2--) {
                o oVar2 = this.f5640e[i2];
                while (oVar2 != null) {
                    int i3 = oVar2.h % i;
                    o oVar3 = oVar2.i;
                    oVar2.i = oVarArr[i3];
                    oVarArr[i3] = oVar2;
                    oVar2 = oVar3;
                }
            }
            this.f5640e = oVarArr;
            this.f = (int) (((double) i) * 0.75d);
        }
        int i4 = oVar.h;
        o[] oVarArr2 = this.f5640e;
        int length2 = i4 % oVarArr2.length;
        oVar.i = oVarArr2[length2];
        oVarArr2[length2] = oVar;
    }

    private o F(o oVar) {
        short s = (short) (this.l + 1);
        this.l = s;
        o oVar2 = new o(s, this.g);
        C(oVar2);
        if (this.k == null) {
            this.k = new o[16];
        }
        short s2 = this.l;
        o[] oVarArr = this.k;
        if (s2 == oVarArr.length) {
            o[] oVarArr2 = new o[oVarArr.length * 2];
            System.arraycopy(oVarArr, 0, oVarArr2, 0, oVarArr.length);
            this.k = oVarArr2;
        }
        this.k[this.l] = oVar2;
        return oVar2;
    }

    static /* synthetic */ void k() {
    }

    private o y(o oVar) {
        o[] oVarArr = this.f5640e;
        o oVar2 = oVarArr[oVar.h % oVarArr.length];
        while (oVar2 != null && (oVar2.f5654b != oVar.f5654b || !oVar.h(oVar2))) {
            oVar2 = oVar2.i;
        }
        return oVar2;
    }

    private void z(int i, int i2, int i3) {
        d dVar = this.d;
        dVar.c(i, i2);
        dVar.i(i3);
    }

    int D(String str) {
        this.g.e(30, str, null, null);
        o oVarY = y(this.g);
        if (oVarY == null) {
            oVarY = F(this.g);
        }
        return oVarY.a;
    }

    o E(String str) {
        this.h.e(16, str, null, null);
        o oVarY = y(this.h);
        if (oVarY != null) {
            return oVarY;
        }
        this.d.c(16, N(str));
        int i = this.c;
        this.c = i + 1;
        o oVar = new o(i, this.h);
        C(oVar);
        return oVar;
    }

    protected String G(String str, String str2) {
        ClassLoader classLoader = g.class.getClassLoader();
        try {
            Class<?> cls = Class.forName(str.replace('/', '.'), false, classLoader);
            Class<?> cls2 = Class.forName(str2.replace('/', '.'), false, classLoader);
            if (cls.isAssignableFrom(cls2)) {
                return str;
            }
            if (cls2.isAssignableFrom(cls)) {
                return str2;
            }
            if (cls.isInterface() || cls2.isInterface()) {
                return "java/lang/Object";
            }
            do {
                cls = cls.getSuperclass();
            } while (!cls.isAssignableFrom(cls2));
            return cls.getName().replace('.', '/');
        } catch (Exception e2) {
            throw new RuntimeException(e2.toString());
        }
    }

    public int H(String str) {
        return t(str).a;
    }

    public int I(Object obj) {
        return s(obj).a;
    }

    public int J(String str, String str2, String str3) {
        return v(str, str2, str3).a;
    }

    public int K(int i, String str, String str2, String str3) {
        return q(i, str, str2, str3).a;
    }

    public int L(String str, String str2, String str3, boolean z) {
        return w(str, str2, str3, z).a;
    }

    public int M(String str, String str2) {
        return u(str, str2).a;
    }

    public int N(String str) {
        this.g.e(1, str, null, null);
        o oVarY = y(this.g);
        if (oVarY == null) {
            d dVar = this.d;
            dVar.e(1);
            dVar.j(str);
            int i = this.c;
            this.c = i + 1;
            oVarY = new o(i, this.g);
            C(oVarY);
        }
        return oVarY.a;
    }

    public byte[] O() {
        int i;
        String str;
        int i2;
        d dVar;
        if (this.c > 65535) {
            throw new RuntimeException("Class file too large!");
        }
        int iF = (this.r * 2) + 24;
        int i3 = 0;
        for (k kVar = this.G; kVar != null; kVar = (k) kVar.a) {
            i3++;
            iF += kVar.e();
        }
        int i4 = 0;
        for (r rVar = this.I; rVar != null; rVar = (r) rVar.f5658b) {
            i4++;
            iF += rVar.F();
        }
        d dVar2 = this.F;
        if (dVar2 != null) {
            iF += dVar2.f5636b + 8;
            N("BootstrapMethods");
            i = 1;
        } else {
            i = 0;
        }
        if (this.p != 0) {
            i++;
            iF += 8;
            N("Signature");
        }
        if (this.f5641t != 0) {
            i++;
            iF += 8;
            N("SourceFile");
        }
        d dVar3 = this.f5642u;
        if (dVar3 != null) {
            i++;
            iF += dVar3.f5636b + 6;
            N("SourceDebugExtension");
        }
        if (this.v != 0) {
            i++;
            iF += 10;
            N("EnclosingMethod");
        }
        if ((this.m & 131072) != 0) {
            i++;
            iF += 6;
            N("Deprecated");
        }
        int i5 = this.m;
        if ((i5 & 4096) != 0 && ((this.f5639b & 65535) < 49 || (i5 & 262144) != 0)) {
            i++;
            iF += 6;
            N("Synthetic");
        }
        d dVar4 = this.D;
        if (dVar4 != null) {
            i++;
            iF += dVar4.f5636b + 8;
            N("InnerClasses");
        }
        b bVar = this.x;
        if (bVar != null) {
            i++;
            iF += bVar.f() + 8;
            N("RuntimeVisibleAnnotations");
        }
        b bVar2 = this.y;
        if (bVar2 != null) {
            i++;
            iF += bVar2.f() + 8;
            N("RuntimeInvisibleAnnotations");
        }
        b bVar3 = this.z;
        if (bVar3 != null) {
            i++;
            iF += bVar3.f() + 8;
            N("RuntimeVisibleTypeAnnotations");
        }
        b bVar4 = this.A;
        if (bVar4 != null) {
            i++;
            iF += bVar4.f() + 8;
            N("RuntimeInvisibleTypeAnnotations");
        }
        int iB = iF;
        c cVar = this.B;
        if (cVar != null) {
            int iA = i + cVar.a();
            str = "SourceDebugExtension";
            iB += this.B.b(this, null, 0, -1, -1);
            i = iA;
        } else {
            str = "SourceDebugExtension";
        }
        d dVar5 = new d(iB + this.d.f5636b);
        dVar5.g(-889275714);
        dVar5.g(this.f5639b);
        dVar5.i(this.c);
        d dVar6 = this.d;
        dVar5.f(dVar6.a, 0, dVar6.f5636b);
        int i6 = this.m;
        dVar5.i((~(393216 | ((i6 & 262144) / 64))) & i6);
        dVar5.i(this.n);
        dVar5.i(this.q);
        dVar5.i(this.r);
        for (int i7 = 0; i7 < this.r; i7++) {
            dVar5.i(this.s[i7]);
        }
        dVar5.i(i3);
        for (k kVar2 = this.G; kVar2 != null; kVar2 = (k) kVar2.a) {
            kVar2.f(dVar5);
        }
        dVar5.i(i4);
        for (r rVar2 = this.I; rVar2 != null; rVar2 = (r) rVar2.f5658b) {
            rVar2.M(dVar5);
        }
        dVar5.i(i);
        if (this.F != null) {
            dVar5.i(N("BootstrapMethods"));
            dVar5.g(this.F.f5636b + 2);
            dVar5.i(this.E);
            d dVar7 = this.F;
            dVar5.f(dVar7.a, 0, dVar7.f5636b);
        }
        if (this.p != 0) {
            dVar5.i(N("Signature"));
            i2 = 2;
            dVar5.g(2);
            dVar5.i(this.p);
        } else {
            i2 = 2;
        }
        if (this.f5641t != 0) {
            dVar5.i(N("SourceFile"));
            dVar5.g(i2);
            dVar5.i(this.f5641t);
        }
        d dVar8 = this.f5642u;
        if (dVar8 != null) {
            int i8 = dVar8.f5636b;
            dVar5.i(N(str));
            dVar5.g(i8);
            dVar5.f(this.f5642u.a, 0, i8);
        }
        if (this.v != 0) {
            dVar5.i(N("EnclosingMethod"));
            dVar5.g(4);
            dVar5.i(this.v);
            dVar5.i(this.w);
        }
        if ((this.m & 131072) != 0) {
            dVar5.i(N("Deprecated"));
            dVar5.g(0);
        }
        int i9 = this.m;
        if ((i9 & 4096) != 0 && ((this.f5639b & 65535) < 49 || (i9 & 262144) != 0)) {
            dVar5.i(N("Synthetic"));
            dVar5.g(0);
        }
        if (this.D != null) {
            dVar5.i(N("InnerClasses"));
            dVar5.g(this.D.f5636b + 2);
            dVar5.i(this.C);
            d dVar9 = this.D;
            dVar5.f(dVar9.a, 0, dVar9.f5636b);
        }
        if (this.x != null) {
            dVar5.i(N("RuntimeVisibleAnnotations"));
            this.x.h(dVar5);
        }
        if (this.y != null) {
            dVar5.i(N("RuntimeInvisibleAnnotations"));
            this.y.h(dVar5);
        }
        if (this.z != null) {
            dVar5.i(N("RuntimeVisibleTypeAnnotations"));
            this.z.h(dVar5);
        }
        if (this.A != null) {
            dVar5.i(N("RuntimeInvisibleTypeAnnotations"));
            this.A.h(dVar5);
        }
        c cVar2 = this.B;
        if (cVar2 != null) {
            dVar = dVar5;
            cVar2.c(this, null, 0, -1, -1, dVar);
        } else {
            dVar = dVar5;
        }
        if (!this.M) {
            return dVar.a;
        }
        this.x = null;
        this.y = null;
        this.B = null;
        this.C = 0;
        this.D = null;
        this.E = 0;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = false;
        this.L = true;
        this.M = false;
        new e(dVar.a).m(this, 4);
        return O();
    }

    @Override // g2.a.a.f
    public final void a(int i, int i2, String str, String str2, String str3, String[] strArr) {
        this.f5639b = i;
        this.m = i2;
        this.n = H(str);
        this.o = str;
        if (str2 != null) {
            this.p = N(str2);
        }
        this.q = str3 == null ? 0 : H(str3);
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.r = length;
        this.s = new int[length];
        for (int i3 = 0; i3 < this.r; i3++) {
            this.s[i3] = H(strArr[i3]);
        }
    }

    @Override // g2.a.a.f
    public final a b(String str, boolean z) {
        d dVar = new d();
        dVar.i(N(str));
        dVar.i(0);
        b bVar = new b(this, true, dVar, dVar, 2);
        if (z) {
            bVar.g = this.x;
            this.x = bVar;
        } else {
            bVar.g = this.y;
            this.y = bVar;
        }
        return bVar;
    }

    @Override // g2.a.a.f
    public final void c(c cVar) {
        cVar.c = this.B;
        this.B = cVar;
    }

    @Override // g2.a.a.f
    public final void d() {
    }

    @Override // g2.a.a.f
    public final j e(int i, String str, String str2, String str3, Object obj) {
        return new k(this, i, str, str2, str3, obj);
    }

    @Override // g2.a.a.f
    public final void f(String str, String str2, String str3, int i) {
        if (this.D == null) {
            this.D = new d();
        }
        o oVarT = t(str);
        if (oVarT.c == 0) {
            this.C++;
            this.D.i(oVarT.a);
            this.D.i(str2 == null ? 0 : H(str2));
            this.D.i(str3 != null ? N(str3) : 0);
            this.D.i(i);
            oVarT.c = this.C;
        }
    }

    @Override // g2.a.a.f
    public final q g(int i, String str, String str2, String str3, String[] strArr) {
        return new r(this, i, str, str2, str3, strArr, this.K, this.L);
    }

    @Override // g2.a.a.f
    public final void h(String str, String str2, String str3) {
        this.v = H(str);
        if (str2 == null || str3 == null) {
            return;
        }
        this.w = M(str2, str3);
    }

    @Override // g2.a.a.f
    public final void i(String str, String str2) {
        if (str != null) {
            this.f5641t = N(str);
        }
        if (str2 != null) {
            d dVar = new d();
            dVar.d(str2, 0, Integer.MAX_VALUE);
            this.f5642u = dVar;
        }
    }

    @Override // g2.a.a.f
    public final a j(int i, u uVar, String str, boolean z) {
        d dVar = new d();
        b.g(i, uVar, dVar);
        dVar.i(N(str));
        dVar.i(0);
        b bVar = new b(this, true, dVar, dVar, dVar.f5636b - 2);
        if (z) {
            bVar.g = this.z;
            this.z = bVar;
        } else {
            bVar.g = this.A;
            this.A = bVar;
        }
        return bVar;
    }

    int l(int i, int i2) {
        o oVar = this.h;
        oVar.f5654b = 32;
        oVar.d = ((long) i) | (((long) i2) << 32);
        oVar.h = (i + 32 + i2) & Integer.MAX_VALUE;
        o oVarY = y(oVar);
        if (oVarY == null) {
            o[] oVarArr = this.k;
            String str = oVarArr[i].f5655e;
            String str2 = oVarArr[i2].f5655e;
            this.h.c = D(G(str, str2));
            oVarY = new o(0, this.h);
            C(oVarY);
        }
        return oVarY.c;
    }

    int m(String str, int i) {
        o oVar = this.g;
        oVar.f5654b = 31;
        oVar.c = i;
        oVar.f5655e = str;
        oVar.h = (str.hashCode() + 31 + i) & Integer.MAX_VALUE;
        o oVarY = y(this.g);
        if (oVarY == null) {
            oVarY = F(this.g);
        }
        return oVarY.a;
    }

    o n(double d) {
        this.g.a(d);
        o oVarY = y(this.g);
        if (oVarY != null) {
            return oVarY;
        }
        d dVar = this.d;
        dVar.e(6);
        dVar.h(this.g.d);
        o oVar = new o(this.c, this.g);
        this.c += 2;
        C(oVar);
        return oVar;
    }

    o o(float f) {
        this.g.b(f);
        o oVarY = y(this.g);
        if (oVarY != null) {
            return oVarY;
        }
        d dVar = this.d;
        dVar.e(4);
        dVar.g(this.g.c);
        int i = this.c;
        this.c = i + 1;
        o oVar = new o(i, this.g);
        C(oVar);
        return oVar;
    }

    o p(int i) {
        this.g.c(i);
        o oVarY = y(this.g);
        if (oVarY != null) {
            return oVarY;
        }
        d dVar = this.d;
        dVar.e(3);
        dVar.g(i);
        int i2 = this.c;
        this.c = i2 + 1;
        o oVar = new o(i2, this.g);
        C(oVar);
        return oVar;
    }

    o q(int i, String str, String str2, String str3) {
        int iL;
        this.j.e(i + 20, str, str2, str3);
        o oVarY = y(this.j);
        if (oVarY != null) {
            return oVarY;
        }
        if (i <= 4) {
            iL = J(str, str2, str3);
        } else {
            iL = L(str, str2, str3, i == 9);
        }
        B(15, i, iL);
        int i2 = this.c;
        this.c = i2 + 1;
        o oVar = new o(i2, this.j);
        C(oVar);
        return oVar;
    }

    o r(long j) {
        this.g.f(j);
        o oVarY = y(this.g);
        if (oVarY != null) {
            return oVarY;
        }
        d dVar = this.d;
        dVar.e(5);
        dVar.h(j);
        o oVar = new o(this.c, this.g);
        this.c += 2;
        C(oVar);
        return oVar;
    }

    o s(Object obj) {
        if (obj instanceof Integer) {
            return p(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return p(((Byte) obj).intValue());
        }
        if (obj instanceof Character) {
            return p(((Character) obj).charValue());
        }
        if (obj instanceof Short) {
            return p(((Short) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return p(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Float) {
            return o(((Float) obj).floatValue());
        }
        if (obj instanceof Long) {
            return r(((Long) obj).longValue());
        }
        if (obj instanceof Double) {
            return n(((Double) obj).doubleValue());
        }
        if (obj instanceof String) {
            return A((String) obj);
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            int iN = tVar.n();
            if (iN == 10) {
                return t(tVar.i());
            }
            String strG = tVar.g();
            return iN == 11 ? E(strG) : t(strG);
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            return q(mVar.a, mVar.f5651b, mVar.c, mVar.d);
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("value ");
        stringBuffer.append(obj);
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    o t(String str) {
        this.h.e(7, str, null, null);
        o oVarY = y(this.h);
        if (oVarY != null) {
            return oVarY;
        }
        this.d.c(7, N(str));
        int i = this.c;
        this.c = i + 1;
        o oVar = new o(i, this.h);
        C(oVar);
        return oVar;
    }

    o u(String str, String str2) {
        this.h.e(12, str, str2, null);
        o oVarY = y(this.h);
        if (oVarY != null) {
            return oVarY;
        }
        z(12, N(str), N(str2));
        int i = this.c;
        this.c = i + 1;
        o oVar = new o(i, this.h);
        C(oVar);
        return oVar;
    }

    o v(String str, String str2, String str3) {
        this.i.e(9, str, str2, str3);
        o oVarY = y(this.i);
        if (oVarY != null) {
            return oVarY;
        }
        z(9, H(str), M(str2, str3));
        int i = this.c;
        this.c = i + 1;
        o oVar = new o(i, this.i);
        C(oVar);
        return oVar;
    }

    o w(String str, String str2, String str3, boolean z) {
        int i = z ? 11 : 10;
        this.i.e(i, str, str2, str3);
        o oVarY = y(this.i);
        if (oVarY != null) {
            return oVarY;
        }
        z(i, H(str), M(str2, str3));
        int i2 = this.c;
        this.c = i2 + 1;
        o oVar = new o(i2, this.i);
        C(oVar);
        return oVar;
    }

    o x(String str, String str2, m mVar, Object... objArr) {
        int i;
        d dVar = this.F;
        if (dVar == null) {
            dVar = new d();
            this.F = dVar;
        }
        int i2 = dVar.f5636b;
        int iHashCode = mVar.hashCode();
        dVar.i(K(mVar.a, mVar.f5651b, mVar.c, mVar.d));
        int length = objArr.length;
        dVar.i(length);
        for (Object obj : objArr) {
            iHashCode ^= obj.hashCode();
            dVar.i(I(obj));
        }
        byte[] bArr = dVar.a;
        int i3 = (length + 2) << 1;
        int i4 = iHashCode & Integer.MAX_VALUE;
        o[] oVarArr = this.f5640e;
        o oVar = oVarArr[i4 % oVarArr.length];
        loop1: while (oVar != null) {
            if (oVar.f5654b == 33 && oVar.h == i4) {
                int i5 = oVar.c;
                int i6 = 0;
                while (true) {
                    if (i6 >= i3) {
                        break loop1;
                    }
                    if (bArr[i2 + i6] != bArr[i5 + i6]) {
                        break;
                    }
                    i6++;
                }
            }
            oVar = oVar.i;
        }
        if (oVar != null) {
            i = oVar.a;
            dVar.f5636b = i2;
        } else {
            i = this.E;
            this.E = i + 1;
            o oVar2 = new o(i);
            oVar2.d(i2, i4);
            C(oVar2);
        }
        this.i.g(str, str2, i);
        o oVarY = y(this.i);
        if (oVarY != null) {
            return oVarY;
        }
        z(18, i, M(str, str2));
        int i7 = this.c;
        this.c = i7 + 1;
        o oVar3 = new o(i7, this.i);
        C(oVar3);
        return oVar3;
    }
}
