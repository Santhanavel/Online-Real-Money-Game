package com.clevertap.android.sdk.p0;

import android.graphics.Bitmap;
import android.util.Base64;
import android.util.LruCache;
import com.clevertap.android.sdk.d0;
import java.io.File;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ImageCache.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2612b;
    private static LruCache<String, Bitmap> c;
    private static File d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static MessageDigest f2613e;

    /* JADX INFO: compiled from: ImageCache.java */
    class a extends LruCache<String, Bitmap> {
        a(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, Bitmap bitmap) {
            int iH = c.h(bitmap);
            d0.n("CleverTap.ImageCache: have image of size: " + iH + "KB for key: " + str);
            return iH;
        }
    }

    static {
        int iMaxMemory = ((int) Runtime.getRuntime().maxMemory()) / 1024;
        a = iMaxMemory;
        f2612b = Math.max(iMaxMemory / 32, 20480);
    }

    public static boolean b(String str, Bitmap bitmap) {
        if (c == null) {
            return false;
        }
        if (f(str) != null) {
            return true;
        }
        synchronized (c.class) {
            int iH = h(bitmap);
            d0.n("CleverTap.ImageCache: image size: " + iH + "KB. Available mem: " + d() + "KB.");
            if (iH > d()) {
                d0.n("CleverTap.ImageCache: insufficient memory to add image: " + str);
                return false;
            }
            c.put(str, bitmap);
            d0.n("CleverTap.ImageCache: added image for key: " + str);
            return true;
        }
    }

    private static void c() {
        synchronized (c.class) {
            if (j()) {
                d0.n("CTInAppNotification.ImageCache: cache is empty, removing it");
                c = null;
            }
        }
    }

    private static int d() {
        int size;
        synchronized (c.class) {
            size = c == null ? 0 : f2612b - c.size();
        }
        return size;
    }

    public static Bitmap e(String str) {
        synchronized (c.class) {
            Bitmap bitmap = null;
            try {
                if (str == null) {
                    return null;
                }
                if (c != null) {
                    bitmap = c.get(str);
                }
                return bitmap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Bitmap f(String str) {
        LruCache<String, Bitmap> lruCache;
        if (str == null || (lruCache = c) == null) {
            return null;
        }
        return lruCache.get(str);
    }

    private static File g(String str) {
        MessageDigest messageDigest = f2613e;
        if (messageDigest == null) {
            return null;
        }
        return new File(d, "CT_IMAGE_" + Base64.encodeToString(messageDigest.digest(str.getBytes()), 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(Bitmap bitmap) {
        return bitmap.getByteCount() / 1024;
    }

    public static void i() {
        synchronized (c.class) {
            if (c == null) {
                d0.n("CleverTap.ImageCache: init with max device memory: " + a + "KB and allocated cache size: " + f2612b + "KB");
                try {
                    c = new a(f2612b);
                } catch (Throwable th) {
                    d0.q("CleverTap.ImageCache: unable to initialize cache: ", th.getCause());
                }
            }
        }
    }

    private static boolean j() {
        boolean z;
        synchronized (c.class) {
            z = c.size() <= 0;
        }
        return z;
    }

    public static void k(String str, boolean z) {
        synchronized (c.class) {
            if (z) {
                l(str);
            }
            if (c == null) {
                return;
            }
            c.remove(str);
            d0.n("CleverTap.ImageCache: removed image for key: " + str);
            c();
        }
    }

    private static void l(String str) {
        File fileG = g(str);
        if (fileG == null || !fileG.exists()) {
            return;
        }
        fileG.delete();
    }
}
