package com.facebook.imagepipeline.common;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import p1.b.d.c.j;

/* JADX INFO: compiled from: ImageDecodeOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final b m = b().a();
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2833b;
    public final boolean c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2834e;
    public final boolean f;
    public final Bitmap.Config g;
    public final Bitmap.Config h;
    public final com.facebook.imagepipeline.decoder.b i;
    public final com.facebook.imagepipeline.l.a j;
    public final ColorSpace k;
    private final boolean l;

    public b(c cVar) {
        this.a = cVar.l();
        this.f2833b = cVar.k();
        this.c = cVar.h();
        this.d = cVar.m();
        this.f2834e = cVar.g();
        this.f = cVar.j();
        this.g = cVar.c();
        this.h = cVar.b();
        this.i = cVar.f();
        this.j = cVar.d();
        this.k = cVar.e();
        this.l = cVar.i();
    }

    public static b a() {
        return m;
    }

    public static c b() {
        return new c();
    }

    protected j.b c() {
        j.b bVarC = j.c(this);
        bVarC.a("minDecodeIntervalMs", this.a);
        bVarC.a("maxDimensionPx", this.f2833b);
        bVarC.c("decodePreviewFrame", this.c);
        bVarC.c("useLastFrameForPreview", this.d);
        bVarC.c("decodeAllFrames", this.f2834e);
        bVarC.c("forceStaticImage", this.f);
        bVarC.b("bitmapConfigName", this.g.name());
        bVarC.b("animatedBitmapConfigName", this.h.name());
        bVarC.b("customImageDecoder", this.i);
        bVarC.b("bitmapTransformation", this.j);
        bVarC.b("colorSpace", this.k);
        return bVarC;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.a != bVar.a || this.f2833b != bVar.f2833b || this.c != bVar.c || this.d != bVar.d || this.f2834e != bVar.f2834e || this.f != bVar.f) {
            return false;
        }
        if (this.l || this.g == bVar.g) {
            return (this.l || this.h == bVar.h) && this.i == bVar.i && this.j == bVar.j && this.k == bVar.k;
        }
        return false;
    }

    public int hashCode() {
        int iOrdinal = (((((((((this.a * 31) + this.f2833b) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f2834e ? 1 : 0)) * 31) + (this.f ? 1 : 0);
        if (!this.l) {
            iOrdinal = (iOrdinal * 31) + this.g.ordinal();
        }
        if (!this.l) {
            int i = iOrdinal * 31;
            Bitmap.Config config = this.h;
            iOrdinal = i + (config != null ? config.ordinal() : 0);
        }
        int i2 = iOrdinal * 31;
        com.facebook.imagepipeline.decoder.b bVar = this.i;
        int iHashCode = (i2 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        com.facebook.imagepipeline.l.a aVar = this.j;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        ColorSpace colorSpace = this.k;
        return iHashCode2 + (colorSpace != null ? colorSpace.hashCode() : 0);
    }

    public String toString() {
        return "ImageDecodeOptions{" + c().toString() + "}";
    }
}
