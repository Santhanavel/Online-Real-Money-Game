package com.facebook.imagepipeline.k;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Build;
import java.io.OutputStream;

/* JADX INFO: compiled from: SimpleImageTranscoder.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements c {
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2853b;

    public g(boolean z, int i) {
        this.a = z;
        this.f2853b = i;
    }

    private static Bitmap.CompressFormat e(p1.b.h.c cVar) {
        if (cVar == null) {
            return Bitmap.CompressFormat.JPEG;
        }
        if (cVar == p1.b.h.b.a) {
            return Bitmap.CompressFormat.JPEG;
        }
        if (cVar == p1.b.h.b.f6939b) {
            return Bitmap.CompressFormat.PNG;
        }
        return (Build.VERSION.SDK_INT < 14 || !p1.b.h.b.a(cVar)) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP;
    }

    private int f(com.facebook.imagepipeline.image.d dVar, com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.common.d dVar2) {
        if (this.a) {
            return a.b(eVar, dVar2, dVar, this.f2853b);
        }
        return 1;
    }

    @Override // com.facebook.imagepipeline.k.c
    public String a() {
        return "SimpleImageTranscoder";
    }

    @Override // com.facebook.imagepipeline.k.c
    public boolean b(com.facebook.imagepipeline.image.d dVar, com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.common.d dVar2) {
        if (eVar == null) {
            eVar = com.facebook.imagepipeline.common.e.a();
        }
        return this.a && a.b(eVar, dVar2, dVar, this.f2853b) > 1;
    }

    @Override // com.facebook.imagepipeline.k.c
    public b c(com.facebook.imagepipeline.image.d dVar, OutputStream outputStream, com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.common.d dVar2, p1.b.h.c cVar, Integer num) throws Throwable {
        Bitmap bitmapCreateBitmap;
        Throwable th;
        OutOfMemoryError e2;
        Integer num2 = num == null ? 85 : num;
        com.facebook.imagepipeline.common.e eVarA = eVar == null ? com.facebook.imagepipeline.common.e.a() : eVar;
        int iF = f(dVar, eVarA, dVar2);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = iF;
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(dVar.y(), null, options);
            if (bitmapDecodeStream == null) {
                p1.b.d.d.a.i("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                return new b(2);
            }
            Matrix matrixG = e.g(dVar, eVarA);
            if (matrixG != null) {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrixG, false);
                } catch (OutOfMemoryError e3) {
                    e2 = e3;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    p1.b.d.d.a.j("SimpleImageTranscoder", "Out-Of-Memory during transcode", e2);
                    b bVar = new b(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return bVar;
                } catch (Throwable th2) {
                    th = th2;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    throw th;
                }
            } else {
                bitmapCreateBitmap = bitmapDecodeStream;
            }
            try {
                try {
                    bitmapCreateBitmap.compress(e(cVar), num2.intValue(), outputStream);
                    b bVar2 = new b(iF > 1 ? 0 : 1);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return bVar2;
                } catch (OutOfMemoryError e4) {
                    e2 = e4;
                    p1.b.d.d.a.j("SimpleImageTranscoder", "Out-Of-Memory during transcode", e2);
                    b bVar3 = new b(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return bVar3;
                }
            } catch (Throwable th3) {
                th = th3;
                bitmapCreateBitmap.recycle();
                bitmapDecodeStream.recycle();
                throw th;
            }
        } catch (OutOfMemoryError e5) {
            p1.b.d.d.a.j("SimpleImageTranscoder", "Out-Of-Memory during transcode", e5);
            return new b(2);
        }
    }

    @Override // com.facebook.imagepipeline.k.c
    public boolean d(p1.b.h.c cVar) {
        return cVar == p1.b.h.b.k || cVar == p1.b.h.b.a;
    }
}
