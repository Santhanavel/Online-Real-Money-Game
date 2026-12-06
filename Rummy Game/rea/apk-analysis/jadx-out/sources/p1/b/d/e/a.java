package p1.b.d.e;

import java.util.Locale;
import java.util.Map;
import p1.b.d.c.g;

/* JADX INFO: compiled from: MediaUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final Map<String, String> a = g.of("mkv", "video/x-matroska", "glb", "model/gltf-binary");

    private static String a(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0 || iLastIndexOf == str.length() - 1) {
            return null;
        }
        return str.substring(iLastIndexOf + 1);
    }

    public static String b(String str) {
        String strA = a(str);
        if (strA == null) {
            return null;
        }
        String lowerCase = strA.toLowerCase(Locale.US);
        String strA2 = b.a(lowerCase);
        return strA2 == null ? a.get(lowerCase) : strA2;
    }

    public static boolean c(String str) {
        return str != null && str.startsWith("video/");
    }
}
