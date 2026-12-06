package okhttp3;

import in.juspay.hypersdk.core.PaymentConstants;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: HttpUrl.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class x {
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6767b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6768e;
    private final int f;
    private final List<String> g;
    private final String h;
    private final String i;
    public static final b k = new b(null);
    private static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: compiled from: HttpUrl.kt */
    public static final class a {
        public static final C0415a i = new C0415a(null);
        private String a;
        private String d;
        private final List<String> f;
        private List<String> g;
        private String h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6769b = "";
        private String c = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6770e = -1;

        /* JADX INFO: renamed from: okhttp3.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpUrl.kt */
        public static final class C0415a {
            private C0415a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int e(String str, int i, int i2) {
                try {
                    int i3 = Integer.parseInt(b.b(x.k, str, i, i2, "", false, false, false, false, null, 248, null));
                    if (1 <= i3 && 65535 >= i3) {
                        return i3;
                    }
                    return -1;
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int f(String str, int i, int i2) {
                while (i < i2) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == ':') {
                        return i;
                    }
                    if (cCharAt == '[') {
                        do {
                            i++;
                            if (i >= i2) {
                                break;
                            }
                        } while (str.charAt(i) != ']');
                    }
                    i++;
                }
                return i2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int g(String str, int i, int i2) {
                if (i2 - i < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i);
                if ((kotlin.u.d.l.g(cCharAt, 97) < 0 || kotlin.u.d.l.g(cCharAt, 122) > 0) && (kotlin.u.d.l.g(cCharAt, 65) < 0 || kotlin.u.d.l.g(cCharAt, 90) > 0)) {
                    return -1;
                }
                while (true) {
                    i++;
                    if (i >= i2) {
                        return -1;
                    }
                    char cCharAt2 = str.charAt(i);
                    if ('a' > cCharAt2 || 'z' < cCharAt2) {
                        if ('A' > cCharAt2 || 'Z' < cCharAt2) {
                            if ('0' > cCharAt2 || '9' < cCharAt2) {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                    return -1;
                                }
                            }
                        }
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int h(String str, int i, int i2) {
                int i3 = 0;
                while (i < i2) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i3++;
                    i++;
                }
                return i3;
            }

            public /* synthetic */ C0415a(kotlin.u.d.g gVar) {
                this();
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add("");
        }

        private final int b() {
            int i2 = this.f6770e;
            if (i2 != -1) {
                return i2;
            }
            b bVar = x.k;
            String str = this.a;
            kotlin.u.d.l.c(str);
            return bVar.c(str);
        }

        private final boolean g(String str) {
            return kotlin.u.d.l.a(str, ".") || kotlin.text.p.o(str, "%2e", true);
        }

        private final boolean h(String str) {
            return kotlin.u.d.l.a(str, "..") || kotlin.text.p.o(str, "%2e.", true) || kotlin.text.p.o(str, ".%2e", true) || kotlin.text.p.o(str, "%2e%2e", true);
        }

        private final void k() {
            List<String> list = this.f;
            if (!(list.remove(list.size() - 1).length() == 0) || !(!this.f.isEmpty())) {
                this.f.add("");
            } else {
                List<String> list2 = this.f;
                list2.set(list2.size() - 1, "");
            }
        }

        private final void m(String str, int i2, int i3, boolean z, boolean z2) {
            String strB = b.b(x.k, str, i2, i3, " \"<>^`{}|/\\?#", z2, false, false, false, null, 240, null);
            if (g(strB)) {
                return;
            }
            if (h(strB)) {
                k();
                return;
            }
            List<String> list = this.f;
            if (list.get(list.size() - 1).length() == 0) {
                List<String> list2 = this.f;
                list2.set(list2.size() - 1, strB);
            } else {
                this.f.add(strB);
            }
            if (z) {
                this.f.add("");
            }
        }

        private final void p(String str, int i2, int i3) {
            if (i2 == i3) {
                return;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f.clear();
                this.f.add("");
                i2++;
            } else {
                List<String> list = this.f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i4 = i2;
                if (i4 >= i3) {
                    return;
                }
                i2 = okhttp3.k0.c.n(str, "/\\", i4, i3);
                boolean z = i2 < i3;
                m(str, i4, i2, z, true);
                if (z) {
                    i2++;
                }
            }
        }

        public final x a() {
            ArrayList arrayList;
            String str = this.a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            String strH = b.h(x.k, this.f6769b, 0, 0, false, 7, null);
            String strH2 = b.h(x.k, this.c, 0, 0, false, 7, null);
            String str2 = this.d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iB = b();
            List<String> list = this.f;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.p.r(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.h(x.k, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.g;
            if (list2 != null) {
                ArrayList arrayList3 = new ArrayList(kotlin.collections.p.r(list2, 10));
                for (String str3 : list2) {
                    arrayList3.add(str3 != null ? b.h(x.k, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.h;
            return new x(str, strH, strH2, str2, iB, arrayList2, arrayList, str4 != null ? b.h(x.k, str4, 0, 0, false, 7, null) : null, toString());
        }

        public final a c(String str) {
            String strB;
            this.g = (str == null || (strB = b.b(x.k, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null)) == null) ? null : x.k.j(strB);
            return this;
        }

        public final a d(String str) {
            this.h = str != null ? b.b(x.k, str, 0, 0, "", false, false, false, true, null, 187, null) : null;
            return this;
        }

        public final List<String> e() {
            return this.f;
        }

        public final a f(String str) {
            kotlin.u.d.l.e(str, "host");
            String strE = okhttp3.k0.a.e(b.h(x.k, str, 0, 0, false, 7, null));
            if (strE != null) {
                this.d = strE;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        public final a i(x xVar, String str) {
            int iN;
            int i2;
            int i3;
            String str2;
            int i4;
            boolean z;
            boolean z2;
            kotlin.u.d.l.e(str, "input");
            int iX = okhttp3.k0.c.x(str, 0, 0, 3, null);
            int iZ = okhttp3.k0.c.z(str, iX, 0, 2, null);
            int iG = i.g(str, iX, iZ);
            String str3 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
            byte b2 = -1;
            if (iG != -1) {
                if (kotlin.text.p.y(str, "https:", iX, true)) {
                    this.a = "https";
                    iX += 6;
                } else {
                    if (!kotlin.text.p.y(str, "http:", iX, true)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = str.substring(0, iG);
                        kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append("'");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.a = "http";
                    iX += 5;
                }
            } else {
                if (xVar == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.a = xVar.q();
            }
            int iH = i.h(str, iX, iZ);
            byte b3 = 63;
            byte b4 = 35;
            if (iH >= 2 || xVar == null || (!kotlin.u.d.l.a(xVar.q(), this.a))) {
                int i5 = iX + iH;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    iN = okhttp3.k0.c.n(str, "@/\\?#", i5, iZ);
                    byte bCharAt = iN != iZ ? str.charAt(iN) : (byte) -1;
                    if (bCharAt == b2 || bCharAt == b4 || bCharAt == 47 || bCharAt == 92 || bCharAt == b3) {
                        break;
                    }
                    if (bCharAt != 64) {
                        str2 = str3;
                        iZ = iZ;
                    } else {
                        if (z3) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.c);
                            sb2.append("%40");
                            str2 = str3;
                            i4 = iN;
                            sb2.append(b.b(x.k, str, i5, iN, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.c = sb2.toString();
                            z = z4;
                        } else {
                            int iM = okhttp3.k0.c.m(str, ':', i5, iN);
                            String str4 = str3;
                            String strB = b.b(x.k, str, i5, iM, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z4) {
                                strB = this.f6769b + "%40" + strB;
                            }
                            this.f6769b = strB;
                            if (iM != iN) {
                                this.c = b.b(x.k, str, iM + 1, iN, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z2 = true;
                            } else {
                                z2 = z3;
                            }
                            z3 = z2;
                            str2 = str4;
                            z = true;
                            i4 = iN;
                        }
                        i5 = i4 + 1;
                        z4 = z;
                    }
                    iZ = iZ;
                    str3 = str2;
                    b4 = 35;
                    b3 = 63;
                    b2 = -1;
                }
                String str5 = str3;
                i2 = iZ;
                int iF = i.f(str, i5, iN);
                int i6 = iF + 1;
                if (i6 < iN) {
                    i3 = i5;
                    this.d = okhttp3.k0.a.e(b.h(x.k, str, i5, iF, false, 4, null));
                    int iE = i.e(str, i6, iN);
                    this.f6770e = iE;
                    if (!(iE != -1)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String strSubstring2 = str.substring(i6, iN);
                        kotlin.u.d.l.d(strSubstring2, str5);
                        sb3.append(strSubstring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                } else {
                    i3 = i5;
                    this.d = okhttp3.k0.a.e(b.h(x.k, str, i3, iF, false, 4, null));
                    b bVar = x.k;
                    String str6 = this.a;
                    kotlin.u.d.l.c(str6);
                    this.f6770e = bVar.c(str6);
                }
                if (!(this.d != null)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String strSubstring3 = str.substring(i3, iF);
                    kotlin.u.d.l.d(strSubstring3, str5);
                    sb4.append(strSubstring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                iX = iN;
            } else {
                this.f6769b = xVar.g();
                this.c = xVar.c();
                this.d = xVar.h();
                this.f6770e = xVar.m();
                this.f.clear();
                this.f.addAll(xVar.e());
                if (iX == iZ || str.charAt(iX) == '#') {
                    c(xVar.f());
                }
                i2 = iZ;
            }
            int i7 = i2;
            int iN2 = okhttp3.k0.c.n(str, "?#", iX, i7);
            p(str, iX, iN2);
            if (iN2 < i7 && str.charAt(iN2) == '?') {
                int iM2 = okhttp3.k0.c.m(str, '#', iN2, i7);
                b bVar2 = x.k;
                this.g = bVar2.j(b.b(bVar2, str, iN2 + 1, iM2, " \"'<>#", true, false, true, false, null, 208, null));
                iN2 = iM2;
            }
            if (iN2 < i7 && str.charAt(iN2) == '#') {
                this.h = b.b(x.k, str, iN2 + 1, i7, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a j(String str) {
            kotlin.u.d.l.e(str, "password");
            this.c = b.b(x.k, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        public final a l(int i2) {
            if (1 <= i2 && 65535 >= i2) {
                this.f6770e = i2;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i2).toString());
        }

        public final a n(String str) {
            String strB;
            this.g = (str == null || (strB = b.b(x.k, str, 0, 0, " \"'<>#", false, false, true, false, null, 219, null)) == null) ? null : x.k.j(strB);
            return this;
        }

        public final a o() {
            String str = this.d;
            this.d = str != null ? new kotlin.text.f("[\"<>^`{|}]").b(str, "") : null;
            int size = this.f.size();
            for (int i2 = 0; i2 < size; i2++) {
                List<String> list = this.f;
                list.set(i2, b.b(x.k, list.get(i2), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List<String> list2 = this.g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    String str2 = list2.get(i3);
                    list2.set(i3, str2 != null ? b.b(x.k, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = this.h;
            this.h = str3 != null ? b.b(x.k, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return this;
        }

        public final a q(String str) {
            kotlin.u.d.l.e(str, "scheme");
            if (kotlin.text.p.o(str, "http", true)) {
                this.a = "http";
            } else {
                if (!kotlin.text.p.o(str, "https", true)) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                this.a = "https";
            }
            return this;
        }

        public final void r(String str) {
            this.h = str;
        }

        public final void s(String str) {
            kotlin.u.d.l.e(str, "<set-?>");
            this.c = str;
        }

        public final void t(String str) {
            kotlin.u.d.l.e(str, "<set-?>");
            this.f6769b = str;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0035  */
        /* JADX WARN: Code duplicated, block: B:20:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x0046  */
        /* JADX WARN: Code duplicated, block: B:38:0x0093  */
        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (this.f6769b.length() > 0) {
                sb.append(this.f6769b);
                if (this.c.length() > 0) {
                    sb.append(':');
                    sb.append(this.c);
                }
                sb.append('@');
            } else {
                if (this.c.length() > 0) {
                    sb.append(this.f6769b);
                    if (this.c.length() > 0) {
                        sb.append(':');
                        sb.append(this.c);
                    }
                    sb.append('@');
                }
            }
            String str2 = this.d;
            if (str2 != null) {
                kotlin.u.d.l.c(str2);
                if (kotlin.text.q.F(str2, ':', false, 2, null)) {
                    sb.append('[');
                    sb.append(this.d);
                    sb.append(']');
                } else {
                    sb.append(this.d);
                }
            }
            if (this.f6770e != -1 || this.a != null) {
                int iB = b();
                String str3 = this.a;
                if (str3 != null) {
                    b bVar = x.k;
                    kotlin.u.d.l.c(str3);
                    if (iB != bVar.c(str3)) {
                        sb.append(':');
                        sb.append(iB);
                    }
                } else {
                    sb.append(':');
                    sb.append(iB);
                }
            }
            x.k.i(this.f, sb);
            if (this.g != null) {
                sb.append('?');
                b bVar2 = x.k;
                List<String> list = this.g;
                kotlin.u.d.l.c(list);
                bVar2.k(list, sb);
            }
            if (this.h != null) {
                sb.append('#');
                sb.append(this.h);
            }
            String string = sb.toString();
            kotlin.u.d.l.d(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }

        public final void u(String str) {
            this.d = str;
        }

        public final void v(int i2) {
            this.f6770e = i2;
        }

        public final void w(String str) {
            this.a = str;
        }

        public final a x(String str) {
            kotlin.u.d.l.e(str, "username");
            this.f6769b = b.b(x.k, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }
    }

    /* JADX INFO: compiled from: HttpUrl.kt */
    public static final class b {
        private b() {
        }

        public static /* synthetic */ String b(b bVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
            return bVar.a(str, (i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? str.length() : i2, str2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? false : z4, (i3 & 128) != 0 ? null : charset);
        }

        private final boolean e(String str, int i, int i2) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && okhttp3.k0.c.E(str.charAt(i + 1)) != -1 && okhttp3.k0.c.E(str.charAt(i3)) != -1;
        }

        public static /* synthetic */ String h(b bVar, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            return bVar.g(str, i, i2, z);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0065  */
        /* JADX WARN: Code duplicated, block: B:41:0x006a  */
        /* JADX WARN: Code duplicated, block: B:44:0x0071  */
        /* JADX WARN: Code duplicated, block: B:50:0x008a  */
        /* JADX WARN: Code duplicated, block: B:53:0x0093 A[LOOP:1: B:51:0x008d->B:53:0x0093, LOOP_END] */
        private final void l(f2.f fVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            int iCharCount = i;
            f2.f fVar2 = null;
            while (iCharCount < i2) {
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z3) {
                        fVar.X0(z ? "+" : "%2B");
                    } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || kotlin.text.q.F(str2, (char) iCodePointAt, false, 2, null))) {
                        if (fVar2 == null) {
                            fVar2 = new f2.f();
                        }
                        if (charset != null || kotlin.u.d.l.a(charset, StandardCharsets.UTF_8)) {
                            fVar2.Z0(iCodePointAt);
                        } else {
                            fVar2.W0(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!fVar2.I()) {
                            int i3 = fVar2.readByte() & 255;
                            fVar.Q0(37);
                            fVar.Q0(x.j[(i3 >> 4) & 15]);
                            fVar.Q0(x.j[i3 & 15]);
                        }
                    } else {
                        if (iCodePointAt == 37) {
                            if (z) {
                                if (z2) {
                                    if (!e(str, iCharCount, i2)) {
                                    }
                                }
                            }
                            if (fVar2 == null) {
                                fVar2 = new f2.f();
                            }
                            if (charset != null) {
                                fVar2.Z0(iCodePointAt);
                            } else {
                                fVar2.Z0(iCodePointAt);
                            }
                            while (!fVar2.I()) {
                                int i4 = fVar2.readByte() & 255;
                                fVar.Q0(37);
                                fVar.Q0(x.j[(i4 >> 4) & 15]);
                                fVar.Q0(x.j[i4 & 15]);
                            }
                        }
                        fVar.Z0(iCodePointAt);
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        private final void m(f2.f fVar, String str, int i, int i2, boolean z) {
            int i3;
            while (i < i2) {
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                int iCodePointAt = str.codePointAt(i);
                if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                    int iE = okhttp3.k0.c.E(str.charAt(i + 1));
                    int iE2 = okhttp3.k0.c.E(str.charAt(i3));
                    if (iE == -1 || iE2 == -1) {
                        fVar.Z0(iCodePointAt);
                        i += Character.charCount(iCodePointAt);
                    } else {
                        fVar.Q0((iE << 4) + iE2);
                        i = Character.charCount(iCodePointAt) + i3;
                    }
                } else if (iCodePointAt == 43 && z) {
                    fVar.Q0(32);
                    i++;
                } else {
                    fVar.Z0(iCodePointAt);
                    i += Character.charCount(iCodePointAt);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:20:0x003e  */
        public final String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            kotlin.u.d.l.e(str, "$this$canonicalize");
            kotlin.u.d.l.e(str2, "encodeSet");
            int iCharCount = i;
            while (true) {
                if (iCharCount >= i2) {
                    String strSubstring = str.substring(i, i2);
                    kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    return strSubstring;
                }
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || kotlin.text.q.F(str2, (char) iCodePointAt, false, 2, null))) {
                    break;
                }
                if (iCodePointAt == 37) {
                    if (!z) {
                        break;
                    }
                    if (z2) {
                        if (e(str, iCharCount, i2)) {
                        }
                    }
                    if (iCodePointAt == 43) {
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                } else if (iCodePointAt == 43 || !z3) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
                f2.f fVar = new f2.f();
                fVar.Y0(str, i, iCharCount);
                l(fVar, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return fVar.z0();
            }
            f2.f fVar2 = new f2.f();
            fVar2.Y0(str, i, iCharCount);
            l(fVar2, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
            return fVar2.z0();
        }

        public final int c(String str) {
            kotlin.u.d.l.e(str, "scheme");
            int iHashCode = str.hashCode();
            if (iHashCode != 3213448) {
                if (iHashCode == 99617003 && str.equals("https")) {
                    return 443;
                }
            } else if (str.equals("http")) {
                return 80;
            }
            return -1;
        }

        public final x d(String str) {
            kotlin.u.d.l.e(str, "$this$toHttpUrl");
            a aVar = new a();
            aVar.i(null, str);
            return aVar.a();
        }

        public final x f(String str) {
            kotlin.u.d.l.e(str, "$this$toHttpUrlOrNull");
            try {
                return d(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final String g(String str, int i, int i2, boolean z) {
            kotlin.u.d.l.e(str, "$this$percentDecode");
            for (int i3 = i; i3 < i2; i3++) {
                char cCharAt = str.charAt(i3);
                if (cCharAt == '%' || (cCharAt == '+' && z)) {
                    f2.f fVar = new f2.f();
                    fVar.Y0(str, i, i3);
                    m(fVar, str, i3, i2, z);
                    return fVar.z0();
                }
            }
            String strSubstring = str.substring(i, i2);
            kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final void i(List<String> list, StringBuilder sb) {
            kotlin.u.d.l.e(list, "$this$toPathString");
            kotlin.u.d.l.e(sb, "out");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append(list.get(i));
            }
        }

        public final List<String> j(String str) {
            kotlin.u.d.l.e(str, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int iQ = kotlin.text.q.Q(str, '&', i, false, 4, null);
                if (iQ == -1) {
                    iQ = str.length();
                }
                int i2 = iQ;
                int iQ2 = kotlin.text.q.Q(str, '=', i, false, 4, null);
                if (iQ2 == -1 || iQ2 > i2) {
                    String strSubstring = str.substring(i, i2);
                    kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i, iQ2);
                    kotlin.u.d.l.d(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iQ2 + 1, i2);
                    kotlin.u.d.l.d(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i = i2 + 1;
            }
            return arrayList;
        }

        public final void k(List<String> list, StringBuilder sb) {
            kotlin.u.d.l.e(list, "$this$toQueryString");
            kotlin.u.d.l.e(sb, "out");
            kotlin.x.d dVarH = kotlin.x.i.h(kotlin.x.i.i(0, list.size()), 2);
            int iA = dVarH.a();
            int iB = dVarH.b();
            int iD = dVarH.d();
            if (iD >= 0) {
                if (iA > iB) {
                    return;
                }
            } else if (iA < iB) {
                return;
            }
            while (true) {
                String str = list.get(iA);
                String str2 = list.get(iA + 1);
                if (iA > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (iA == iB) {
                    return;
                } else {
                    iA += iD;
                }
            }
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    public x(String str, String str2, String str3, String str4, int i, List<String> list, List<String> list2, String str5, String str6) {
        kotlin.u.d.l.e(str, "scheme");
        kotlin.u.d.l.e(str2, "username");
        kotlin.u.d.l.e(str3, "password");
        kotlin.u.d.l.e(str4, "host");
        kotlin.u.d.l.e(list, "pathSegments");
        kotlin.u.d.l.e(str6, PaymentConstants.URL);
        this.f6767b = str;
        this.c = str2;
        this.d = str3;
        this.f6768e = str4;
        this.f = i;
        this.g = list2;
        this.h = str5;
        this.i = str6;
        this.a = kotlin.u.d.l.a(str, "https");
    }

    public static final x l(String str) {
        return k.f(str);
    }

    public final String b() {
        if (this.h == null) {
            return null;
        }
        int iQ = kotlin.text.q.Q(this.i, '#', 0, false, 6, null) + 1;
        String str = this.i;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(iQ);
        kotlin.u.d.l.d(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final String c() {
        if (this.d.length() == 0) {
            return "";
        }
        int iQ = kotlin.text.q.Q(this.i, ':', this.f6767b.length() + 3, false, 4, null) + 1;
        int iQ2 = kotlin.text.q.Q(this.i, '@', 0, false, 6, null);
        String str = this.i;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(iQ, iQ2);
        kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String d() {
        int iQ = kotlin.text.q.Q(this.i, '/', this.f6767b.length() + 3, false, 4, null);
        String str = this.i;
        int iN = okhttp3.k0.c.n(str, "?#", iQ, str.length());
        String str2 = this.i;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str2.substring(iQ, iN);
        kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final List<String> e() {
        int iQ = kotlin.text.q.Q(this.i, '/', this.f6767b.length() + 3, false, 4, null);
        String str = this.i;
        int iN = okhttp3.k0.c.n(str, "?#", iQ, str.length());
        ArrayList arrayList = new ArrayList();
        while (iQ < iN) {
            int i = iQ + 1;
            int iM = okhttp3.k0.c.m(this.i, '/', i, iN);
            String str2 = this.i;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = str2.substring(i, iM);
            kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iQ = iM;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof x) && kotlin.u.d.l.a(((x) obj).i, this.i);
    }

    public final String f() {
        if (this.g == null) {
            return null;
        }
        int iQ = kotlin.text.q.Q(this.i, '?', 0, false, 6, null) + 1;
        String str = this.i;
        int iM = okhttp3.k0.c.m(str, '#', iQ, str.length());
        String str2 = this.i;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str2.substring(iQ, iM);
        kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String g() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.f6767b.length() + 3;
        String str = this.i;
        int iN = okhttp3.k0.c.n(str, ":@", length, str.length());
        String str2 = this.i;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str2.substring(length, iN);
        kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String h() {
        return this.f6768e;
    }

    public int hashCode() {
        return this.i.hashCode();
    }

    public final boolean i() {
        return this.a;
    }

    public final a j() {
        a aVar = new a();
        aVar.w(this.f6767b);
        aVar.t(g());
        aVar.s(c());
        aVar.u(this.f6768e);
        aVar.v(this.f != k.c(this.f6767b) ? this.f : -1);
        aVar.e().clear();
        aVar.e().addAll(e());
        aVar.c(f());
        aVar.r(b());
        return aVar;
    }

    public final a k(String str) {
        kotlin.u.d.l.e(str, "link");
        try {
            a aVar = new a();
            aVar.i(this, str);
            return aVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final int m() {
        return this.f;
    }

    public final String n() {
        if (this.g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        k.k(this.g, sb);
        return sb.toString();
    }

    public final String o() {
        a aVarK = k("/...");
        kotlin.u.d.l.c(aVarK);
        aVarK.x("");
        aVarK.j("");
        return aVarK.a().toString();
    }

    public final x p(String str) {
        kotlin.u.d.l.e(str, "link");
        a aVarK = k(str);
        if (aVarK != null) {
            return aVarK.a();
        }
        return null;
    }

    public final String q() {
        return this.f6767b;
    }

    public final URI r() {
        a aVarJ = j();
        aVarJ.o();
        String string = aVarJ.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e2) {
            try {
                URI uriCreate = URI.create(new kotlin.text.f("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").b(string, ""));
                kotlin.u.d.l.d(uriCreate, "try {\n        val stripp…e) // Unexpected!\n      }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final URL s() {
        try {
            return new URL(this.i);
        } catch (MalformedURLException e2) {
            throw new RuntimeException(e2);
        }
    }

    public String toString() {
        return this.i;
    }
}
