package com.airbnb.lottie.parser.moshi;

import f2.f;
import f2.h;
import f2.i;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: JsonUtf8Reader.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends JsonReader {
    private static final i n = i.e("'\\");
    private static final i o = i.e("\"\\");
    private static final i p = i.e("{}[]:, \n\t\r\f/\\;#=");
    private static final i q = i.e("\n\r");
    private static final i r = i.e("*/");
    private final h h;
    private final f i;
    private int j = 0;
    private long k;
    private int l;
    private String m;

    d(h hVar) {
        if (hVar == null) {
            throw new NullPointerException("source == null");
        }
        this.h = hVar;
        this.i = hVar.i();
        D(6);
    }

    private void A0() throws IOException {
        long jQ = this.h.Q(p);
        f fVar = this.i;
        if (jQ == -1) {
            jQ = fVar.J0();
        }
        fVar.e(jQ);
    }

    private void L() throws IOException {
        if (this.f2085e) {
            return;
        }
        J("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    private int N() throws IOException {
        int[] iArr = this.f2084b;
        int i = this.a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iY = Y(true);
            this.i.readByte();
            if (iY != 44) {
                if (iY != 59) {
                    if (iY == 93) {
                        this.j = 4;
                        return 4;
                    }
                    J("Unterminated array");
                    throw null;
                }
                L();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                this.f2084b[this.a - 1] = 4;
                if (i2 == 5) {
                    int iY2 = Y(true);
                    this.i.readByte();
                    if (iY2 != 44) {
                        if (iY2 != 59) {
                            if (iY2 == 125) {
                                this.j = 2;
                                return 2;
                            }
                            J("Unterminated object");
                            throw null;
                        }
                        L();
                    }
                }
                int iY3 = Y(true);
                if (iY3 == 34) {
                    this.i.readByte();
                    this.j = 13;
                    return 13;
                }
                if (iY3 == 39) {
                    this.i.readByte();
                    L();
                    this.j = 12;
                    return 12;
                }
                if (iY3 != 125) {
                    L();
                    if (W((char) iY3)) {
                        this.j = 14;
                        return 14;
                    }
                    J("Expected name");
                    throw null;
                }
                if (i2 == 5) {
                    J("Expected name");
                    throw null;
                }
                this.i.readByte();
                this.j = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iY4 = Y(true);
                this.i.readByte();
                if (iY4 != 58) {
                    if (iY4 != 61) {
                        J("Expected ':'");
                        throw null;
                    }
                    L();
                    if (this.h.k0(1L) && this.i.p(0L) == 62) {
                        this.i.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (Y(false) == -1) {
                    this.j = 18;
                    return 18;
                }
                L();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iY5 = Y(true);
        if (iY5 == 34) {
            this.i.readByte();
            this.j = 9;
            return 9;
        }
        if (iY5 == 39) {
            L();
            this.i.readByte();
            this.j = 8;
            return 8;
        }
        if (iY5 != 44 && iY5 != 59) {
            if (iY5 == 91) {
                this.i.readByte();
                this.j = 3;
                return 3;
            }
            if (iY5 != 93) {
                if (iY5 == 123) {
                    this.i.readByte();
                    this.j = 1;
                    return 1;
                }
                int iJ0 = j0();
                if (iJ0 != 0) {
                    return iJ0;
                }
                int iM0 = m0();
                if (iM0 != 0) {
                    return iM0;
                }
                if (!W(this.i.p(0L))) {
                    J("Expected value");
                    throw null;
                }
                L();
                this.j = 10;
                return 10;
            }
            if (i2 == 1) {
                this.i.readByte();
                this.j = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            J("Unexpected value");
            throw null;
        }
        L();
        this.j = 7;
        return 7;
    }

    private int T(String str, JsonReader.a aVar) {
        int length = aVar.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(aVar.a[i])) {
                this.j = 0;
                this.c[this.a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    private boolean W(int i) throws IOException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        L();
        return false;
    }

    private int Y(boolean z) throws IOException {
        int i;
        int i2;
        byte bP;
        while (true) {
            while (true) {
                i2 = i + 1;
                if (!this.h.k0(i2)) {
                    if (z) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bP = this.i.p(i);
                i = (bP == 10 || bP == 32 || bP == 13 || bP == 9) ? i2 : 0;
            }
            this.i.e(i2 - 1);
            if (bP == 47) {
                if (!this.h.k0(2L)) {
                    return bP;
                }
                L();
                byte bP2 = this.i.p(1L);
                if (bP2 == 42) {
                    this.i.readByte();
                    this.i.readByte();
                    if (!y0()) {
                        J("Unterminated comment");
                        throw null;
                    }
                } else {
                    if (bP2 != 47) {
                        return bP;
                    }
                    this.i.readByte();
                    this.i.readByte();
                    z0();
                }
            } else {
                if (bP != 35) {
                    return bP;
                }
                L();
                z0();
            }
        }
    }

    private String a0(i iVar) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jQ = this.h.Q(iVar);
            if (jQ == -1) {
                J("Unterminated string");
                throw null;
            }
            if (this.i.p(jQ) != 92) {
                if (sb == null) {
                    String strA0 = this.i.A0(jQ);
                    this.i.readByte();
                    return strA0;
                }
                sb.append(this.i.A0(jQ));
                this.i.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.i.A0(jQ));
            this.i.readByte();
            sb.append(r0());
        }
    }

    private String i0() throws IOException {
        long jQ = this.h.Q(p);
        return jQ != -1 ? this.i.A0(jQ) : this.i.z0();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private int j0() throws IOException {
        int i;
        String str;
        String str2;
        byte bP = this.i.p(0L);
        if (bP == 116 || bP == 84) {
            i = 5;
            str = "true";
            str2 = "TRUE";
        } else if (bP == 102 || bP == 70) {
            i = 6;
            str = "false";
            str2 = "FALSE";
        } else {
            if (bP != 110 && bP != 78) {
                return 0;
            }
            i = 7;
            str = "null";
            str2 = "NULL";
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.h.k0(i3)) {
                return 0;
            }
            byte bP2 = this.i.p(i2);
            if (bP2 != str.charAt(i2) && bP2 != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.h.k0(length + 1) && W(this.i.p(length))) {
            return 0;
        }
        this.i.e(length);
        this.j = i;
        return i;
    }

    private int m0() throws IOException {
        boolean z = true;
        int i = 0;
        long j = 0;
        int i2 = 0;
        char c = 0;
        boolean z2 = true;
        boolean z3 = false;
        while (true) {
            int i3 = i2 + 1;
            if (!this.h.k0(i3)) {
                break;
            }
            byte bP = this.i.p(i2);
            if (bP != 43) {
                if (bP == 69 || bP == 101) {
                    if (c != 2 && c != 4) {
                        return i;
                    }
                    c = 5;
                } else if (bP != 45) {
                    if (bP != 46) {
                        if (bP < 48 || bP > 57) {
                            if (!W(bP)) {
                                break;
                            }
                            return 0;
                        }
                        if (c == z || c == 0) {
                            j = -(bP - 48);
                            i = 0;
                            c = 2;
                        } else {
                            if (c == 2) {
                                if (j == 0) {
                                    return i;
                                }
                                long j2 = (10 * j) - ((long) (bP - 48));
                                z2 &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                j = j2;
                            } else if (c == 3) {
                                i = 0;
                                c = 4;
                            } else if (c == 5 || c == 6) {
                                i = 0;
                                c = 7;
                            }
                            i = 0;
                        }
                    } else {
                        if (c != 2) {
                            return i;
                        }
                        c = 3;
                    }
                } else if (c == 0) {
                    c = 1;
                    z3 = true;
                } else if (c != 5) {
                    return i;
                }
                i2 = i3;
                z = true;
            } else if (c != 5) {
                return i;
            }
            c = 6;
            i2 = i3;
            z = true;
        }
        if (c == 2 && z2 && ((j != Long.MIN_VALUE || z3) && (j != 0 || !z3))) {
            if (!z3) {
                j = -j;
            }
            this.k = j;
            this.i.e(i2);
            this.j = 16;
            return 16;
        }
        if (c != 2 && c != 4 && c != 7) {
            return 0;
        }
        this.l = i2;
        this.j = 17;
        return 17;
    }

    private char r0() throws IOException {
        int i;
        int i2;
        if (!this.h.k0(1L)) {
            J("Unterminated escape sequence");
            throw null;
        }
        byte b2 = this.i.readByte();
        if (b2 == 10 || b2 == 34 || b2 == 39 || b2 == 47 || b2 == 92) {
            return (char) b2;
        }
        if (b2 == 98) {
            return '\b';
        }
        if (b2 == 102) {
            return '\f';
        }
        if (b2 == 110) {
            return '\n';
        }
        if (b2 == 114) {
            return '\r';
        }
        if (b2 == 116) {
            return '\t';
        }
        if (b2 != 117) {
            if (this.f2085e) {
                return (char) b2;
            }
            J("Invalid escape sequence: \\" + ((char) b2));
            throw null;
        }
        if (!this.h.k0(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            byte bP = this.i.p(i3);
            char c2 = (char) (c << 4);
            if (bP < 48 || bP > 57) {
                if (bP >= 97 && bP <= 102) {
                    i = bP - 97;
                } else {
                    if (bP < 65 || bP > 70) {
                        J("\\u" + this.i.A0(4L));
                        throw null;
                    }
                    i = bP - 65;
                }
                i2 = i + 10;
            } else {
                i2 = bP - 48;
            }
            c = (char) (c2 + i2);
        }
        this.i.e(4L);
        return c;
    }

    private void x0(i iVar) throws IOException {
        while (true) {
            long jQ = this.h.Q(iVar);
            if (jQ == -1) {
                J("Unterminated string");
                throw null;
            }
            if (this.i.p(jQ) != 92) {
                this.i.e(jQ + 1);
                return;
            } else {
                this.i.e(jQ + 1);
                r0();
            }
        }
    }

    private boolean y0() throws IOException {
        long jC = this.h.C(r);
        boolean z = jC != -1;
        f fVar = this.i;
        fVar.e(z ? jC + ((long) r.v()) : fVar.J0());
        return z;
    }

    private void z0() throws IOException {
        long jQ = this.h.Q(q);
        f fVar = this.i;
        fVar.e(jQ != -1 ? jQ + 1 : fVar.J0());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int E(JsonReader.a aVar) throws IOException {
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN < 12 || iN > 15) {
            return -1;
        }
        if (iN == 15) {
            return T(this.m, aVar);
        }
        int iI0 = this.h.I0(aVar.f2086b);
        if (iI0 != -1) {
            this.j = 0;
            this.c[this.a - 1] = aVar.a[iI0];
            return iI0;
        }
        String str = this.c[this.a - 1];
        String strW = w();
        int iT = T(strW, aVar);
        if (iT == -1) {
            this.j = 15;
            this.m = strW;
            this.c[this.a - 1] = str;
        }
        return iT;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void F() throws IOException {
        if (this.f) {
            throw new a("Cannot skip unexpected " + z() + " at " + getPath());
        }
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 14) {
            A0();
        } else if (iN == 13) {
            x0(o);
        } else if (iN == 12) {
            x0(n);
        } else if (iN != 15) {
            throw new a("Expected a name but was " + z() + " at path " + getPath());
        }
        this.j = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void G() throws IOException {
        if (this.f) {
            throw new a("Cannot skip unexpected " + z() + " at " + getPath());
        }
        int i = 0;
        do {
            int iN = this.j;
            if (iN == 0) {
                iN = N();
            }
            if (iN == 3) {
                D(1);
            } else {
                if (iN == 1) {
                    D(3);
                } else if (iN == 4) {
                    i--;
                    if (i < 0) {
                        throw new a("Expected a value but was " + z() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iN == 2) {
                    i--;
                    if (i < 0) {
                        throw new a("Expected a value but was " + z() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iN == 14 || iN == 10) {
                    A0();
                } else if (iN == 9 || iN == 13) {
                    x0(o);
                } else if (iN == 8 || iN == 12) {
                    x0(n);
                } else if (iN == 17) {
                    this.i.e(this.l);
                } else if (iN == 18) {
                    throw new a("Expected a value but was " + z() + " at path " + getPath());
                }
                this.j = 0;
            }
            i++;
            this.j = 0;
        } while (i != 0);
        int[] iArr = this.d;
        int i2 = this.a;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.c[i2 - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void b() throws IOException {
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 3) {
            D(1);
            this.d[this.a - 1] = 0;
            this.j = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + z() + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void c() throws IOException {
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 1) {
            D(3);
            this.j = 0;
            return;
        }
        throw new a("Expected BEGIN_OBJECT but was " + z() + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j = 0;
        this.f2084b[0] = 8;
        this.a = 1;
        this.i.a();
        this.h.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void f() throws IOException {
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN != 4) {
            throw new a("Expected END_ARRAY but was " + z() + " at path " + getPath());
        }
        int i = this.a - 1;
        this.a = i;
        int[] iArr = this.d;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void g() throws IOException {
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN != 2) {
            throw new a("Expected END_OBJECT but was " + z() + " at path " + getPath());
        }
        int i = this.a - 1;
        this.a = i;
        this.c[i] = null;
        int[] iArr = this.d;
        int i2 = i - 1;
        iArr[i2] = iArr[i2] + 1;
        this.j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean l() throws IOException {
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        return (iN == 2 || iN == 4 || iN == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean m() throws IOException {
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 5) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iN == 6) {
            this.j = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + z() + " at path " + getPath());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public double p() throws IOException {
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 16) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.k;
        }
        if (iN == 17) {
            this.m = this.i.A0(this.l);
        } else if (iN == 9) {
            this.m = a0(o);
        } else if (iN == 8) {
            this.m = a0(n);
        } else if (iN == 10) {
            this.m = i0();
        } else if (iN != 11) {
            throw new a("Expected a double but was " + z() + " at path " + getPath());
        }
        this.j = 11;
        try {
            double d = Double.parseDouble(this.m);
            if (this.f2085e || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.m = null;
                this.j = 0;
                int[] iArr2 = this.d;
                int i2 = this.a - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return d;
            }
            throw new b("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.m + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int s() throws IOException {
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 16) {
            long j = this.k;
            int i = (int) j;
            if (j == i) {
                this.j = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new a("Expected an int but was " + this.k + " at path " + getPath());
        }
        if (iN == 17) {
            this.m = this.i.A0(this.l);
        } else if (iN == 9 || iN == 8) {
            String strA0 = iN == 9 ? a0(o) : a0(n);
            this.m = strA0;
            try {
                int i3 = Integer.parseInt(strA0);
                this.j = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iN != 11) {
            throw new a("Expected an int but was " + z() + " at path " + getPath());
        }
        this.j = 11;
        try {
            double d = Double.parseDouble(this.m);
            int i5 = (int) d;
            if (i5 == d) {
                this.m = null;
                this.j = 0;
                int[] iArr3 = this.d;
                int i6 = this.a - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new a("Expected an int but was " + this.m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.m + " at path " + getPath());
        }
    }

    public String toString() {
        return "JsonReader(" + this.h + ")";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String w() throws IOException {
        String strA0;
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 14) {
            strA0 = i0();
        } else if (iN == 13) {
            strA0 = a0(o);
        } else if (iN == 12) {
            strA0 = a0(n);
        } else {
            if (iN != 15) {
                throw new a("Expected a name but was " + z() + " at path " + getPath());
            }
            strA0 = this.m;
        }
        this.j = 0;
        this.c[this.a - 1] = strA0;
        return strA0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String x() throws IOException {
        String strA0;
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        if (iN == 10) {
            strA0 = i0();
        } else if (iN == 9) {
            strA0 = a0(o);
        } else if (iN == 8) {
            strA0 = a0(n);
        } else if (iN == 11) {
            strA0 = this.m;
            this.m = null;
        } else if (iN == 16) {
            strA0 = Long.toString(this.k);
        } else {
            if (iN != 17) {
                throw new a("Expected a string but was " + z() + " at path " + getPath());
            }
            strA0 = this.i.A0(this.l);
        }
        this.j = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return strA0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public JsonReader.Token z() throws IOException {
        int iN = this.j;
        if (iN == 0) {
            iN = N();
        }
        switch (iN) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }
}
