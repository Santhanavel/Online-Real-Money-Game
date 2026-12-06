package p1.b.d.g;

import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: WebpSupportStatus.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f6934b;
    private static boolean c;
    private static final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f6935e;
    private static final byte[] f;
    private static final byte[] g;
    private static final byte[] h;

    static {
        a = Build.VERSION.SDK_INT <= 17;
        int i = Build.VERSION.SDK_INT;
        e();
        f6934b = null;
        c = false;
        d = a("RIFF");
        f6935e = a("WEBP");
        f = a("VP8 ");
        g = a("VP8L");
        h = a("VP8X");
    }

    private static byte[] a(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("ASCII not found!", e2);
        }
    }

    public static boolean b(byte[] bArr, int i) {
        return j(bArr, i + 12, h) && ((bArr[i + 20] & 2) == 2);
    }

    public static boolean c(byte[] bArr, int i, int i2) {
        return i2 >= 21 && j(bArr, i + 12, h);
    }

    public static boolean d(byte[] bArr, int i) {
        return j(bArr, i + 12, h) && ((bArr[i + 20] & 16) == 16);
    }

    private static boolean e() {
        int i = Build.VERSION.SDK_INT;
        if (i < 17) {
            return false;
        }
        if (i == 17) {
            byte[] bArrDecode = Base64.decode("UklGRkoAAABXRUJQVlA4WAoAAAAQAAAAAAAAAAAAQUxQSAwAAAARBxAR/Q9ERP8DAABWUDggGAAAABQBAJ0BKgEAAQAAAP4AAA3AAP7mtQAAAA==", 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
            if (options.outHeight != 1 || options.outWidth != 1) {
                return false;
            }
        }
        return true;
    }

    public static boolean f(byte[] bArr, int i) {
        return j(bArr, i + 12, g);
    }

    public static boolean g(byte[] bArr, int i) {
        return j(bArr, i + 12, f);
    }

    public static boolean h(byte[] bArr, int i, int i2) {
        return i2 >= 20 && j(bArr, i, d) && j(bArr, i + 8, f6935e);
    }

    public static b i() {
        if (c) {
            return f6934b;
        }
        b bVar = null;
        try {
            bVar = (b) Class.forName("com.facebook.webpsupport.WebpBitmapFactoryImpl").newInstance();
        } catch (Throwable unused) {
        }
        c = true;
        return bVar;
    }

    private static boolean j(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
