package com.facebook.imagepipeline.cache;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;

/* JADX INFO: compiled from: BitmapMemoryCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements com.facebook.cache.common.b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.common.d f2811b;
    private final com.facebook.imagepipeline.common.e c;
    private final com.facebook.imagepipeline.common.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.facebook.cache.common.b f2812e;
    private final String f;
    private final int g;
    private final Object h;

    public b(String str, com.facebook.imagepipeline.common.d dVar, com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.common.b bVar, com.facebook.cache.common.b bVar2, String str2, Object obj) {
        p1.b.d.c.k.g(str);
        this.a = str;
        this.f2811b = dVar;
        this.c = eVar;
        this.d = bVar;
        this.f2812e = bVar2;
        this.f = str2;
        this.g = com.facebook.common.util.a.d(Integer.valueOf(str.hashCode()), Integer.valueOf(dVar != null ? dVar.hashCode() : 0), Integer.valueOf(eVar.hashCode()), this.d, this.f2812e, str2);
        this.h = obj;
        RealtimeSinceBootClock.get().now();
    }

    @Override // com.facebook.cache.common.b
    public boolean a(Uri uri) {
        return c().contains(uri.toString());
    }

    @Override // com.facebook.cache.common.b
    public boolean b() {
        return false;
    }

    @Override // com.facebook.cache.common.b
    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.g == bVar.g && this.a.equals(bVar.a) && p1.b.d.c.j.a(this.f2811b, bVar.f2811b) && p1.b.d.c.j.a(this.c, bVar.c) && p1.b.d.c.j.a(this.d, bVar.d) && p1.b.d.c.j.a(this.f2812e, bVar.f2812e) && p1.b.d.c.j.a(this.f, bVar.f);
    }

    public int hashCode() {
        return this.g;
    }

    public String toString() {
        return String.format(null, "%s_%s_%s_%s_%s_%s_%d", this.a, this.f2811b, this.c, this.d, this.f2812e, this.f, Integer.valueOf(this.g));
    }
}
