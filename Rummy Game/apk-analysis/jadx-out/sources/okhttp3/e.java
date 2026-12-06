package okhttp3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CacheControl.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static final b n = new b(null);
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6587b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f6588e;
    private final boolean f;
    private final boolean g;
    private final int h;
    private final int i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private String m;

    /* JADX INFO: compiled from: CacheControl.kt */
    public static final class a {
        private boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6589b;
        private int c = -1;
        private int d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6590e = -1;
        private boolean f;
        private boolean g;
        private boolean h;

        private final int b(long j) {
            if (j > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            return (int) j;
        }

        public final e a() {
            return new e(this.a, this.f6589b, this.c, -1, false, false, false, this.d, this.f6590e, this.f, this.g, this.h, null, null);
        }

        public final a c(int i, TimeUnit timeUnit) {
            kotlin.u.d.l.e(timeUnit, "timeUnit");
            if (i >= 0) {
                this.d = b(timeUnit.toSeconds(i));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i).toString());
        }

        public final a d() {
            this.a = true;
            return this;
        }

        public final a e() {
            this.f6589b = true;
            return this;
        }

        public final a f() {
            this.f = true;
            return this;
        }
    }

    /* JADX INFO: compiled from: CacheControl.kt */
    public static final class b {
        private b() {
        }

        private final int a(String str, String str2, int i) {
            int length = str.length();
            while (i < length) {
                if (kotlin.text.q.F(str2, str.charAt(i), false, 2, null)) {
                    return i;
                }
                i++;
            }
            return str.length();
        }

        /* JADX WARN: Code duplicated, block: B:116:0x0183 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:15:0x004a  */
        /* JADX WARN: Code duplicated, block: B:17:0x0054  */
        /* JADX WARN: Code duplicated, block: B:19:0x0063  */
        /* JADX WARN: Code duplicated, block: B:21:0x0073  */
        /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:48:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:49:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:51:0x0100  */
        /* JADX WARN: Code duplicated, block: B:52:0x0104  */
        /* JADX WARN: Code duplicated, block: B:54:0x010c  */
        /* JADX WARN: Code duplicated, block: B:55:0x0113  */
        /* JADX WARN: Code duplicated, block: B:57:0x011c  */
        /* JADX WARN: Code duplicated, block: B:58:0x0121  */
        /* JADX WARN: Code duplicated, block: B:60:0x0129  */
        /* JADX WARN: Code duplicated, block: B:61:0x012c  */
        /* JADX WARN: Code duplicated, block: B:63:0x0134  */
        /* JADX WARN: Code duplicated, block: B:64:0x0137  */
        /* JADX WARN: Code duplicated, block: B:66:0x013f  */
        /* JADX WARN: Code duplicated, block: B:67:0x0143  */
        /* JADX WARN: Code duplicated, block: B:69:0x014b  */
        /* JADX WARN: Code duplicated, block: B:70:0x0154  */
        /* JADX WARN: Code duplicated, block: B:72:0x015c  */
        /* JADX WARN: Code duplicated, block: B:73:0x0162  */
        /* JADX WARN: Code duplicated, block: B:75:0x016b  */
        /* JADX WARN: Code duplicated, block: B:76:0x016e  */
        /* JADX WARN: Code duplicated, block: B:78:0x0176  */
        /* JADX WARN: Code duplicated, block: B:79:0x0179  */
        /* JADX WARN: Code duplicated, block: B:81:0x0181  */
        /* JADX WARN: Code duplicated, block: B:96:0x0194 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x018e A[SYNTHETIC] */
        public final e b(w wVar) {
            int i;
            int i2;
            int iA;
            String strSubstring;
            int i3;
            String string;
            String str;
            int i4;
            String string2;
            w wVar2 = wVar;
            kotlin.u.d.l.e(wVar2, "headers");
            int size = wVar.size();
            boolean z = true;
            int i5 = 0;
            boolean z2 = true;
            String str2 = null;
            boolean z3 = false;
            boolean z4 = false;
            int iT = -1;
            int iT2 = -1;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            int iT3 = -1;
            int iT4 = -1;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            while (i5 < size) {
                String strB = wVar2.b(i5);
                String strH = wVar2.h(i5);
                if (kotlin.text.p.o(strB, "Cache-Control", z)) {
                    if (str2 == null) {
                        str2 = strH;
                    }
                    i2 = 0;
                    while (i2 < strH.length()) {
                        iA = a(strH, "=,;", i2);
                        if (strH != null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        strSubstring = strH.substring(i2, iA);
                        kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        i3 = size;
                        if (strSubstring != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        string = kotlin.text.q.E0(strSubstring).toString();
                        boolean z11 = z2;
                        if (iA != strH.length()) {
                            str = str2;
                            if (strH.charAt(iA) == ',' && strH.charAt(iA) != ';') {
                                int iA2 = okhttp3.k0.c.A(strH, iA + 1);
                                if (iA2 >= strH.length() || strH.charAt(iA2) != '\"') {
                                    int iA3 = a(strH, ",;", iA2);
                                    if (strH == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                    }
                                    String strSubstring2 = strH.substring(iA2, iA3);
                                    kotlin.u.d.l.d(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    if (strSubstring2 == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                                    }
                                    string2 = kotlin.text.q.E0(strSubstring2).toString();
                                    i4 = iA3;
                                } else {
                                    int i6 = iA2 + 1;
                                    int iQ = kotlin.text.q.Q(strH, '\"', i6, false, 4, null);
                                    if (strH == null) {
                                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                    }
                                    string2 = strH.substring(i6, iQ);
                                    kotlin.u.d.l.d(string2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    i4 = iQ + 1;
                                }
                            }
                            z = true;
                            if (kotlin.text.p.o("no-cache", string, true)) {
                                z3 = true;
                            } else if (kotlin.text.p.o("no-store", string, true)) {
                                z4 = true;
                            } else if (kotlin.text.p.o("max-age", string, true)) {
                                iT = okhttp3.k0.c.T(string2, -1);
                            } else if (kotlin.text.p.o("s-maxage", string, true)) {
                                iT2 = okhttp3.k0.c.T(string2, -1);
                            } else if (kotlin.text.p.o("private", string, true)) {
                                z5 = true;
                            } else if (kotlin.text.p.o("public", string, true)) {
                                z6 = true;
                            } else if (kotlin.text.p.o("must-revalidate", string, true)) {
                                z7 = true;
                            } else if (kotlin.text.p.o("max-stale", string, true)) {
                                iT3 = okhttp3.k0.c.T(string2, Integer.MAX_VALUE);
                            } else if (kotlin.text.p.o("min-fresh", string, true)) {
                                iT4 = okhttp3.k0.c.T(string2, -1);
                            } else if (kotlin.text.p.o("only-if-cached", string, true)) {
                                z8 = true;
                            } else if (kotlin.text.p.o("no-transform", string, true)) {
                                z9 = true;
                            } else if (kotlin.text.p.o("immutable", string, true)) {
                                z10 = true;
                            }
                            i2 = i4;
                            size = i3;
                            z2 = z11;
                            str2 = str;
                        } else {
                            str = str2;
                        }
                        i4 = iA + 1;
                        string2 = null;
                        z = true;
                        if (kotlin.text.p.o("no-cache", string, true)) {
                            z3 = true;
                        } else if (kotlin.text.p.o("no-store", string, true)) {
                            z4 = true;
                        } else if (kotlin.text.p.o("max-age", string, true)) {
                            iT = okhttp3.k0.c.T(string2, -1);
                        } else if (kotlin.text.p.o("s-maxage", string, true)) {
                            iT2 = okhttp3.k0.c.T(string2, -1);
                        } else if (kotlin.text.p.o("private", string, true)) {
                            z5 = true;
                        } else if (kotlin.text.p.o("public", string, true)) {
                            z6 = true;
                        } else if (kotlin.text.p.o("must-revalidate", string, true)) {
                            z7 = true;
                        } else if (kotlin.text.p.o("max-stale", string, true)) {
                            iT3 = okhttp3.k0.c.T(string2, Integer.MAX_VALUE);
                        } else if (kotlin.text.p.o("min-fresh", string, true)) {
                            iT4 = okhttp3.k0.c.T(string2, -1);
                        } else if (kotlin.text.p.o("only-if-cached", string, true)) {
                            z8 = true;
                        } else if (kotlin.text.p.o("no-transform", string, true)) {
                            z9 = true;
                        } else if (kotlin.text.p.o("immutable", string, true)) {
                            z10 = true;
                        }
                        i2 = i4;
                        size = i3;
                        z2 = z11;
                        str2 = str;
                    }
                    i = size;
                    i5++;
                    wVar2 = wVar;
                    size = i;
                } else {
                    if (!kotlin.text.p.o(strB, "Pragma", z)) {
                        i = size;
                    }
                    i5++;
                    wVar2 = wVar;
                    size = i;
                }
                z2 = false;
                i2 = 0;
                while (i2 < strH.length()) {
                    iA = a(strH, "=,;", i2);
                    if (strH != null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    strSubstring = strH.substring(i2, iA);
                    kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    i3 = size;
                    if (strSubstring != null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    string = kotlin.text.q.E0(strSubstring).toString();
                    boolean z12 = z2;
                    if (iA != strH.length()) {
                        str = str2;
                        if (strH.charAt(iA) == ',') {
                        }
                        z = true;
                        if (kotlin.text.p.o("no-cache", string, true)) {
                            z3 = true;
                        } else if (kotlin.text.p.o("no-store", string, true)) {
                            z4 = true;
                        } else if (kotlin.text.p.o("max-age", string, true)) {
                            iT = okhttp3.k0.c.T(string2, -1);
                        } else if (kotlin.text.p.o("s-maxage", string, true)) {
                            iT2 = okhttp3.k0.c.T(string2, -1);
                        } else if (kotlin.text.p.o("private", string, true)) {
                            z5 = true;
                        } else if (kotlin.text.p.o("public", string, true)) {
                            z6 = true;
                        } else if (kotlin.text.p.o("must-revalidate", string, true)) {
                            z7 = true;
                        } else if (kotlin.text.p.o("max-stale", string, true)) {
                            iT3 = okhttp3.k0.c.T(string2, Integer.MAX_VALUE);
                        } else if (kotlin.text.p.o("min-fresh", string, true)) {
                            iT4 = okhttp3.k0.c.T(string2, -1);
                        } else if (kotlin.text.p.o("only-if-cached", string, true)) {
                            z8 = true;
                        } else if (kotlin.text.p.o("no-transform", string, true)) {
                            z9 = true;
                        } else if (kotlin.text.p.o("immutable", string, true)) {
                            z10 = true;
                        }
                        i2 = i4;
                        size = i3;
                        z2 = z12;
                        str2 = str;
                    } else {
                        str = str2;
                    }
                    i4 = iA + 1;
                    string2 = null;
                    z = true;
                    if (kotlin.text.p.o("no-cache", string, true)) {
                        z3 = true;
                    } else if (kotlin.text.p.o("no-store", string, true)) {
                        z4 = true;
                    } else if (kotlin.text.p.o("max-age", string, true)) {
                        iT = okhttp3.k0.c.T(string2, -1);
                    } else if (kotlin.text.p.o("s-maxage", string, true)) {
                        iT2 = okhttp3.k0.c.T(string2, -1);
                    } else if (kotlin.text.p.o("private", string, true)) {
                        z5 = true;
                    } else if (kotlin.text.p.o("public", string, true)) {
                        z6 = true;
                    } else if (kotlin.text.p.o("must-revalidate", string, true)) {
                        z7 = true;
                    } else if (kotlin.text.p.o("max-stale", string, true)) {
                        iT3 = okhttp3.k0.c.T(string2, Integer.MAX_VALUE);
                    } else if (kotlin.text.p.o("min-fresh", string, true)) {
                        iT4 = okhttp3.k0.c.T(string2, -1);
                    } else if (kotlin.text.p.o("only-if-cached", string, true)) {
                        z8 = true;
                    } else if (kotlin.text.p.o("no-transform", string, true)) {
                        z9 = true;
                    } else if (kotlin.text.p.o("immutable", string, true)) {
                        z10 = true;
                    }
                    i2 = i4;
                    size = i3;
                    z2 = z12;
                    str2 = str;
                }
                i = size;
                i5++;
                wVar2 = wVar;
                size = i;
            }
            return new e(z3, z4, iT, iT2, z5, z6, z7, iT3, iT4, z8, z9, z10, !z2 ? null : str2, null);
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    static {
        a aVar = new a();
        aVar.d();
        aVar.a();
        a aVar2 = new a();
        aVar2.f();
        aVar2.c(Integer.MAX_VALUE, TimeUnit.SECONDS);
        aVar2.a();
    }

    private e(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.a = z;
        this.f6587b = z2;
        this.c = i;
        this.d = i2;
        this.f6588e = z3;
        this.f = z4;
        this.g = z5;
        this.h = i3;
        this.i = i4;
        this.j = z6;
        this.k = z7;
        this.l = z8;
        this.m = str;
    }

    public final boolean a() {
        return this.f6588e;
    }

    public final boolean b() {
        return this.f;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.h;
    }

    public final int e() {
        return this.i;
    }

    public final boolean f() {
        return this.g;
    }

    public final boolean g() {
        return this.a;
    }

    public final boolean h() {
        return this.f6587b;
    }

    public final boolean i() {
        return this.j;
    }

    public String toString() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.a) {
            sb.append("no-cache, ");
        }
        if (this.f6587b) {
            sb.append("no-store, ");
        }
        if (this.c != -1) {
            sb.append("max-age=");
            sb.append(this.c);
            sb.append(", ");
        }
        if (this.d != -1) {
            sb.append("s-maxage=");
            sb.append(this.d);
            sb.append(", ");
        }
        if (this.f6588e) {
            sb.append("private, ");
        }
        if (this.f) {
            sb.append("public, ");
        }
        if (this.g) {
            sb.append("must-revalidate, ");
        }
        if (this.h != -1) {
            sb.append("max-stale=");
            sb.append(this.h);
            sb.append(", ");
        }
        if (this.i != -1) {
            sb.append("min-fresh=");
            sb.append(this.i);
            sb.append(", ");
        }
        if (this.j) {
            sb.append("only-if-cached, ");
        }
        if (this.k) {
            sb.append("no-transform, ");
        }
        if (this.l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        kotlin.u.d.l.d(string, "StringBuilder().apply(builderAction).toString()");
        this.m = string;
        return string;
    }

    public /* synthetic */ e(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str, kotlin.u.d.g gVar) {
        this(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z7, z8, str);
    }
}
