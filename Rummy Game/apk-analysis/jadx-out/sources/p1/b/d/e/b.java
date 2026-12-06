package p1.b.d.e;

import android.webkit.MimeTypeMap;
import java.util.Map;
import p1.b.d.c.g;

/* JADX INFO: compiled from: MimeTypeMapWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final MimeTypeMap a = MimeTypeMap.getSingleton();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, String> f6931b;

    static {
        g.of("image/heif", "heif", "image/heic", "heic");
        f6931b = g.of("heif", "image/heif", "heic", "image/heic");
    }

    public static String a(String str) {
        String str2 = f6931b.get(str);
        return str2 != null ? str2 : a.getMimeTypeFromExtension(str);
    }
}
