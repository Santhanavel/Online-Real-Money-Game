package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import androidx.core.util.f;
import com.facebook.imagepipeline.b.h;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p1.b.d.c.k;

/* JADX INFO: compiled from: DefaultDecoder.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(11)
public abstract class b implements d {
    private static final Class<?> d = b.class;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f2885e = {-1, -39};
    private final com.facebook.imagepipeline.memory.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PreverificationHelper f2886b;
    final f<ByteBuffer> c;

    public b(com.facebook.imagepipeline.memory.d dVar, int i, f fVar) {
        this.f2886b = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
        this.a = dVar;
        this.c = fVar;
        for (int i2 = 0; i2 < i; i2++) {
            this.c.a(ByteBuffer.allocate(16384));
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    private com.facebook.common.references.a<Bitmap> d(InputStream inputStream, BitmapFactory.Options options, Rect rect, ColorSpace colorSpace) {
        Bitmap bitmap;
        Bitmap bitmapDecodeStream;
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        PreverificationHelper preverificationHelper;
        k.g(inputStream);
        int i = options.outWidth;
        int iHeight = options.outHeight;
        ?? r0 = i;
        if (rect != null) {
            int iWidth = rect.width() / options.inSampleSize;
            iHeight = rect.height() / options.inSampleSize;
            r0 = iWidth;
        }
        boolean z = Build.VERSION.SDK_INT >= 26 && (preverificationHelper = this.f2886b) != null && preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig);
        BitmapRegionDecoder bitmapRegionDecoder = 0;
        if (rect == null && z) {
            options.inMutable = false;
            bitmap = 0;
        } else {
            if (rect != null && z) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmap2 = this.a.get(e(r0, iHeight, options));
            bitmap = bitmap2;
            if (bitmap2 == null) {
                throw new NullPointerException("BitmapPool.get returned null");
            }
        }
        options.inBitmap = bitmap;
        if (Build.VERSION.SDK_INT >= 26) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
        ByteBuffer byteBufferB = this.c.b();
        if (byteBufferB == null) {
            byteBufferB = ByteBuffer.allocate(16384);
        }
        try {
            try {
                try {
                    options.inTempStorage = byteBufferB.array();
                    if (Build.VERSION.SDK_INT < 19 || rect == null) {
                        bitmapDecodeStream = null;
                    } else {
                        try {
                            if (bitmap != 0) {
                                try {
                                    bitmap.reconfigure(r0, iHeight, options.inPreferredConfig);
                                    bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStream, true);
                                    try {
                                        bitmapDecodeStream = bitmapRegionDecoderNewInstance.decodeRegion(rect, options);
                                        if (bitmapRegionDecoderNewInstance != null) {
                                            bitmapRegionDecoderNewInstance.recycle();
                                        }
                                    } catch (IOException unused) {
                                        p1.b.d.d.a.g(d, "Could not decode region %s, decoding full bitmap instead.", rect);
                                        if (bitmapRegionDecoderNewInstance != null) {
                                            bitmapRegionDecoderNewInstance.recycle();
                                        }
                                        bitmapDecodeStream = null;
                                    }
                                } catch (IOException unused2) {
                                    bitmapRegionDecoderNewInstance = null;
                                } catch (Throwable th) {
                                    th = th;
                                    if (bitmapRegionDecoder != 0) {
                                        bitmapRegionDecoder.recycle();
                                    }
                                    throw th;
                                }
                            } else {
                                bitmapDecodeStream = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bitmapRegionDecoder = r0;
                        }
                    }
                    if (bitmapDecodeStream == null) {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    }
                    this.c.a(byteBufferB);
                    if (bitmap == 0 || bitmap == bitmapDecodeStream) {
                        return com.facebook.common.references.a.z(bitmapDecodeStream, this.a);
                    }
                    this.a.a(bitmap);
                    bitmapDecodeStream.recycle();
                    throw new IllegalStateException();
                } catch (Throwable th3) {
                    this.c.a(byteBufferB);
                    throw th3;
                }
            } catch (RuntimeException e2) {
                if (bitmap != 0) {
                    this.a.a(bitmap);
                }
                throw e2;
            }
        } catch (IllegalArgumentException e3) {
            if (bitmap != 0) {
                this.a.a(bitmap);
            }
            try {
                inputStream.reset();
                Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStream);
                if (bitmapDecodeStream2 == null) {
                    throw e3;
                }
                com.facebook.common.references.a<Bitmap> aVarZ = com.facebook.common.references.a.z(bitmapDecodeStream2, h.b());
                this.c.a(byteBufferB);
                return aVarZ;
            } catch (IOException unused3) {
                throw e3;
            }
        }
    }

    private static BitmapFactory.Options f(com.facebook.imagepipeline.image.d dVar, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = dVar.E();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(dVar.y(), null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            throw new IllegalArgumentException();
        }
        options.inJustDecodeBounds = false;
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inMutable = true;
        return options;
    }

    @Override // com.facebook.imagepipeline.platform.d
    public com.facebook.common.references.a<Bitmap> a(com.facebook.imagepipeline.image.d dVar, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsF = f(dVar, config);
        boolean z = optionsF.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            InputStream inputStreamY = dVar.y();
            k.g(inputStreamY);
            return d(inputStreamY, optionsF, rect, colorSpace);
        } catch (RuntimeException e2) {
            if (z) {
                return a(dVar, Bitmap.Config.ARGB_8888, rect, colorSpace);
            }
            throw e2;
        }
    }

    @Override // com.facebook.imagepipeline.platform.d
    public com.facebook.common.references.a<Bitmap> b(com.facebook.imagepipeline.image.d dVar, Bitmap.Config config, Rect rect, int i) {
        return c(dVar, config, rect, i, null);
    }

    @Override // com.facebook.imagepipeline.platform.d
    public com.facebook.common.references.a<Bitmap> c(com.facebook.imagepipeline.image.d dVar, Bitmap.Config config, Rect rect, int i, ColorSpace colorSpace) {
        boolean zL = dVar.L(i);
        BitmapFactory.Options optionsF = f(dVar, config);
        InputStream inputStreamY = dVar.y();
        k.g(inputStreamY);
        if (dVar.F() > i) {
            inputStreamY = new p1.b.d.f.a(inputStreamY, i);
        }
        if (!zL) {
            inputStreamY = new p1.b.d.f.b(inputStreamY, f2885e);
        }
        boolean z = optionsF.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            try {
                com.facebook.common.references.a<Bitmap> aVarD = d(inputStreamY, optionsF, rect, colorSpace);
                try {
                    inputStreamY.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return aVarD;
            } catch (RuntimeException e3) {
                if (!z) {
                    throw e3;
                }
                com.facebook.common.references.a<Bitmap> aVarC = c(dVar, Bitmap.Config.ARGB_8888, rect, i, colorSpace);
                try {
                    inputStreamY.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                return aVarC;
            }
        } catch (Throwable th) {
            try {
                inputStreamY.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            throw th;
        }
    }

    public abstract int e(int i, int i2, BitmapFactory.Options options);
}
