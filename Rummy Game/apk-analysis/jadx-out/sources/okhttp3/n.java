package okhttp3;

import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: Cookie.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class n {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6758b;
    private final long c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6759e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    public static final b n = new b(null);
    private static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: compiled from: Cookie.kt */
    public static final class a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6760b;
        private String d;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private long c = 253402300799999L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f6761e = "/";

        private final a c(String str, boolean z) {
            String strE = okhttp3.k0.a.e(str);
            if (strE != null) {
                this.d = strE;
                this.i = z;
                return this;
            }
            throw new IllegalArgumentException("unexpected domain: " + str);
        }

        public final n a() {
            String str = this.a;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.f6760b;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j = this.c;
            String str3 = this.d;
            if (str3 != null) {
                return new n(str, str2, j, str3, this.f6761e, this.f, this.g, this.h, this.i, null);
            }
            throw new NullPointerException("builder.domain == null");
        }

        public final a b(String str) {
            kotlin.u.d.l.e(str, "domain");
            c(str, false);
            return this;
        }

        public final a d(String str) {
            kotlin.u.d.l.e(str, "name");
            if (!kotlin.u.d.l.a(kotlin.text.q.E0(str).toString(), str)) {
                throw new IllegalArgumentException("name is not trimmed".toString());
            }
            this.a = str;
            return this;
        }

        public final a e(String str) {
            kotlin.u.d.l.e(str, "value");
            if (!kotlin.u.d.l.a(kotlin.text.q.E0(str).toString(), str)) {
                throw new IllegalArgumentException("value is not trimmed".toString());
            }
            this.f6760b = str;
            return this;
        }
    }

    /* JADX INFO: compiled from: Cookie.kt */
    public static final class b {
        private b() {
        }

        private final int a(String str, int i, int i2, boolean z) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && '9' >= cCharAt) || (('a' <= cCharAt && 'z' >= cCharAt) || (('A' <= cCharAt && 'Z' >= cCharAt) || cCharAt == ':'))) == (!z)) {
                    return i;
                }
                i++;
            }
            return i2;
        }

        private final boolean b(String str, String str2) {
            if (kotlin.u.d.l.a(str, str2)) {
                return true;
            }
            return kotlin.text.p.n(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !okhttp3.k0.c.f(str);
        }

        private final String f(String str) {
            if (!(!kotlin.text.p.n(str, ".", false, 2, null))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String strE = okhttp3.k0.a.e(kotlin.text.q.f0(str, "."));
            if (strE != null) {
                return strE;
            }
            throw new IllegalArgumentException();
        }

        private final long g(String str, int i, int i2) {
            int iA = a(str, i, i2, false);
            Matcher matcher = n.m.matcher(str);
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int iR = -1;
            int i6 = -1;
            int i7 = -1;
            while (iA < i2) {
                int iA2 = a(str, iA + 1, i2, true);
                matcher.region(iA, iA2);
                if (i4 == -1 && matcher.usePattern(n.m).matches()) {
                    String strGroup = matcher.group(1);
                    kotlin.u.d.l.d(strGroup, "matcher.group(1)");
                    i4 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    kotlin.u.d.l.d(strGroup2, "matcher.group(2)");
                    i6 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    kotlin.u.d.l.d(strGroup3, "matcher.group(3)");
                    i7 = Integer.parseInt(strGroup3);
                } else if (i5 == -1 && matcher.usePattern(n.l).matches()) {
                    String strGroup4 = matcher.group(1);
                    kotlin.u.d.l.d(strGroup4, "matcher.group(1)");
                    i5 = Integer.parseInt(strGroup4);
                } else if (iR == -1 && matcher.usePattern(n.k).matches()) {
                    String strGroup5 = matcher.group(1);
                    kotlin.u.d.l.d(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    kotlin.u.d.l.d(locale, "Locale.US");
                    if (strGroup5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase = strGroup5.toLowerCase(locale);
                    kotlin.u.d.l.d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String strPattern = n.k.pattern();
                    kotlin.u.d.l.d(strPattern, "MONTH_PATTERN.pattern()");
                    iR = kotlin.text.q.R(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i3 == -1 && matcher.usePattern(n.j).matches()) {
                    String strGroup6 = matcher.group(1);
                    kotlin.u.d.l.d(strGroup6, "matcher.group(1)");
                    i3 = Integer.parseInt(strGroup6);
                }
                iA = a(str, iA2 + 1, i2, false);
            }
            if (70 <= i3 && 99 >= i3) {
                i3 += 1900;
            }
            if (i3 >= 0 && 69 >= i3) {
                i3 += Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            if (!(i3 >= 1601)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(iR != -1)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(1 <= i5 && 31 >= i5)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i4 >= 0 && 23 >= i4)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i6 >= 0 && 59 >= i6)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i7 >= 0 && 59 >= i7)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(okhttp3.k0.c.f6678e);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i3);
            gregorianCalendar.set(2, iR - 1);
            gregorianCalendar.set(5, i5);
            gregorianCalendar.set(11, i4);
            gregorianCalendar.set(12, i6);
            gregorianCalendar.set(13, i7);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long h(String str) {
            try {
                long j = Long.parseLong(str);
                if (j <= 0) {
                    return Long.MIN_VALUE;
                }
                return j;
            } catch (NumberFormatException e2) {
                if (new kotlin.text.f("-?\\d+").a(str)) {
                    return kotlin.text.p.B(str, Constants.ACCEPT_TIME_SEPARATOR_SERVER, false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e2;
            }
        }

        public final n c(x xVar, String str) {
            kotlin.u.d.l.e(xVar, PaymentConstants.URL);
            kotlin.u.d.l.e(str, "setCookie");
            return d(System.currentTimeMillis(), xVar, str);
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00dc A[PHI: r1
  0x00dc: PHI (r1v24 long) = (r1v8 long), (r1v11 long) binds: [B:45:0x00da, B:56:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
        public final n d(long j, x xVar, String str) {
            long j2;
            long j3;
            n nVar;
            String str2;
            String str3;
            kotlin.u.d.l.e(xVar, PaymentConstants.URL);
            kotlin.u.d.l.e(str, "setCookie");
            int iO = okhttp3.k0.c.o(str, ';', 0, 0, 6, null);
            int iO2 = okhttp3.k0.c.o(str, '=', 0, iO, 2, null);
            if (iO2 == iO) {
                return null;
            }
            String strV = okhttp3.k0.c.V(str, 0, iO2, 1, null);
            if ((strV.length() == 0) || okhttp3.k0.c.v(strV) != -1) {
                return null;
            }
            String strU = okhttp3.k0.c.U(str, iO2 + 1, iO);
            if (okhttp3.k0.c.v(strU) != -1) {
                return null;
            }
            int i = iO + 1;
            int length = str.length();
            String strF = null;
            String str4 = null;
            long jH = -1;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = true;
            long jG = 253402300799999L;
            while (i < length) {
                int iM = okhttp3.k0.c.m(str, ';', i, length);
                int iM2 = okhttp3.k0.c.m(str, '=', i, iM);
                String strU2 = okhttp3.k0.c.U(str, i, iM2);
                String strU3 = iM2 < iM ? okhttp3.k0.c.U(str, iM2 + 1, iM) : "";
                if (kotlin.text.p.o(strU2, "expires", true)) {
                    try {
                        jG = g(strU3, 0, strU3.length());
                        z3 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (kotlin.text.p.o(strU2, "max-age", true)) {
                    jH = h(strU3);
                    z3 = true;
                } else if (kotlin.text.p.o(strU2, "domain", true)) {
                    strF = f(strU3);
                    z4 = false;
                } else if (kotlin.text.p.o(strU2, "path", true)) {
                    str4 = strU3;
                } else if (kotlin.text.p.o(strU2, "secure", true)) {
                    z = true;
                } else if (kotlin.text.p.o(strU2, "httponly", true)) {
                    z2 = true;
                }
                i = iM + 1;
            }
            long j4 = Long.MIN_VALUE;
            if (jH == Long.MIN_VALUE) {
                j2 = j4;
            } else if (jH != -1) {
                j4 = j + (jH <= 9223372036854775L ? jH * ((long) RNCWebViewManager.COMMAND_CLEAR_FORM_DATA) : Long.MAX_VALUE);
                if (j4 >= j) {
                    j3 = 253402300799999L;
                    if (j4 <= 253402300799999L) {
                        j2 = j4;
                    }
                } else {
                    j3 = 253402300799999L;
                }
                j2 = j3;
            } else {
                j2 = jG;
            }
            String strH = xVar.h();
            if (strF == null) {
                str2 = strH;
                nVar = null;
            } else {
                if (!b(strH, strF)) {
                    return null;
                }
                nVar = null;
                str2 = strF;
            }
            if (strH.length() != str2.length() && PublicSuffixDatabase.h.c().c(str2) == null) {
                return nVar;
            }
            String strSubstring = "/";
            String str5 = str4;
            if (str5 == null || !kotlin.text.p.B(str5, "/", false, 2, nVar)) {
                String strD = xVar.d();
                int iV = kotlin.text.q.V(strD, '/', 0, false, 6, null);
                if (iV != 0) {
                    if (strD == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    strSubstring = strD.substring(0, iV);
                    kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                str3 = strSubstring;
            } else {
                str3 = str5;
            }
            return new n(strV, strU, j2, str2, str3, z, z2, z3, z4, null);
        }

        public final List<n> e(x xVar, w wVar) {
            kotlin.u.d.l.e(xVar, PaymentConstants.URL);
            kotlin.u.d.l.e(wVar, "headers");
            List<String> listI = wVar.i("Set-Cookie");
            int size = listI.size();
            ArrayList arrayList = null;
            for (int i = 0; i < size; i++) {
                n nVarC = c(xVar, listI.get(i));
                if (nVarC != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(nVarC);
                }
            }
            if (arrayList == null) {
                return kotlin.collections.o.i();
            }
            List<n> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.u.d.l.d(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
            return listUnmodifiableList;
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    private n(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.f6758b = str2;
        this.c = j2;
        this.d = str3;
        this.f6759e = str4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (kotlin.u.d.l.a(nVar.a, this.a) && kotlin.u.d.l.a(nVar.f6758b, this.f6758b) && nVar.c == this.c && kotlin.u.d.l.a(nVar.d, this.d) && kotlin.u.d.l.a(nVar.f6759e, this.f6759e) && nVar.f == this.f && nVar.g == this.g && nVar.h == this.h && nVar.i == this.i) {
                return true;
            }
        }
        return false;
    }

    public final String f(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('=');
        sb.append(this.f6758b);
        if (this.h) {
            if (this.c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(okhttp3.k0.g.c.b(new Date(this.c)));
            }
        }
        if (!this.i) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.d);
        }
        sb.append("; path=");
        sb.append(this.f6759e);
        if (this.f) {
            sb.append("; secure");
        }
        if (this.g) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        kotlin.u.d.l.d(string, "toString()");
        return string;
    }

    public final String g() {
        return this.f6758b;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return ((((((((((((((((527 + this.a.hashCode()) * 31) + this.f6758b.hashCode()) * 31) + defpackage.d.a(this.c)) * 31) + this.d.hashCode()) * 31) + this.f6759e.hashCode()) * 31) + defpackage.b.a(this.f)) * 31) + defpackage.b.a(this.g)) * 31) + defpackage.b.a(this.h)) * 31) + defpackage.b.a(this.i);
    }

    public String toString() {
        return f(false);
    }

    public /* synthetic */ n(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, kotlin.u.d.g gVar) {
        this(str, str2, j2, str3, str4, z, z2, z3, z4);
    }
}
