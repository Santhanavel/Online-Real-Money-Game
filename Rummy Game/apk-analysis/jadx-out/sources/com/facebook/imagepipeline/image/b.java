package com.facebook.imagepipeline.image;

import java.io.Closeable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CloseableImage.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Closeable, f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f2846b = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded"));
    private Map<String, Object> a = new HashMap();

    public h c() {
        return g.d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract int f();

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        p1.b.d.d.a.H("CloseableImage", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public boolean g() {
        return false;
    }

    @Override // com.facebook.imagepipeline.image.e
    public Map<String, Object> getExtras() {
        return this.a;
    }

    public abstract boolean isClosed();

    public void l(String str, Object obj) {
        if (f2846b.contains(str)) {
            this.a.put(str, obj);
        }
    }

    public void m(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        for (String str : f2846b) {
            Object obj = map.get(str);
            if (obj != null) {
                this.a.put(str, obj);
            }
        }
    }
}
