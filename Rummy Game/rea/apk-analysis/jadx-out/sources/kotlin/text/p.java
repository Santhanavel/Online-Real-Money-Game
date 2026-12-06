package kotlin.text;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.collections.c0;
import kotlin.u.d.a0;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: StringsJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
public class p extends o {
    public static /* synthetic */ boolean A(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return y(str, str2, i, z);
    }

    public static /* synthetic */ boolean B(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return z(str, str2, z);
    }

    public static final boolean m(String str, String str2, boolean z) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "suffix");
        return !z ? str.endsWith(str2) : r(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean n(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m(str, str2, z);
    }

    public static boolean o(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static Comparator<String> p(a0 a0Var) {
        kotlin.u.d.l.e(a0Var, "<this>");
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        kotlin.u.d.l.d(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    public static boolean q(CharSequence charSequence) {
        boolean z;
        kotlin.u.d.l.e(charSequence, "<this>");
        if (charSequence.length() != 0) {
            Iterable iterableK = q.K(charSequence);
            if ((iterableK instanceof Collection) && ((Collection) iterableK).isEmpty()) {
                z = true;
            } else {
                Iterator it = iterableK.iterator();
                while (it.hasNext()) {
                    if (!b.c(charSequence.charAt(((c0) it).a()))) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public static final boolean r(String str, int i, String str2, int i2, int i3, boolean z) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static String t(CharSequence charSequence, int i) {
        kotlin.u.d.l.e(charSequence, "<this>");
        int i2 = 1;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        if (i == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i);
        if (1 <= i) {
            while (true) {
                int i4 = i2 + 1;
                sb.append(charSequence);
                if (i2 == i) {
                    break;
                }
                i2 = i4;
            }
        }
        String string = sb.toString();
        kotlin.u.d.l.d(string, "{\n                    va…tring()\n                }");
        return string;
    }

    public static final String u(String str, char c, char c2, boolean z) {
        kotlin.u.d.l.e(str, "<this>");
        if (!z) {
            String strReplace = str.replace(c, c2);
            kotlin.u.d.l.d(strReplace, "this as java.lang.String…replace(oldChar, newChar)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            i++;
            if (c.d(cCharAt, c, z)) {
                cCharAt = c2;
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        kotlin.u.d.l.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static final String v(String str, String str2, String str3, boolean z) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "oldValue");
        kotlin.u.d.l.e(str3, "newValue");
        int i = 0;
        int iN = q.N(str, str2, 0, z);
        if (iN < 0) {
            return str;
        }
        int length = str2.length();
        int iB = kotlin.x.i.b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iN);
            sb.append(str3);
            i = iN + length;
            if (iN >= str.length()) {
                break;
            }
            iN = q.N(str, str2, iN + iB, z);
        } while (iN > 0);
        sb.append((CharSequence) str, i, str.length());
        String string = sb.toString();
        kotlin.u.d.l.d(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static /* synthetic */ String w(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return u(str, c, c2, z);
    }

    public static /* synthetic */ String x(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return v(str, str2, str3, z);
    }

    public static boolean y(String str, String str2, int i, boolean z) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "prefix");
        return !z ? str.startsWith(str2, i) : r(str, i, str2, 0, str2.length(), z);
    }

    public static boolean z(String str, String str2, boolean z) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "prefix");
        return !z ? str.startsWith(str2) : r(str, 0, str2, 0, str2.length(), z);
    }
}
