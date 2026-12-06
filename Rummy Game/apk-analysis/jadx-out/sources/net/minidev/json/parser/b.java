package net.minidev.json.parser;

import d2.a.b.m.f;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: JSONParserBase.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class b {
    protected static boolean[] r;
    protected static boolean[] s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected static boolean[] f6551t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected static boolean[] f6552u;
    protected static boolean[] v;
    protected char a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6553b;
    protected final a c = new a(15);
    protected Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f6554e;
    protected int f;
    protected final boolean g;
    protected final boolean h;
    protected final boolean i;
    protected final boolean j;
    protected final boolean k;
    protected final boolean l;
    protected final boolean m;
    protected final boolean n;
    protected final boolean o;
    protected final boolean p;
    protected final boolean q;

    /* JADX INFO: compiled from: JSONParserBase.java */
    public static class a {
        char[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6555b = -1;

        public a(int i) {
            this.a = new char[i];
        }

        public void a(char c) {
            int i = this.f6555b + 1;
            this.f6555b = i;
            char[] cArr = this.a;
            if (cArr.length <= i) {
                char[] cArr2 = new char[(cArr.length * 2) + 1];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                this.a = cArr2;
            }
            this.a[this.f6555b] = c;
        }

        public void b() {
            this.f6555b = -1;
        }

        public String toString() {
            return new String(this.a, 0, this.f6555b + 1);
        }
    }

    static {
        boolean[] zArr = new boolean[126];
        r = zArr;
        boolean[] zArr2 = new boolean[126];
        s = zArr2;
        boolean[] zArr3 = new boolean[126];
        f6551t = zArr3;
        boolean[] zArr4 = new boolean[126];
        f6552u = zArr4;
        boolean[] zArr5 = new boolean[126];
        v = zArr5;
        zArr3[26] = true;
        zArr3[58] = true;
        zArr4[26] = true;
        zArr4[125] = true;
        zArr4[44] = true;
        zArr2[26] = true;
        zArr2[93] = true;
        zArr2[44] = true;
        zArr5[26] = true;
        zArr[58] = true;
        zArr[44] = true;
        zArr[26] = true;
        zArr[125] = true;
        zArr[93] = true;
    }

    public b(int i) {
        this.h = (i & 4) > 0;
        this.i = (i & 2) > 0;
        this.j = (i & 1) > 0;
        this.n = (i & 8) > 0;
        this.p = (i & 16) > 0;
        this.g = (i & 32) > 0;
        this.k = (i & 64) > 0;
        this.o = (i & 128) > 0;
        this.l = (i & 768) != 768;
        this.m = (i & 512) == 0;
        this.q = (i & 1024) > 0;
    }

    public void a() throws ParseException {
        if (this.n) {
            return;
        }
        int length = this.f6554e.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = this.f6554e.charAt(i);
            if (cCharAt >= 0) {
                if (cCharAt <= 31) {
                    throw new ParseException(this.f + i, 0, Character.valueOf(cCharAt));
                }
                if (cCharAt == 127 && this.q) {
                    throw new ParseException(this.f + i, 0, Character.valueOf(cCharAt));
                }
            }
        }
    }

    public void b() throws ParseException {
        int length = this.f6554e.length();
        if (length == 1) {
            return;
        }
        if (length == 2) {
            if (this.f6554e.equals("00")) {
                throw new ParseException(this.f, 6, this.f6554e);
            }
            return;
        }
        char cCharAt = this.f6554e.charAt(0);
        char cCharAt2 = this.f6554e.charAt(1);
        if (cCharAt != '-') {
            if (cCharAt == '0' && cCharAt2 >= '0' && cCharAt2 <= '9') {
                throw new ParseException(this.f, 6, this.f6554e);
            }
            return;
        }
        char cCharAt3 = this.f6554e.charAt(2);
        if (cCharAt2 == '0' && cCharAt3 >= '0' && cCharAt3 <= '9') {
            throw new ParseException(this.f, 6, this.f6554e);
        }
    }

    protected Number c() throws ParseException {
        if (!this.g) {
            b();
        }
        if (this.o) {
            return this.f6554e.length() > 18 ? new BigDecimal(this.f6554e) : Double.valueOf(Double.parseDouble(this.f6554e));
        }
        return Float.valueOf(Float.parseFloat(this.f6554e));
    }

    protected <T> T d(f<T> fVar) throws ParseException {
        this.f = -1;
        try {
            f();
            T t2 = (T) h(fVar);
            if (this.l) {
                if (!this.m) {
                    t();
                }
                if (this.a != 26) {
                    throw new ParseException(this.f - 1, 1, Character.valueOf(this.a));
                }
            }
            this.f6554e = null;
            this.d = null;
            return t2;
        } catch (IOException e2) {
            throw new ParseException(this.f, e2);
        }
    }

    protected Number e(String str) throws ParseException {
        int i;
        int i2;
        boolean z;
        boolean z2;
        int length = str.length();
        boolean z3 = false;
        if (str.charAt(0) == '-') {
            i = 20;
            if (!this.g && length >= 3 && str.charAt(1) == '0') {
                throw new ParseException(this.f, 6, str);
            }
            i2 = 1;
            z = true;
        } else {
            if (!this.g && length >= 2 && str.charAt(0) == '0') {
                throw new ParseException(this.f, 6, str);
            }
            i = 19;
            i2 = 0;
            z = false;
        }
        if (length < i) {
            z2 = false;
        } else {
            if (length > i) {
                return new BigInteger(str, 10);
            }
            length--;
            z2 = true;
        }
        long jCharAt = 0;
        while (i2 < length) {
            jCharAt = (jCharAt * 10) + ((long) ('0' - str.charAt(i2)));
            i2++;
        }
        if (z2) {
            if (jCharAt <= -922337203685477580L) {
                if (jCharAt >= -922337203685477580L) {
                    z3 = z ? true : true;
                }
            }
            if (z3) {
                return new BigInteger(str, 10);
            }
            jCharAt = (jCharAt * 10) + ((long) ('0' - str.charAt(i2)));
        }
        if (z) {
            return (!this.p || jCharAt < -2147483648L) ? Long.valueOf(jCharAt) : Integer.valueOf((int) jCharAt);
        }
        long j = -jCharAt;
        return (!this.p || j > 2147483647L) ? Long.valueOf(j) : Integer.valueOf((int) j);
    }

    protected abstract void f() throws IOException;

    protected <T> T g(f<T> fVar) throws ParseException, IOException {
        char c;
        Object objC = fVar.c();
        if (this.a != '[') {
            throw new RuntimeException("Internal Error");
        }
        f();
        if (this.a == ',' && !this.k) {
            throw new ParseException(this.f, 0, Character.valueOf(this.a));
        }
        while (true) {
            boolean z = false;
            while (true) {
                c = this.a;
                if (c != '\t' && c != '\n' && c != '\r') {
                    if (c == 26) {
                        throw new ParseException(this.f - 1, 3, "EOF");
                    }
                    if (c != ' ') {
                        if (c != ',') {
                            break;
                        }
                        if (z && !this.k) {
                            throw new ParseException(this.f, 0, Character.valueOf(this.a));
                        }
                        f();
                        z = true;
                    }
                }
                f();
            }
            if (c != ':') {
                if (c == ']') {
                    if (z && !this.k) {
                        throw new ParseException(this.f, 0, Character.valueOf(this.a));
                    }
                    f();
                    return fVar.b(objC);
                }
                if (c != '}') {
                    fVar.a(objC, i(fVar, s));
                }
            }
            throw new ParseException(this.f, 0, Character.valueOf(this.a));
        }
    }

    protected <T> T h(f<T> fVar) throws ParseException, IOException {
        while (true) {
            char c = this.a;
            if (c != '\t' && c != '\n') {
                switch (c) {
                    case '\r':
                    case ' ':
                        break;
                    case '\"':
                    case '\'':
                        o();
                        return fVar.b(this.f6554e);
                    case '-':
                        Object objL = l(v);
                        this.d = objL;
                        return fVar.b(objL);
                    case 'N':
                        j(v);
                        if (!this.h) {
                            throw new ParseException(this.f, 1, this.f6554e);
                        }
                        if ("NaN".equals(this.f6554e)) {
                            return fVar.b(Float.valueOf(Float.NaN));
                        }
                        if (this.i) {
                            return fVar.b(this.f6554e);
                        }
                        throw new ParseException(this.f, 1, this.f6554e);
                    case '[':
                        return (T) g(fVar);
                    case ']':
                    case '}':
                        break;
                    case 'f':
                        j(v);
                        if ("false".equals(this.f6554e)) {
                            return fVar.b(Boolean.FALSE);
                        }
                        if (this.i) {
                            return fVar.b(this.f6554e);
                        }
                        throw new ParseException(this.f, 1, this.f6554e);
                    case 'n':
                        j(v);
                        if ("null".equals(this.f6554e)) {
                            return null;
                        }
                        if (this.i) {
                            return fVar.b(this.f6554e);
                        }
                        throw new ParseException(this.f, 1, this.f6554e);
                    case 't':
                        j(v);
                        if ("true".equals(this.f6554e)) {
                            return fVar.b(Boolean.TRUE);
                        }
                        if (this.i) {
                            return fVar.b(this.f6554e);
                        }
                        throw new ParseException(this.f, 1, this.f6554e);
                    case '{':
                        return (T) m(fVar);
                    default:
                        switch (c) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                Object objL2 = l(v);
                                this.d = objL2;
                                return fVar.b(objL2);
                            case ':':
                                break;
                            default:
                                j(v);
                                if (this.i) {
                                    return fVar.b(this.f6554e);
                                }
                                throw new ParseException(this.f, 1, this.f6554e);
                        }
                        break;
                }
            }
            f();
        }
        throw new ParseException(this.f, 0, Character.valueOf(this.a));
    }

    protected Object i(f<?> fVar, boolean[] zArr) throws ParseException, IOException {
        while (true) {
            char c = this.a;
            if (c != '\t' && c != '\n') {
                switch (c) {
                    case '\r':
                    case ' ':
                        break;
                    case '\"':
                    case '\'':
                        o();
                        return this.f6554e;
                    case '-':
                        return l(zArr);
                    case 'N':
                        j(zArr);
                        if (!this.h) {
                            throw new ParseException(this.f, 1, this.f6554e);
                        }
                        if ("NaN".equals(this.f6554e)) {
                            return Float.valueOf(Float.NaN);
                        }
                        if (this.i) {
                            return this.f6554e;
                        }
                        throw new ParseException(this.f, 1, this.f6554e);
                    case '[':
                        return g(fVar.f(this.f6553b));
                    case ']':
                    case '}':
                        break;
                    case 'f':
                        j(zArr);
                        if ("false".equals(this.f6554e)) {
                            return Boolean.FALSE;
                        }
                        if (this.i) {
                            return this.f6554e;
                        }
                        throw new ParseException(this.f, 1, this.f6554e);
                    case 'n':
                        j(zArr);
                        if ("null".equals(this.f6554e)) {
                            return null;
                        }
                        if (this.i) {
                            return this.f6554e;
                        }
                        throw new ParseException(this.f, 1, this.f6554e);
                    case 't':
                        j(zArr);
                        if ("true".equals(this.f6554e)) {
                            return Boolean.TRUE;
                        }
                        if (this.i) {
                            return this.f6554e;
                        }
                        throw new ParseException(this.f, 1, this.f6554e);
                    case '{':
                        return m(fVar.g(this.f6553b));
                    default:
                        switch (c) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                return l(zArr);
                            case ':':
                                break;
                            default:
                                j(zArr);
                                if (this.i) {
                                    return this.f6554e;
                                }
                                throw new ParseException(this.f, 1, this.f6554e);
                        }
                        break;
                }
            }
            f();
        }
        throw new ParseException(this.f, 0, Character.valueOf(this.a));
    }

    protected abstract void j(boolean[] zArr) throws IOException;

    protected abstract void k() throws ParseException, IOException;

    protected abstract Object l(boolean[] zArr) throws ParseException, IOException;

    protected <T> T m(f<T> fVar) throws ParseException, IOException {
        if (this.a != '{') {
            throw new RuntimeException("Internal Error");
        }
        Object objD = fVar.d();
        boolean z = false;
        while (true) {
            f();
            char c = this.a;
            if (c != '\t' && c != '\n' && c != '\r' && c != ' ') {
                if (c != ',') {
                    if (c == ':' || c == '[' || c == ']' || c == '{') {
                        throw new ParseException(this.f, 0, Character.valueOf(this.a));
                    }
                    if (c == '}') {
                        if (z && !this.k) {
                            throw new ParseException(this.f, 0, Character.valueOf(this.a));
                        }
                        f();
                        return fVar.b(objD);
                    }
                    if (c == '\"' || c == '\'') {
                        o();
                    } else {
                        j(f6551t);
                        if (!this.i) {
                            throw new ParseException(this.f, 1, this.f6554e);
                        }
                    }
                    String str = this.f6554e;
                    t();
                    char c2 = this.a;
                    if (c2 != ':') {
                        if (c2 == 26) {
                            throw new ParseException(this.f - 1, 3, null);
                        }
                        throw new ParseException(this.f - 1, 0, Character.valueOf(this.a));
                    }
                    k();
                    this.f6553b = str;
                    fVar.e(objD, str, i(fVar, f6552u));
                    this.f6553b = null;
                    t();
                    char c3 = this.a;
                    if (c3 == '}') {
                        f();
                        return fVar.b(objD);
                    }
                    if (c3 == 26) {
                        throw new ParseException(this.f - 1, 3, null);
                    }
                    if (c3 != ',') {
                        throw new ParseException(this.f - 1, 1, Character.valueOf(this.a));
                    }
                } else if (z && !this.k) {
                    throw new ParseException(this.f, 0, Character.valueOf(this.a));
                }
                z = true;
            }
        }
    }

    abstract void n() throws IOException;

    protected abstract void o() throws ParseException, IOException;

    protected void p() throws ParseException, IOException {
        char c = this.a;
        while (true) {
            f();
            char c2 = this.a;
            if (c2 == '\"' || c2 == '\'') {
                char c3 = this.a;
                if (c == c3) {
                    f();
                    this.f6554e = this.c.toString();
                    return;
                }
                this.c.a(c3);
            } else if (c2 == '\\') {
                f();
                char c4 = this.a;
                if (c4 == '\"') {
                    this.c.a('\"');
                } else if (c4 == '\'') {
                    this.c.a('\'');
                } else if (c4 == '/') {
                    this.c.a('/');
                } else if (c4 == '\\') {
                    this.c.a('\\');
                } else if (c4 == 'b') {
                    this.c.a('\b');
                } else if (c4 == 'f') {
                    this.c.a('\f');
                } else if (c4 == 'n') {
                    this.c.a('\n');
                } else if (c4 == 'r') {
                    this.c.a('\r');
                } else if (c4 == 'x') {
                    this.c.a(q(2));
                } else if (c4 == 't') {
                    this.c.a('\t');
                } else if (c4 == 'u') {
                    this.c.a(q(4));
                }
            } else if (c2 != 127) {
                switch (c2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case '\b':
                    case '\t':
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        if (!this.n) {
                            throw new ParseException(this.f, 0, Character.valueOf(this.a));
                        }
                        continue;
                        break;
                    case 26:
                        throw new ParseException(this.f - 1, 3, null);
                }
                this.c.a(this.a);
            } else if (this.n) {
                continue;
            } else {
                if (this.q) {
                    throw new ParseException(this.f, 0, Character.valueOf(this.a));
                }
                this.c.a(this.a);
            }
        }
    }

    protected char q(int i) throws ParseException, IOException {
        int i2;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = i4 * 16;
            f();
            char c = this.a;
            if (c > '9' || c < '0') {
                char c2 = this.a;
                if (c2 > 'F' || c2 < 'A') {
                    char c3 = this.a;
                    if (c3 < 'a' || c3 > 'f') {
                        if (this.a == 26) {
                            throw new ParseException(this.f, 3, "EOF");
                        }
                        throw new ParseException(this.f, 4, Character.valueOf(this.a));
                    }
                    i2 = c3 - 'a';
                } else {
                    i2 = c2 - 'A';
                }
                i3 = i2 + 10;
            } else {
                i3 = c - '0';
            }
            i4 = i6 + i3;
        }
        return (char) i4;
    }

    protected void r() throws IOException {
        while (true) {
            char c = this.a;
            if (c < '0' || c > '9') {
                return;
            } else {
                n();
            }
        }
    }

    protected void s(boolean[] zArr) throws IOException {
        while (true) {
            char c = this.a;
            if (c == 26) {
                return;
            }
            if (c >= 0 && c < '~' && zArr[c]) {
                return;
            } else {
                n();
            }
        }
    }

    protected void t() throws IOException {
        while (true) {
            char c = this.a;
            if (c > ' ' || c == 26) {
                return;
            } else {
                n();
            }
        }
    }
}
