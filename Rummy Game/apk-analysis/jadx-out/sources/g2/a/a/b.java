package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
final class b extends a {
    private final g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5633b;
    private final boolean c;
    private final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f5634e;
    private final int f;
    b g;
    b h;

    b(g gVar, boolean z, d dVar, d dVar2, int i) {
        super(327680);
        this.a = gVar;
        this.c = z;
        this.d = dVar;
        this.f5634e = dVar2;
        this.f = i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    static void g(int i, u uVar, d dVar) {
        int i2 = i >>> 24;
        if (i2 != 0 && i2 != 1) {
            switch (i2) {
                case 19:
                case 20:
                case 21:
                    dVar.e(i2);
                    break;
                case 22:
                    dVar.i(i >>> 16);
                    break;
                default:
                    switch (i2) {
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                            dVar.g(i);
                            break;
                        default:
                            dVar.c(i2, (i & 16776960) >> 8);
                            break;
                    }
                    break;
            }
        } else {
            dVar.i(i >>> 16);
        }
        if (uVar == null) {
            dVar.e(0);
            return;
        }
        byte[] bArr = uVar.a;
        int i3 = uVar.f5666b;
        dVar.f(bArr, i3, (bArr[i3] * 2) + 1);
    }

    static void i(b[] bVarArr, int i, d dVar) {
        int length = ((bVarArr.length - i) * 2) + 1;
        int i2 = i;
        while (true) {
            int iF = 0;
            if (i2 >= bVarArr.length) {
                break;
            }
            if (bVarArr[i2] != null) {
                iF = bVarArr[i2].f();
            }
            length += iF;
            i2++;
        }
        dVar.g(length);
        dVar.e(bVarArr.length - i);
        while (i < bVarArr.length) {
            b bVar = null;
            int i3 = 0;
            for (b bVar2 = bVarArr[i]; bVar2 != null; bVar2 = bVar2.g) {
                i3++;
                bVar2.d();
                bVar2.h = bVar;
                bVar = bVar2;
            }
            dVar.i(i3);
            while (bVar != null) {
                d dVar2 = bVar.d;
                dVar.f(dVar2.a, 0, dVar2.f5636b);
                bVar = bVar.h;
            }
            i++;
        }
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
    @Override // g2.a.a.a
    public void a(String str, Object obj) {
        int i;
        d dVar;
        g gVar;
        String strG;
        int iN;
        this.f5633b++;
        if (this.c) {
            this.d.i(this.a.N(str));
        }
        if (!(obj instanceof String)) {
            i = 66;
            if (obj instanceof Byte) {
                dVar = this.d;
                iN = this.a.p(((Byte) obj).byteValue()).a;
            } else {
                if (obj instanceof Boolean) {
                    this.d.c(90, this.a.p(((Boolean) obj).booleanValue() ? 1 : 0).a);
                    return;
                }
                if (obj instanceof Character) {
                    this.d.c(67, this.a.p(((Character) obj).charValue()).a);
                    return;
                }
                if (obj instanceof Short) {
                    this.d.c(83, this.a.p(((Short) obj).shortValue()).a);
                    return;
                }
                if (!(obj instanceof t)) {
                    int i2 = 0;
                    if (obj instanceof byte[]) {
                        byte[] bArr = (byte[]) obj;
                        this.d.c(91, bArr.length);
                        while (i2 < bArr.length) {
                            this.d.c(66, this.a.p(bArr[i2]).a);
                            i2++;
                        }
                        return;
                    }
                    if (obj instanceof boolean[]) {
                        boolean[] zArr = (boolean[]) obj;
                        this.d.c(91, zArr.length);
                        while (i2 < zArr.length) {
                            this.d.c(90, this.a.p(zArr[i2] ? 1 : 0).a);
                            i2++;
                        }
                        return;
                    }
                    if (obj instanceof short[]) {
                        short[] sArr = (short[]) obj;
                        this.d.c(91, sArr.length);
                        while (i2 < sArr.length) {
                            this.d.c(83, this.a.p(sArr[i2]).a);
                            i2++;
                        }
                        return;
                    }
                    if (obj instanceof char[]) {
                        char[] cArr = (char[]) obj;
                        this.d.c(91, cArr.length);
                        while (i2 < cArr.length) {
                            this.d.c(67, this.a.p(cArr[i2]).a);
                            i2++;
                        }
                        return;
                    }
                    if (obj instanceof int[]) {
                        int[] iArr = (int[]) obj;
                        this.d.c(91, iArr.length);
                        while (i2 < iArr.length) {
                            this.d.c(73, this.a.p(iArr[i2]).a);
                            i2++;
                        }
                        return;
                    }
                    if (obj instanceof long[]) {
                        long[] jArr = (long[]) obj;
                        this.d.c(91, jArr.length);
                        while (i2 < jArr.length) {
                            this.d.c(74, this.a.r(jArr[i2]).a);
                            i2++;
                        }
                        return;
                    }
                    if (obj instanceof float[]) {
                        float[] fArr = (float[]) obj;
                        this.d.c(91, fArr.length);
                        while (i2 < fArr.length) {
                            this.d.c(70, this.a.o(fArr[i2]).a);
                            i2++;
                        }
                        return;
                    }
                    if (!(obj instanceof double[])) {
                        o oVarS = this.a.s(obj);
                        this.d.c(".s.IFJDCS".charAt(oVarS.f5654b), oVarS.a);
                        return;
                    }
                    double[] dArr = (double[]) obj;
                    this.d.c(91, dArr.length);
                    while (i2 < dArr.length) {
                        this.d.c(68, this.a.n(dArr[i2]).a);
                        i2++;
                    }
                    return;
                }
                dVar = this.d;
                i = 99;
                gVar = this.a;
                strG = ((t) obj).g();
            }
            dVar.c(i, iN);
        }
        dVar = this.d;
        i = 115;
        gVar = this.a;
        strG = (String) obj;
        iN = gVar.N(strG);
        dVar.c(i, iN);
    }

    @Override // g2.a.a.a
    public a b(String str, String str2) {
        this.f5633b++;
        if (this.c) {
            this.d.i(this.a.N(str));
        }
        d dVar = this.d;
        dVar.c(64, this.a.N(str2));
        dVar.i(0);
        g gVar = this.a;
        d dVar2 = this.d;
        return new b(gVar, true, dVar2, dVar2, dVar2.f5636b - 2);
    }

    @Override // g2.a.a.a
    public a c(String str) {
        this.f5633b++;
        if (this.c) {
            this.d.i(this.a.N(str));
        }
        this.d.c(91, 0);
        g gVar = this.a;
        d dVar = this.d;
        return new b(gVar, false, dVar, dVar, dVar.f5636b - 2);
    }

    @Override // g2.a.a.a
    public void d() {
        d dVar = this.f5634e;
        if (dVar != null) {
            byte[] bArr = dVar.a;
            int i = this.f;
            int i2 = this.f5633b;
            bArr[i] = (byte) (i2 >>> 8);
            bArr[i + 1] = (byte) i2;
        }
    }

    @Override // g2.a.a.a
    public void e(String str, String str2, String str3) {
        this.f5633b++;
        if (this.c) {
            this.d.i(this.a.N(str));
        }
        d dVar = this.d;
        dVar.c(101, this.a.N(str2));
        dVar.i(this.a.N(str3));
    }

    int f() {
        int i = 0;
        for (b bVar = this; bVar != null; bVar = bVar.g) {
            i += bVar.d.f5636b;
        }
        return i;
    }

    void h(d dVar) {
        int i = 2;
        int i2 = 0;
        b bVar = null;
        for (b bVar2 = this; bVar2 != null; bVar2 = bVar2.g) {
            i2++;
            i += bVar2.d.f5636b;
            bVar2.d();
            bVar2.h = bVar;
            bVar = bVar2;
        }
        dVar.g(i);
        dVar.i(i2);
        while (bVar != null) {
            d dVar2 = bVar.d;
            dVar.f(dVar2.a, 0, dVar2.f5636b);
            bVar = bVar.h;
        }
    }
}
