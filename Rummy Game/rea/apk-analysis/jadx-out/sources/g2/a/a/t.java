package g2.a.a;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f5664e;
    public static final t f;
    public static final t g;
    public static final t h;
    public static final t i;
    public static final t j;
    public static final t k;
    public static final t l;
    public static final t m;
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f5665b;
    private final int c;
    private final int d;

    static {
        a();
        f5664e = new t(0, null, 1443168256, 1);
        f = new t(1, null, 1509950721, 1);
        g = new t(2, null, 1124075009, 1);
        h = new t(3, null, 1107297537, 1);
        i = new t(4, null, 1392510721, 1);
        j = new t(5, null, 1224736769, 1);
        k = new t(6, null, 1174536705, 1);
        l = new t(7, null, 1241579778, 1);
        m = new t(8, null, 1141048066, 1);
    }

    private t(int i2, char[] cArr, int i3, int i4) {
        this.a = i2;
        this.f5665b = cArr;
        this.c = i3;
        this.d = i4;
    }

    static /* synthetic */ void a() {
    }

    private static t b(char[] cArr, int i2) {
        int i3;
        char c = cArr[i2];
        if (c == 'F') {
            return k;
        }
        if (c == 'L') {
            int i4 = 1;
            while (cArr[i2 + i4] != ';') {
                i4++;
            }
            return new t(10, cArr, i2 + 1, i4 - 1);
        }
        if (c == 'S') {
            return i;
        }
        if (c == 'V') {
            return f5664e;
        }
        if (c == 'I') {
            return j;
        }
        if (c == 'J') {
            return l;
        }
        if (c == 'Z') {
            return f;
        }
        if (c != '[') {
            switch (c) {
                case 'B':
                    return h;
                case 'C':
                    return g;
                case 'D':
                    return m;
                default:
                    return new t(11, cArr, i2, cArr.length - i2);
            }
        }
        int i5 = 1;
        while (true) {
            i3 = i2 + i5;
            if (cArr[i3] != '[') {
                break;
            }
            i5++;
        }
        if (cArr[i3] == 'L') {
            do {
                i5++;
            } while (cArr[i2 + i5] != ';');
        }
        return new t(9, cArr, i2, i5 + 1);
    }

    private void c(StringBuffer stringBuffer) {
        char c;
        char[] cArr = this.f5665b;
        if (cArr == null) {
            c = (char) ((this.c & (-16777216)) >>> 24);
        } else if (this.a != 10) {
            stringBuffer.append(cArr, this.c, this.d);
            return;
        } else {
            stringBuffer.append('L');
            stringBuffer.append(this.f5665b, this.c, this.d);
            c = ';';
        }
        stringBuffer.append(c);
    }

    private static void d(StringBuffer stringBuffer, Class cls) {
        char c;
        while (!cls.isPrimitive()) {
            if (!cls.isArray()) {
                stringBuffer.append('L');
                String name = cls.getName();
                int length = name.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = name.charAt(i2);
                    if (cCharAt == '.') {
                        cCharAt = '/';
                    }
                    stringBuffer.append(cCharAt);
                }
                stringBuffer.append(';');
                return;
            }
            stringBuffer.append('[');
            cls = cls.getComponentType();
        }
        if (cls == Integer.TYPE) {
            c = 'I';
        } else if (cls == Void.TYPE) {
            c = 'V';
        } else if (cls == Boolean.TYPE) {
            c = 'Z';
        } else if (cls == Byte.TYPE) {
            c = 'B';
        } else if (cls == Character.TYPE) {
            c = 'C';
        } else if (cls == Short.TYPE) {
            c = 'S';
        } else if (cls == Double.TYPE) {
            c = 'D';
        } else {
            c = cls == Float.TYPE ? 'F' : 'J';
        }
        stringBuffer.append(c);
    }

    public static t[] e(String str) {
        char[] charArray = str.toCharArray();
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (true) {
            int i5 = i3 + 1;
            char c = charArray[i3];
            if (c == ')') {
                break;
            }
            if (c == 'L') {
                while (true) {
                    i3 = i5 + 1;
                    if (charArray[i5] == ';') {
                        break;
                    }
                    i5 = i3;
                }
                i4++;
            } else {
                if (c != '[') {
                    i4++;
                }
                i3 = i5;
            }
        }
        t[] tVarArr = new t[i4];
        int i6 = 0;
        while (charArray[i2] != ')') {
            tVarArr[i6] = b(charArray, i2);
            i2 += tVarArr[i6].d + (tVarArr[i6].a == 10 ? 2 : 0);
            i6++;
        }
        return tVarArr;
    }

    public static int f(String str) {
        int i2;
        char cCharAt;
        int i3 = 1;
        int i4 = 1;
        int i5 = 1;
        while (true) {
            i2 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 == ')') {
                break;
            }
            if (cCharAt2 == 'L') {
                while (true) {
                    i4 = i2 + 1;
                    if (str.charAt(i2) == ';') {
                        break;
                    }
                    i2 = i4;
                }
                i5++;
            } else {
                if (cCharAt2 == '[') {
                    while (true) {
                        cCharAt = str.charAt(i2);
                        if (cCharAt != '[') {
                            break;
                        }
                        i2++;
                    }
                    if (cCharAt == 'D' || cCharAt == 'J') {
                        i5--;
                    }
                } else {
                    i5 = (cCharAt2 == 'D' || cCharAt2 == 'J') ? i5 + 2 : i5 + 1;
                }
                i4 = i2;
            }
        }
        char cCharAt3 = str.charAt(i2);
        int i6 = i5 << 2;
        if (cCharAt3 == 'V') {
            i3 = 0;
        } else if (cCharAt3 == 'D' || cCharAt3 == 'J') {
            i3 = 2;
        }
        return i6 | i3;
    }

    public static String h(Class cls) {
        StringBuffer stringBuffer = new StringBuffer();
        d(stringBuffer, cls);
        return stringBuffer.toString();
    }

    public static String j(Class cls) {
        return cls.getName().replace('.', '/');
    }

    public static String k(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        for (Class<?> cls : parameterTypes) {
            d(stringBuffer, cls);
        }
        stringBuffer.append(')');
        d(stringBuffer, method.getReturnType());
        return stringBuffer.toString();
    }

    public static t l(String str) {
        return b(str.toCharArray(), 0);
    }

    public static t m(String str) {
        char[] charArray = str.toCharArray();
        return new t(charArray[0] == '[' ? 9 : 10, charArray, 0, charArray.length);
    }

    public static t o(Class cls) {
        if (!cls.isPrimitive()) {
            return p(h(cls));
        }
        if (cls == Integer.TYPE) {
            return j;
        }
        if (cls == Void.TYPE) {
            return f5664e;
        }
        if (cls == Boolean.TYPE) {
            return f;
        }
        if (cls == Byte.TYPE) {
            return h;
        }
        if (cls == Character.TYPE) {
            return g;
        }
        if (cls == Short.TYPE) {
            return i;
        }
        if (cls == Double.TYPE) {
            return m;
        }
        return cls == Float.TYPE ? k : l;
    }

    public static t p(String str) {
        return b(str.toCharArray(), 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        int i2 = this.a;
        if (i2 != tVar.a) {
            return false;
        }
        if (i2 >= 9) {
            int i3 = this.d;
            if (i3 != tVar.d) {
                return false;
            }
            int i4 = this.c;
            int i5 = tVar.c;
            int i6 = i3 + i4;
            while (i4 < i6) {
                if (this.f5665b[i4] != tVar.f5665b[i5]) {
                    return false;
                }
                i4++;
                i5++;
            }
        }
        return true;
    }

    public String g() {
        StringBuffer stringBuffer = new StringBuffer();
        c(stringBuffer);
        return stringBuffer.toString();
    }

    public int hashCode() {
        int i2 = this.a;
        int i3 = i2 * 13;
        if (i2 >= 9) {
            int i4 = this.c;
            int i5 = this.d + i4;
            while (i4 < i5) {
                i3 = (i3 + this.f5665b[i4]) * 17;
                i4++;
            }
        }
        return i3;
    }

    public String i() {
        return new String(this.f5665b, this.c, this.d);
    }

    public int n() {
        return this.a;
    }

    public String toString() {
        return g();
    }
}
