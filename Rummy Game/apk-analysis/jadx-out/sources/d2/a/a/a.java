package d2.a.a;

import g2.a.a.p;
import g2.a.a.q;
import g2.a.a.t;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: compiled from: ASMUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    protected static void a(q qVar, t tVar) {
        switch (tVar.n()) {
            case 1:
                qVar.u(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
                break;
            case 2:
                qVar.u(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;");
                break;
            case 3:
                qVar.u(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                break;
            case 4:
                qVar.u(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                break;
            case 5:
                qVar.u(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                break;
            case 6:
                qVar.u(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                break;
            case 7:
                qVar.u(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                break;
            case 8:
                qVar.u(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                break;
        }
    }

    public static b[] b(Class<?> cls, j jVar) {
        HashMap map = new HashMap();
        if (jVar == null) {
            jVar = c.a;
        }
        while (cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                String name = field.getName();
                if (!map.containsKey(name)) {
                    b bVar = new b(cls, field, jVar);
                    if (bVar.g()) {
                        map.put(name, bVar);
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return (b[]) map.values().toArray(new b[map.size()]);
    }

    public static String c(String str) {
        int length = str.length();
        char[] cArr = new char[length + 3];
        cArr[0] = 'g';
        cArr[1] = 'e';
        cArr[2] = 't';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[3] = cCharAt;
        for (int i = 1; i < length; i++) {
            cArr[i + 3] = str.charAt(i);
        }
        return new String(cArr);
    }

    public static String d(String str) {
        int length = str.length();
        char[] cArr = new char[length + 2];
        cArr[0] = 'i';
        cArr[1] = 's';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[2] = cCharAt;
        for (int i = 1; i < length; i++) {
            cArr[i + 2] = str.charAt(i);
        }
        return new String(cArr);
    }

    public static String e(String str) {
        int length = str.length();
        char[] cArr = new char[length + 3];
        cArr[0] = 's';
        cArr[1] = 'e';
        cArr[2] = 't';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[3] = cCharAt;
        for (int i = 1; i < length; i++) {
            cArr[i + 3] = str.charAt(i);
        }
        return new String(cArr);
    }

    public static p[] f(int i) {
        p[] pVarArr = new p[i];
        for (int i2 = 0; i2 < i; i2++) {
            pVarArr[i2] = new p();
        }
        return pVarArr;
    }
}
