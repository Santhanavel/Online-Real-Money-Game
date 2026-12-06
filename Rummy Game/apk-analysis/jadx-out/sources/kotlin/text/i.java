package kotlin.text;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Indent.kt */
/* JADX INFO: loaded from: classes3.dex */
public class i extends h {

    /* JADX INFO: compiled from: Indent.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.l<String, String> {
        public static final a a = new a();

        a() {
            super(1);
        }

        public final String a(String str) {
            kotlin.u.d.l.e(str, "line");
            return str;
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ String invoke(String str) {
            String str2 = str;
            a(str2);
            return str2;
        }
    }

    /* JADX INFO: compiled from: Indent.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.l<String, String> {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.a = str;
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            kotlin.u.d.l.e(str, "line");
            return kotlin.u.d.l.l(this.a, str);
        }
    }

    private static final kotlin.u.c.l<String, String> b(String str) {
        return str.length() == 0 ? a.a : new b(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    private static final int c(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            if (!kotlin.text.b.c(str.charAt(i))) {
                if (i == -1) {
                    return str.length();
                }
                return i;
            }
            i = i2;
        }
        i = -1;
        if (i == -1) {
            return str.length();
        }
        return i;
    }

    public static final String d(String str, String str2) throws IOException {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "newIndent");
        List<String> listZ = q.Z(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZ) {
            if (!p.q((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(c((String) it.next())));
        }
        Integer num = (Integer) kotlin.collections.m.P(arrayList2);
        int i = 0;
        int iIntValue = num == null ? 0 : num.intValue();
        int length = str.length() + (str2.length() * listZ.size());
        kotlin.u.c.l<String, String> lVarB = b(str2);
        int iJ = kotlin.collections.o.j(listZ);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listZ) {
            int i2 = i + 1;
            String strInvoke = null;
            if (i < 0) {
                kotlin.collections.m.q();
                throw null;
            }
            String str3 = (String) obj2;
            if ((i != 0 && i != iJ) || !p.q(str3)) {
                String strG0 = s.G0(str3, iIntValue);
                strInvoke = strG0 == null ? str3 : lVarB.invoke(strG0);
            }
            if (strInvoke != null) {
                arrayList3.add(strInvoke);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        kotlin.collections.m.K(arrayList3, sb, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, 0, null, null, 124, null);
        String string = sb.toString();
        kotlin.u.d.l.d(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static final String e(String str, String str2, String str3) throws IOException {
        int i;
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "newIndent");
        kotlin.u.d.l.e(str3, "marginPrefix");
        if (!(!p.q(str3))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List<String> listZ = q.Z(str);
        int length = str.length() + (str2.length() * listZ.size());
        kotlin.u.c.l<String, String> lVarB = b(str2);
        int iJ = kotlin.collections.o.j(listZ);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : listZ) {
            int i3 = i2 + 1;
            String strInvoke = null;
            if (i2 < 0) {
                kotlin.collections.m.q();
                throw null;
            }
            String str4 = (String) obj;
            if ((i2 != 0 && i2 != iJ) || !p.q(str4)) {
                int length2 = str4.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i = -1;
                        break;
                    }
                    int i5 = i4 + 1;
                    if (!kotlin.text.b.c(str4.charAt(i4))) {
                        i = i4;
                        break;
                    }
                    i4 = i5;
                }
                if (i != -1) {
                    int i6 = i;
                    if (p.A(str4, str3, i, false, 4, null)) {
                        strInvoke = str4.substring(i6 + str3.length());
                        kotlin.u.d.l.d(strInvoke, "this as java.lang.String).substring(startIndex)");
                    }
                }
                strInvoke = strInvoke == null ? str4 : lVarB.invoke(strInvoke);
            }
            if (strInvoke != null) {
                arrayList.add(strInvoke);
            }
            i2 = i3;
        }
        StringBuilder sb = new StringBuilder(length);
        kotlin.collections.m.K(arrayList, sb, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, 0, null, null, 124, null);
        String string = sb.toString();
        kotlin.u.d.l.d(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static String f(String str) {
        kotlin.u.d.l.e(str, "<this>");
        return d(str, "");
    }

    public static final String g(String str, String str2) {
        kotlin.u.d.l.e(str, "<this>");
        kotlin.u.d.l.e(str2, "marginPrefix");
        return e(str, "", str2);
    }

    public static /* synthetic */ String h(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return g(str, str2);
    }
}
