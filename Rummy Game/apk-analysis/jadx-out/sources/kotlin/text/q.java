package kotlin.text;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes3.dex */
public class q extends p {

    /* JADX INFO: compiled from: Strings.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.p<CharSequence, Integer, kotlin.k<? extends Integer, ? extends Integer>> {
        final /* synthetic */ char[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5849b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z) {
            super(2);
            this.a = cArr;
            this.f5849b = z;
        }

        public final kotlin.k<Integer, Integer> a(CharSequence charSequence, int i) {
            kotlin.u.d.l.e(charSequence, "$this$$receiver");
            int iS = q.S(charSequence, this.a, i, this.f5849b);
            if (iS < 0) {
                return null;
            }
            return kotlin.o.a(Integer.valueOf(iS), 1);
        }

        @Override // kotlin.u.c.p
        public /* bridge */ /* synthetic */ kotlin.k<? extends Integer, ? extends Integer> l(CharSequence charSequence, Integer num) {
            return a(charSequence, num.intValue());
        }
    }

    /* JADX INFO: compiled from: Strings.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.p<CharSequence, Integer, kotlin.k<? extends Integer, ? extends Integer>> {
        final /* synthetic */ List<String> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5850b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<String> list, boolean z) {
            super(2);
            this.a = list;
            this.f5850b = z;
        }

        public final kotlin.k<Integer, Integer> a(CharSequence charSequence, int i) {
            kotlin.u.d.l.e(charSequence, "$this$$receiver");
            kotlin.k kVarJ = q.J(charSequence, this.a, i, this.f5850b, false);
            if (kVarJ == null) {
                return null;
            }
            return kotlin.o.a(kVarJ.c(), Integer.valueOf(((String) kVarJ.d()).length()));
        }

        @Override // kotlin.u.c.p
        public /* bridge */ /* synthetic */ kotlin.k<? extends Integer, ? extends Integer> l(CharSequence charSequence, Integer num) {
            return a(charSequence, num.intValue());
        }
    }

    /* JADX INFO: compiled from: Strings.kt */
    static final class c extends kotlin.u.d.m implements kotlin.u.c.l<kotlin.x.f, String> {
        final /* synthetic */ CharSequence a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence) {
            super(1);
            this.a = charSequence;
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(kotlin.x.f fVar) {
            kotlin.u.d.l.e(fVar, "it");
            return q.t0(this.a, fVar);
        }
    }

    public static final String A0(String str, char c2, String str2) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "missingDelimiterValue");
        int iQ = Q(str, c2, 0, false, 6, null);
        if (iQ == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iQ);
        kotlin.u.d.l.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String B0(String str, String str2, String str3) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "delimiter");
        kotlin.u.d.l.e(str3, "missingDelimiterValue");
        int iR = R(str, str2, 0, false, 6, null);
        if (iR == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iR);
        kotlin.u.d.l.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String C0(String str, char c2, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return A0(str, c2, str2);
    }

    public static final boolean D(CharSequence charSequence, char c2, boolean z) {
        kotlin.u.d.l.e(charSequence, "<this>");
        return Q(charSequence, c2, 0, z, 2, null) >= 0;
    }

    public static /* synthetic */ String D0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return B0(str, str2, str3);
    }

    public static final boolean E(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (R(charSequence, (String) charSequence2, 0, z, 2, null) >= 0) {
                return true;
            }
        } else if (P(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static CharSequence E0(CharSequence charSequence) {
        kotlin.u.d.l.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = kotlin.text.b.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static /* synthetic */ boolean F(CharSequence charSequence, char c2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return D(charSequence, c2, z);
    }

    public static CharSequence F0(CharSequence charSequence) {
        kotlin.u.d.l.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!kotlin.text.b.c(charSequence.charAt(length))) {
                    return charSequence.subSequence(0, length + 1);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return "";
    }

    public static /* synthetic */ boolean G(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return E(charSequence, charSequence2, z);
    }

    public static final boolean H(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(charSequence2, "suffix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? p.n((String) charSequence, (String) charSequence2, false, 2, null) : e0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean I(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return H(charSequence, charSequence2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.k<Integer, String> J(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        Object next;
        String str;
        Object next2;
        String str2;
        if (!z && collection.size() == 1) {
            String str3 = (String) kotlin.collections.m.U(collection);
            int iR = !z2 ? R(charSequence, str3, i, false, 4, null) : W(charSequence, str3, i, false, 4, null);
            if (iR < 0) {
                return null;
            }
            return kotlin.o.a(Integer.valueOf(iR), str3);
        }
        kotlin.x.d fVar = !z2 ? new kotlin.x.f(kotlin.x.i.b(i, 0), charSequence.length()) : kotlin.x.i.g(kotlin.x.i.d(i, L(charSequence)), 0);
        if (charSequence instanceof String) {
            int iA = fVar.a();
            int iB = fVar.b();
            int iD = fVar.d();
            if ((iD > 0 && iA <= iB) || (iD < 0 && iB <= iA)) {
                while (true) {
                    int i2 = iA + iD;
                    Iterator<T> it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str2 = (String) next2;
                    } while (!p.r(str2, 0, (String) charSequence, iA, str2.length(), z));
                    String str4 = (String) next2;
                    if (str4 != null) {
                        return kotlin.o.a(Integer.valueOf(iA), str4);
                    }
                    if (iA != iB) {
                        iA = i2;
                    }
                }
            }
        } else {
            int iA2 = fVar.a();
            int iB2 = fVar.b();
            int iD2 = fVar.d();
            if ((iD2 > 0 && iA2 <= iB2) || (iD2 < 0 && iB2 <= iA2)) {
                while (true) {
                    int i3 = iA2 + iD2;
                    Iterator<T> it2 = collection.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        str = (String) next;
                    } while (!e0(str, 0, charSequence, iA2, str.length(), z));
                    String str5 = (String) next;
                    if (str5 != null) {
                        return kotlin.o.a(Integer.valueOf(iA2), str5);
                    }
                    if (iA2 != iB2) {
                        iA2 = i3;
                    }
                }
            }
        }
        return null;
    }

    public static final kotlin.x.f K(CharSequence charSequence) {
        kotlin.u.d.l.e(charSequence, "<this>");
        return new kotlin.x.f(0, charSequence.length() - 1);
    }

    public static final int L(CharSequence charSequence) {
        kotlin.u.d.l.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int M(CharSequence charSequence, char c2, int i, boolean z) {
        kotlin.u.d.l.e(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? S(charSequence, new char[]{c2}, i, z) : ((String) charSequence).indexOf(c2, i);
    }

    public static final int N(CharSequence charSequence, String str, int i, boolean z) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(str, "string");
        return (z || !(charSequence instanceof String)) ? P(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    private static final int O(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        kotlin.x.d fVar = !z2 ? new kotlin.x.f(kotlin.x.i.b(i, 0), kotlin.x.i.d(i2, charSequence.length())) : kotlin.x.i.g(kotlin.x.i.d(i, L(charSequence)), kotlin.x.i.b(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iA = fVar.a();
            int iB = fVar.b();
            int iD = fVar.d();
            if ((iD <= 0 || iA > iB) && (iD >= 0 || iB > iA)) {
                return -1;
            }
            while (true) {
                int i3 = iA + iD;
                if (p.r((String) charSequence2, 0, (String) charSequence, iA, charSequence2.length(), z)) {
                    return iA;
                }
                if (iA == iB) {
                    return -1;
                }
                iA = i3;
            }
        } else {
            int iA2 = fVar.a();
            int iB2 = fVar.b();
            int iD2 = fVar.d();
            if ((iD2 <= 0 || iA2 > iB2) && (iD2 >= 0 || iB2 > iA2)) {
                return -1;
            }
            while (true) {
                int i4 = iA2 + iD2;
                if (e0(charSequence2, 0, charSequence, iA2, charSequence2.length(), z)) {
                    return iA2;
                }
                if (iA2 == iB2) {
                    return -1;
                }
                iA2 = i4;
            }
        }
    }

    static /* synthetic */ int P(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return O(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ int Q(CharSequence charSequence, char c2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return M(charSequence, c2, i, z);
    }

    public static /* synthetic */ int R(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return N(charSequence, str, i, z);
    }

    public static final int S(CharSequence charSequence, char[] cArr, int i, boolean z) {
        boolean z2;
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(kotlin.collections.j.C(cArr), i);
        }
        int iB = kotlin.x.i.b(i, 0);
        int iL = L(charSequence);
        if (iB > iL) {
            return -1;
        }
        while (true) {
            int i2 = iB + 1;
            char cCharAt = charSequence.charAt(iB);
            int length = cArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z2 = false;
                    break;
                }
                char c2 = cArr[i3];
                i3++;
                if (kotlin.text.c.d(c2, cCharAt, z)) {
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                return iB;
            }
            if (iB == iL) {
                return -1;
            }
            iB = i2;
        }
    }

    public static final int T(CharSequence charSequence, char c2, int i, boolean z) {
        kotlin.u.d.l.e(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? X(charSequence, new char[]{c2}, i, z) : ((String) charSequence).lastIndexOf(c2, i);
    }

    public static final int U(CharSequence charSequence, String str, int i, boolean z) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(str, "string");
        return (z || !(charSequence instanceof String)) ? O(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int V(CharSequence charSequence, char c2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = L(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return T(charSequence, c2, i, z);
    }

    public static /* synthetic */ int W(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = L(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return U(charSequence, str, i, z);
    }

    public static final int X(CharSequence charSequence, char[] cArr, int i, boolean z) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(kotlin.collections.j.C(cArr), i);
        }
        int iD = kotlin.x.i.d(i, L(charSequence));
        if (iD < 0) {
            return -1;
        }
        while (true) {
            int i2 = iD - 1;
            char cCharAt = charSequence.charAt(iD);
            int length = cArr.length;
            boolean z2 = false;
            int i3 = 0;
            while (i3 < length) {
                char c2 = cArr[i3];
                i3++;
                if (kotlin.text.c.d(c2, cCharAt, z)) {
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                return iD;
            }
            if (i2 < 0) {
                return -1;
            }
            iD = i2;
        }
    }

    public static final kotlin.y.d<String> Y(CharSequence charSequence) {
        kotlin.u.d.l.e(charSequence, "<this>");
        return q0(charSequence, new String[]{"\r\n", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\r"}, false, 0, 6, null);
    }

    public static final List<String> Z(CharSequence charSequence) {
        kotlin.u.d.l.e(charSequence, "<this>");
        return kotlin.y.j.j(Y(charSequence));
    }

    private static final kotlin.y.d<kotlin.x.f> a0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2) {
        j0(i2);
        return new e(charSequence, i, i2, new a(cArr, z));
    }

    private static final kotlin.y.d<kotlin.x.f> b0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        j0(i2);
        return new e(charSequence, i, i2, new b(kotlin.collections.i.b(strArr), z));
    }

    static /* synthetic */ kotlin.y.d c0(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return a0(charSequence, cArr, i, z, i2);
    }

    static /* synthetic */ kotlin.y.d d0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return b0(charSequence, strArr, i, z, i2);
    }

    public static final boolean e0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        int i4 = 0;
        while (i4 < i3) {
            int i5 = i4 + 1;
            if (!kotlin.text.c.d(charSequence.charAt(i + i4), charSequence2.charAt(i4 + i2), z)) {
                return false;
            }
            i4 = i5;
        }
        return true;
    }

    public static String f0(String str, CharSequence charSequence) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(charSequence, "prefix");
        if (!s0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        kotlin.u.d.l.d(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static String g0(String str, CharSequence charSequence) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(charSequence, "suffix");
        if (!I(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        kotlin.u.d.l.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String h0(String str, CharSequence charSequence) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(charSequence, "delimiter");
        return i0(str, charSequence, charSequence);
    }

    public static final String i0(String str, CharSequence charSequence, CharSequence charSequence2) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(charSequence, "prefix");
        kotlin.u.d.l.e(charSequence2, "suffix");
        if (str.length() < charSequence.length() + charSequence2.length() || !s0(str, charSequence, false, 2, null) || !I(str, charSequence2, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length(), str.length() - charSequence2.length());
        kotlin.u.d.l.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final void j0(int i) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(kotlin.u.d.l.l("Limit must be non-negative, but was ", Integer.valueOf(i)).toString());
        }
    }

    public static final List<String> k0(CharSequence charSequence, char[] cArr, boolean z, int i) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(cArr, "delimiters");
        if (cArr.length == 1) {
            return m0(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable iterableC = kotlin.y.j.c(c0(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.p.r(iterableC, 10));
        Iterator it = iterableC.iterator();
        while (it.hasNext()) {
            arrayList.add(t0(charSequence, (kotlin.x.f) it.next()));
        }
        return arrayList;
    }

    public static final List<String> l0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (!(str.length() == 0)) {
                return m0(charSequence, str, z, i);
            }
        }
        Iterable iterableC = kotlin.y.j.c(d0(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(kotlin.collections.p.r(iterableC, 10));
        Iterator it = iterableC.iterator();
        while (it.hasNext()) {
            arrayList.add(t0(charSequence, (kotlin.x.f) it.next()));
        }
        return arrayList;
    }

    private static final List<String> m0(CharSequence charSequence, String str, boolean z, int i) {
        j0(i);
        int length = 0;
        int iN = N(charSequence, str, 0, z);
        if (iN == -1 || i == 1) {
            return kotlin.collections.n.d(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? kotlin.x.i.d(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iN).toString());
            length = str.length() + iN;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iN = N(charSequence, str, length, z);
        } while (iN != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List n0(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return k0(charSequence, cArr, z, i);
    }

    public static /* synthetic */ List o0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return l0(charSequence, strArr, z, i);
    }

    public static final kotlin.y.d<String> p0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(strArr, "delimiters");
        return kotlin.y.j.h(d0(charSequence, strArr, 0, z, i, 2, null), new c(charSequence));
    }

    public static /* synthetic */ kotlin.y.d q0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return p0(charSequence, strArr, z, i);
    }

    public static final boolean r0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(charSequence2, "prefix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? p.B((String) charSequence, (String) charSequence2, false, 2, null) : e0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean s0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return r0(charSequence, charSequence2, z);
    }

    public static final String t0(CharSequence charSequence, kotlin.x.f fVar) {
        kotlin.u.d.l.e(charSequence, "<this>");
        kotlin.u.d.l.e(fVar, "range");
        return charSequence.subSequence(fVar.j().intValue(), fVar.i().intValue() + 1).toString();
    }

    public static final String u0(String str, char c2, String str2) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "missingDelimiterValue");
        int iQ = Q(str, c2, 0, false, 6, null);
        if (iQ == -1) {
            return str2;
        }
        String strSubstring = str.substring(iQ + 1, str.length());
        kotlin.u.d.l.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String v0(String str, String str2, String str3) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "delimiter");
        kotlin.u.d.l.e(str3, "missingDelimiterValue");
        int iR = R(str, str2, 0, false, 6, null);
        if (iR == -1) {
            return str3;
        }
        String strSubstring = str.substring(iR + str2.length(), str.length());
        kotlin.u.d.l.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String w0(String str, char c2, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return u0(str, c2, str2);
    }

    public static /* synthetic */ String x0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return v0(str, str2, str3);
    }

    public static final String y0(String str, char c2, String str2) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "missingDelimiterValue");
        int iV = V(str, c2, 0, false, 6, null);
        if (iV == -1) {
            return str2;
        }
        String strSubstring = str.substring(iV + 1, str.length());
        kotlin.u.d.l.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String z0(String str, char c2, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return y0(str, c2, str2);
    }
}
