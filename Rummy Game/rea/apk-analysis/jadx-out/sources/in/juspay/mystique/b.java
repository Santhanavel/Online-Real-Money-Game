package in.juspay.mystique;

import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f5733b;
    private LruCache<String, Bitmap> a;

    private b() {
        a(50);
    }

    public void a(int i) {
        this.a = new LruCache<>(i);
    }

    public static b a() {
        if (f5733b == null) {
            f5733b = new b();
        }
        return f5733b;
    }

    public void a(String str, Bitmap bitmap) {
        this.a.put(str, bitmap);
    }

    public Bitmap a(String str) {
        return this.a.get(str);
    }
}
