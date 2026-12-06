package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements d {
    final LinkedHashMap<String, Bitmap> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5206b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5207e;
    private int f;
    private int g;

    public l(Context context) {
        this(b0.b(context));
    }

    private void d(int i) {
        while (true) {
            synchronized (this) {
                if (this.c < 0 || (this.a.isEmpty() && this.c != 0)) {
                    break;
                }
                if (this.c > i && !this.a.isEmpty()) {
                    Map.Entry<String, Bitmap> next = this.a.entrySet().iterator().next();
                    String key = next.getKey();
                    Bitmap value = next.getValue();
                    this.a.remove(key);
                    this.c -= b0.k(value);
                    this.f5207e++;
                }
                return;
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    @Override // com.squareup.picasso.d
    public Bitmap a(String str) {
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            Bitmap bitmap = this.a.get(str);
            if (bitmap != null) {
                this.f++;
                return bitmap;
            }
            this.g++;
            return null;
        }
    }

    @Override // com.squareup.picasso.d
    public final synchronized int b() {
        return this.f5206b;
    }

    @Override // com.squareup.picasso.d
    public void c(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        synchronized (this) {
            this.d++;
            this.c += b0.k(bitmap);
            Bitmap bitmapPut = this.a.put(str, bitmap);
            if (bitmapPut != null) {
                this.c -= b0.k(bitmapPut);
            }
        }
        d(this.f5206b);
    }

    @Override // com.squareup.picasso.d
    public final synchronized int size() {
        return this.c;
    }

    public l(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Max size must be positive.");
        }
        this.f5206b = i;
        this.a = new LinkedHashMap<>(0, 0.75f, true);
    }
}
