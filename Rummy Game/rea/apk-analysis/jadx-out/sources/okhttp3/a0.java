package okhttp3;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MediaType.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6560b;
    private final String[] c;
    public static final a f = new a(null);
    private static final Pattern d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f6559e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: compiled from: MediaType.kt */
    public static final class a {
        private a() {
        }

        public final a0 a(String str) {
            kotlin.u.d.l.e(str, "$this$toMediaType");
            Matcher matcher = a0.d.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
            }
            String strGroup = matcher.group(1);
            kotlin.u.d.l.d(strGroup, "typeSubtype.group(1)");
            Locale locale = Locale.US;
            kotlin.u.d.l.d(locale, "Locale.US");
            if (strGroup == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strGroup.toLowerCase(locale);
            kotlin.u.d.l.d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String strGroup2 = matcher.group(2);
            kotlin.u.d.l.d(strGroup2, "typeSubtype.group(2)");
            Locale locale2 = Locale.US;
            kotlin.u.d.l.d(locale2, "Locale.US");
            if (strGroup2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase2 = strGroup2.toLowerCase(locale2);
            kotlin.u.d.l.d(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = a0.f6559e.matcher(str);
            int iEnd = matcher.end();
            while (iEnd < str.length()) {
                matcher2.region(iEnd, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parameter is not formatted correctly: \"");
                    String strSubstring = str.substring(iEnd);
                    kotlin.u.d.l.d(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    sb.append(strSubstring);
                    sb.append("\" for: \"");
                    sb.append(str);
                    sb.append('\"');
                    throw new IllegalArgumentException(sb.toString().toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (kotlin.text.p.B(strGroup4, "'", false, 2, null) && kotlin.text.p.n(strGroup4, "'", false, 2, null) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                        kotlin.u.d.l.d(strGroup4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return new a0(str, lowerCase, lowerCase2, (String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        public final a0 b(String str) {
            kotlin.u.d.l.e(str, "$this$toMediaTypeOrNull");
            try {
                return a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    private a0(String str, String str2, String str3, String[] strArr) {
        this.a = str;
        this.f6560b = str2;
        this.c = strArr;
    }

    public static /* synthetic */ Charset d(a0 a0Var, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return a0Var.c(charset);
    }

    public static final a0 e(String str) {
        return f.a(str);
    }

    public static final a0 g(String str) {
        return f.b(str);
    }

    public final Charset c(Charset charset) {
        String strF = f("charset");
        if (strF == null) {
            return charset;
        }
        try {
            return Charset.forName(strF);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof a0) && kotlin.u.d.l.a(((a0) obj).a, this.a);
    }

    public final String f(String str) {
        kotlin.u.d.l.e(str, "name");
        kotlin.x.d dVarH = kotlin.x.i.h(kotlin.collections.j.q(this.c), 2);
        int iA = dVarH.a();
        int iB = dVarH.b();
        int iD = dVarH.d();
        if (iD >= 0) {
            if (iA > iB) {
                return null;
            }
        } else if (iA < iB) {
            return null;
        }
        while (!kotlin.text.p.o(this.c[iA], str, true)) {
            if (iA == iB) {
                return null;
            }
            iA += iD;
        }
        return this.c[iA + 1];
    }

    public final String h() {
        return this.f6560b;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }

    public /* synthetic */ a0(String str, String str2, String str3, String[] strArr, kotlin.u.d.g gVar) {
        this(str, str2, str3, strArr);
    }
}
