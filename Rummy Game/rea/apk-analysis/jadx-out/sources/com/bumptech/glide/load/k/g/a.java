package com.bumptech.glide.load.k.g;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.p.k;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: ByteBufferGifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements com.bumptech.glide.load.g<ByteBuffer, c> {
    private static final C0135a f = new C0135a();
    private static final b g = new b();
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ImageHeaderParser> f2344b;
    private final b c;
    private final C0135a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.k.g.b f2345e;

    /* JADX INFO: renamed from: com.bumptech.glide.load.k.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class C0135a {
        C0135a() {
        }

        com.bumptech.glide.k.a a(com.bumptech.glide.k.a.InterfaceC0117a interfaceC0117a, com.bumptech.glide.k.c cVar, ByteBuffer byteBuffer, int i) {
            return new com.bumptech.glide.k.e(interfaceC0117a, cVar, byteBuffer, i);
        }
    }

    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class b {
        private final Queue<com.bumptech.glide.k.d> a = k.f(0);

        b() {
        }

        synchronized com.bumptech.glide.k.d a(ByteBuffer byteBuffer) {
            com.bumptech.glide.k.d dVarPoll;
            dVarPoll = this.a.poll();
            if (dVarPoll == null) {
                dVarPoll = new com.bumptech.glide.k.d();
            }
            dVarPoll.p(byteBuffer);
            return dVarPoll;
        }

        synchronized void b(com.bumptech.glide.k.d dVar) {
            dVar.a();
            this.a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.y.e eVar, com.bumptech.glide.load.engine.y.b bVar) {
        this(context, list, eVar, bVar, g, f);
    }

    private e c(ByteBuffer byteBuffer, int i, int i2, com.bumptech.glide.k.d dVar, com.bumptech.glide.load.f fVar) {
        long jB = com.bumptech.glide.p.f.b();
        try {
            com.bumptech.glide.k.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = fVar.c(i.a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                com.bumptech.glide.k.a aVarA = this.d.a(this.f2345e, cVarC, byteBuffer, e(cVarC, i, i2));
                aVarA.e(config);
                aVarA.b();
                Bitmap bitmapA = aVarA.a();
                if (bitmapA == null) {
                    return null;
                }
                return new e(new c(this.a, aVarA, com.bumptech.glide.load.k.c.c(), i, i2, bitmapA));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + com.bumptech.glide.p.f.a(jB));
            }
        }
    }

    private static int e(com.bumptech.glide.k.c cVar, int i, int i2) {
        int iMin = Math.min(cVar.a() / i2, cVar.d() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // com.bumptech.glide.load.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e b(ByteBuffer byteBuffer, int i, int i2, com.bumptech.glide.load.f fVar) {
        com.bumptech.glide.k.d dVarA = this.c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, dVarA, fVar);
        } finally {
            this.c.b(dVarA);
        }
    }

    @Override // com.bumptech.glide.load.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, com.bumptech.glide.load.f fVar) throws IOException {
        return !((Boolean) fVar.c(i.f2353b)).booleanValue() && com.bumptech.glide.load.b.f(this.f2344b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.y.e eVar, com.bumptech.glide.load.engine.y.b bVar, b bVar2, C0135a c0135a) {
        this.a = context.getApplicationContext();
        this.f2344b = list;
        this.d = c0135a;
        this.f2345e = new com.bumptech.glide.load.k.g.b(eVar, bVar);
        this.c = bVar2;
    }
}
