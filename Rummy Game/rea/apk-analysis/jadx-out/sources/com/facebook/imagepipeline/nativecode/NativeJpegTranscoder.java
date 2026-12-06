package com.facebook.imagepipeline.nativecode;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p1.b.d.c.k;

/* JADX INFO: loaded from: classes.dex */
@p1.b.d.c.d
public class NativeJpegTranscoder implements com.facebook.imagepipeline.k.c {
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2883b;
    private boolean c;

    public NativeJpegTranscoder(boolean z, int i, boolean z2, boolean z3) {
        this.a = z;
        this.f2883b = i;
        this.c = z2;
        if (z3) {
            d.a();
        }
    }

    public static void e(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException {
        d.a();
        k.b(Boolean.valueOf(i2 >= 1));
        k.b(Boolean.valueOf(i2 <= 16));
        k.b(Boolean.valueOf(i3 >= 0));
        k.b(Boolean.valueOf(i3 <= 100));
        k.b(Boolean.valueOf(com.facebook.imagepipeline.k.e.j(i)));
        k.c((i2 == 8 && i == 0) ? false : true, "no transformation requested");
        k.g(inputStream);
        k.g(outputStream);
        nativeTranscodeJpeg(inputStream, outputStream, i, i2, i3);
    }

    public static void f(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException {
        d.a();
        k.b(Boolean.valueOf(i2 >= 1));
        k.b(Boolean.valueOf(i2 <= 16));
        k.b(Boolean.valueOf(i3 >= 0));
        k.b(Boolean.valueOf(i3 <= 100));
        k.b(Boolean.valueOf(com.facebook.imagepipeline.k.e.i(i)));
        k.c((i2 == 8 && i == 1) ? false : true, "no transformation requested");
        k.g(inputStream);
        k.g(outputStream);
        nativeTranscodeJpegWithExifOrientation(inputStream, outputStream, i, i2, i3);
    }

    @p1.b.d.c.d
    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    @p1.b.d.c.d
    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    @Override // com.facebook.imagepipeline.k.c
    public String a() {
        return "NativeJpegTranscoder";
    }

    @Override // com.facebook.imagepipeline.k.c
    public boolean b(com.facebook.imagepipeline.image.d dVar, com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.common.d dVar2) {
        if (eVar == null) {
            eVar = com.facebook.imagepipeline.common.e.a();
        }
        return com.facebook.imagepipeline.k.e.f(eVar, dVar2, dVar, this.a) < 8;
    }

    @Override // com.facebook.imagepipeline.k.c
    public com.facebook.imagepipeline.k.b c(com.facebook.imagepipeline.image.d dVar, OutputStream outputStream, com.facebook.imagepipeline.common.e eVar, com.facebook.imagepipeline.common.d dVar2, p1.b.h.c cVar, Integer num) throws IOException {
        if (num == null) {
            num = 85;
        }
        if (eVar == null) {
            eVar = com.facebook.imagepipeline.common.e.a();
        }
        int iB = com.facebook.imagepipeline.k.a.b(eVar, dVar2, dVar, this.f2883b);
        try {
            int iF = com.facebook.imagepipeline.k.e.f(eVar, dVar2, dVar, this.a);
            int iA = com.facebook.imagepipeline.k.e.a(iB);
            if (this.c) {
                iF = iA;
            }
            InputStream inputStreamY = dVar.y();
            if (com.facebook.imagepipeline.k.e.a.contains(Integer.valueOf(dVar.p()))) {
                int iD = com.facebook.imagepipeline.k.e.d(eVar, dVar);
                k.h(inputStreamY, "Cannot transcode from null input stream!");
                f(inputStreamY, outputStream, iD, iF, num.intValue());
            } else {
                int iE = com.facebook.imagepipeline.k.e.e(eVar, dVar);
                k.h(inputStreamY, "Cannot transcode from null input stream!");
                e(inputStreamY, outputStream, iE, iF, num.intValue());
            }
            p1.b.d.c.b.b(inputStreamY);
            return new com.facebook.imagepipeline.k.b(iB != 1 ? 0 : 1);
        } catch (Throwable th) {
            p1.b.d.c.b.b(null);
            throw th;
        }
    }

    @Override // com.facebook.imagepipeline.k.c
    public boolean d(p1.b.h.c cVar) {
        return cVar == p1.b.h.b.a;
    }
}
