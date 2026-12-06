package okhttp3;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Headers.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements Iterable<kotlin.k<? extends String, ? extends String>>, kotlin.u.d.c0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f6766b = new b(null);
    private final String[] a;

    /* JADX INFO: compiled from: Headers.kt */
    public static final class a {
        private final List<String> a = new ArrayList(20);

        public final a a(String str, String str2) {
            kotlin.u.d.l.e(str, "name");
            kotlin.u.d.l.e(str2, "value");
            w.f6766b.d(str);
            w.f6766b.e(str2, str);
            c(str, str2);
            return this;
        }

        public final a b(String str) {
            kotlin.u.d.l.e(str, "line");
            int iQ = kotlin.text.q.Q(str, ':', 1, false, 4, null);
            if (iQ != -1) {
                String strSubstring = str.substring(0, iQ);
                kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iQ + 1);
                kotlin.u.d.l.d(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                c(strSubstring, strSubstring2);
            } else if (str.charAt(0) == ':') {
                String strSubstring3 = str.substring(1);
                kotlin.u.d.l.d(strSubstring3, "(this as java.lang.String).substring(startIndex)");
                c("", strSubstring3);
            } else {
                c("", str);
            }
            return this;
        }

        public final a c(String str, String str2) {
            kotlin.u.d.l.e(str, "name");
            kotlin.u.d.l.e(str2, "value");
            this.a.add(str);
            this.a.add(kotlin.text.q.E0(str2).toString());
            return this;
        }

        public final w d() {
            Object[] array = this.a.toArray(new String[0]);
            if (array != null) {
                return new w((String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        public final String e(String str) {
            kotlin.u.d.l.e(str, "name");
            kotlin.x.d dVarH = kotlin.x.i.h(kotlin.x.i.g(this.a.size() - 2, 0), 2);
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
            while (!kotlin.text.p.o(str, this.a.get(iA), true)) {
                if (iA == iB) {
                    return null;
                }
                iA += iD;
            }
            return this.a.get(iA + 1);
        }

        public final List<String> f() {
            return this.a;
        }

        public final a g(String str) {
            kotlin.u.d.l.e(str, "name");
            int i = 0;
            while (i < this.a.size()) {
                if (kotlin.text.p.o(str, this.a.get(i), true)) {
                    this.a.remove(i);
                    this.a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        public final a h(String str, String str2) {
            kotlin.u.d.l.e(str, "name");
            kotlin.u.d.l.e(str2, "value");
            w.f6766b.d(str);
            w.f6766b.e(str2, str);
            g(str);
            c(str, str2);
            return this;
        }
    }

    /* JADX INFO: compiled from: Headers.kt */
    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(String str) {
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("name is empty".toString());
            }
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (!('!' <= cCharAt && '~' >= cCharAt)) {
                    throw new IllegalArgumentException(okhttp3.k0.c.q("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(String str, String str2) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (!(cCharAt == '\t' || (' ' <= cCharAt && '~' >= cCharAt))) {
                    throw new IllegalArgumentException(okhttp3.k0.c.q("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str2, str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(String[] strArr, String str) {
            kotlin.x.d dVarH = kotlin.x.i.h(kotlin.x.i.g(strArr.length - 2, 0), 2);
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
            while (!kotlin.text.p.o(str, strArr[iA], true)) {
                if (iA == iB) {
                    return null;
                }
                iA += iD;
            }
            return strArr[iA + 1];
        }

        public final w g(Map<String, String> map) {
            kotlin.u.d.l.e(map, "$this$toHeaders");
            String[] strArr = new String[map.size() * 2];
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = kotlin.text.q.E0(key).toString();
                if (value == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string2 = kotlin.text.q.E0(value).toString();
                d(string);
                e(string2, string);
                strArr[i] = string;
                strArr[i + 1] = string2;
                i += 2;
            }
            return new w(strArr, null);
        }

        public final w h(String... strArr) throws CloneNotSupportedException {
            kotlin.u.d.l.e(strArr, "namesAndValues");
            if (!(strArr.length % 2 == 0)) {
                throw new IllegalArgumentException("Expected alternating header names and values".toString());
            }
            Object objClone = strArr.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            String[] strArr2 = (String[]) objClone;
            int length = strArr2.length;
            for (int i = 0; i < length; i++) {
                if (!(strArr2[i] != null)) {
                    throw new IllegalArgumentException("Headers cannot be null".toString());
                }
                String str = strArr2[i];
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                strArr2[i] = kotlin.text.q.E0(str).toString();
            }
            kotlin.x.d dVarH = kotlin.x.i.h(kotlin.x.i.i(0, strArr2.length), 2);
            int iA = dVarH.a();
            int iB = dVarH.b();
            int iD = dVarH.d();
            if (iD < 0 ? iA >= iB : iA <= iB) {
                while (true) {
                    String str2 = strArr2[iA];
                    String str3 = strArr2[iA + 1];
                    d(str2);
                    e(str3, str2);
                    if (iA == iB) {
                        break;
                    }
                    iA += iD;
                }
            }
            return new w(strArr2, null);
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    private w(String[] strArr) {
        this.a = strArr;
    }

    public static final w e(Map<String, String> map) {
        return f6766b.g(map);
    }

    public final String a(String str) {
        kotlin.u.d.l.e(str, "name");
        return f6766b.f(this.a, str);
    }

    public final String b(int i) {
        return this.a[i * 2];
    }

    public final a d() {
        a aVar = new a();
        kotlin.collections.t.v(aVar.f(), this.a);
        return aVar;
    }

    public boolean equals(Object obj) {
        return (obj instanceof w) && Arrays.equals(this.a, ((w) obj).a);
    }

    public final String h(int i) {
        return this.a[(i * 2) + 1];
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final List<String> i(String str) {
        kotlin.u.d.l.e(str, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (kotlin.text.p.o(str, b(i), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(h(i));
            }
        }
        if (arrayList == null) {
            return kotlin.collections.o.i();
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        kotlin.u.d.l.d(listUnmodifiableList, "Collections.unmodifiableList(result)");
        return listUnmodifiableList;
    }

    @Override // java.lang.Iterable
    public Iterator<kotlin.k<? extends String, ? extends String>> iterator() {
        int size = size();
        kotlin.k[] kVarArr = new kotlin.k[size];
        for (int i = 0; i < size; i++) {
            kVarArr[i] = kotlin.o.a(b(i), h(i));
        }
        return kotlin.u.d.b.a(kVarArr);
    }

    public final int size() {
        return this.a.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            sb.append(b(i));
            sb.append(": ");
            sb.append(h(i));
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        String string = sb.toString();
        kotlin.u.d.l.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public /* synthetic */ w(String[] strArr, kotlin.u.d.g gVar) {
        this(strArr);
    }
}
