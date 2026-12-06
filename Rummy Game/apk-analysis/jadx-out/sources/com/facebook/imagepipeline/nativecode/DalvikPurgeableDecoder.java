package com.facebook.imagepipeline.nativecode;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.common.TooManyBitmapsException;
import java.util.Locale;
import p1.b.d.c.k;
import p1.b.d.c.p;

/* JADX INFO: loaded from: classes.dex */
@p1.b.d.c.d
public abstract class DalvikPurgeableDecoder implements com.facebook.imagepipeline.platform.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final byte[] f2882b;
    private final com.facebook.imagepipeline.memory.b a = com.facebook.imagepipeline.memory.c.a();

    @com.facebook.soloader.d
    private static class OreoUtils {
        private OreoUtils() {
        }

        @TargetApi(26)
        static void a(BitmapFactory.Options options, ColorSpace colorSpace) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
    }

    static {
        a.a();
        f2882b = new byte[]{-1, -39};
    }

    protected DalvikPurgeableDecoder() {
    }

    public static boolean f(com.facebook.common.references.a<PooledByteBuffer> aVar, int i) {
        PooledByteBuffer pooledByteBufferL = aVar.l();
        return i >= 2 && pooledByteBufferL.d(i + (-2)) == -1 && pooledByteBufferL.d(i - 1) == -39;
    }

    public static BitmapFactory.Options g(int i, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i;
        if (Build.VERSION.SDK_INT >= 11) {
            options.inMutable = true;
        }
        return options;
    }

    @p1.b.d.c.d
    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // com.facebook.imagepipeline.platform.d
    public com.facebook.common.references.a<Bitmap> a(com.facebook.imagepipeline.image.d dVar, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsG = g(dVar.E(), config);
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(optionsG, colorSpace);
        }
        com.facebook.common.references.a<PooledByteBuffer> aVarG = dVar.g();
        k.g(aVarG);
        try {
            return h(d(aVarG, optionsG));
        } finally {
            com.facebook.common.references.a.g(aVarG);
        }
    }

    @Override // com.facebook.imagepipeline.platform.d
    public com.facebook.common.references.a<Bitmap> b(com.facebook.imagepipeline.image.d dVar, Bitmap.Config config, Rect rect, int i) {
        return c(dVar, config, rect, i, null);
    }

    @Override // com.facebook.imagepipeline.platform.d
    public com.facebook.common.references.a<Bitmap> c(com.facebook.imagepipeline.image.d dVar, Bitmap.Config config, Rect rect, int i, ColorSpace colorSpace) {
        BitmapFactory.Options optionsG = g(dVar.E(), config);
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(optionsG, colorSpace);
        }
        com.facebook.common.references.a<PooledByteBuffer> aVarG = dVar.g();
        k.g(aVarG);
        try {
            return h(e(aVarG, i, optionsG));
        } finally {
            com.facebook.common.references.a.g(aVarG);
        }
    }

    protected abstract Bitmap d(com.facebook.common.references.a<PooledByteBuffer> aVar, BitmapFactory.Options options);

    protected abstract Bitmap e(com.facebook.common.references.a<PooledByteBuffer> aVar, int i, BitmapFactory.Options options);

    public com.facebook.common.references.a<Bitmap> h(Bitmap bitmap) throws Throwable {
        k.g(bitmap);
        try {
            nativePinBitmap(bitmap);
            if (this.a.g(bitmap)) {
                return com.facebook.common.references.a.z(bitmap, this.a.e());
            }
            int iE = com.facebook.imageutils.a.e(bitmap);
            bitmap.recycle();
            throw new TooManyBitmapsException(String.format(Locale.US, "Attempted to pin a bitmap of size %d bytes. The current pool count is %d, the current pool size is %d bytes. The current pool max count is %d, the current pool max size is %d bytes.", Integer.valueOf(iE), Integer.valueOf(this.a.b()), Long.valueOf(this.a.f()), Integer.valueOf(this.a.c()), Integer.valueOf(this.a.d())));
        } catch (Exception e2) {
            bitmap.recycle();
            p.a(e2);
            throw null;
        }
    }
}
