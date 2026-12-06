package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.MemoryFile;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.memory.h;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import p1.b.d.c.k;
import p1.b.d.c.p;

/* JADX INFO: loaded from: classes.dex */
@p1.b.d.c.d
public class GingerbreadPurgeableDecoder extends DalvikPurgeableDecoder {
    private static Method d;
    private final p1.b.d.g.b c = p1.b.d.g.c.i();

    @p1.b.d.c.d
    public GingerbreadPurgeableDecoder() {
    }

    private static MemoryFile i(com.facebook.common.references.a<PooledByteBuffer> aVar, int i, byte[] bArr) throws Throwable {
        OutputStream outputStream;
        p1.b.d.f.a aVar2;
        h hVar = null;
        OutputStream outputStream2 = null;
        MemoryFile memoryFile = new MemoryFile(null, (bArr == null ? 0 : bArr.length) + i);
        memoryFile.allowPurging(false);
        try {
            h hVar2 = new h(aVar.l());
            try {
                aVar2 = new p1.b.d.f.a(hVar2, i);
                try {
                    outputStream2 = memoryFile.getOutputStream();
                    p1.b.d.c.a.a(aVar2, outputStream2);
                    if (bArr != null) {
                        memoryFile.writeBytes(bArr, 0, i, bArr.length);
                    }
                    com.facebook.common.references.a.g(aVar);
                    p1.b.d.c.b.b(hVar2);
                    p1.b.d.c.b.b(aVar2);
                    p1.b.d.c.b.a(outputStream2, true);
                    return memoryFile;
                } catch (Throwable th) {
                    th = th;
                    outputStream = outputStream2;
                    hVar = hVar2;
                    com.facebook.common.references.a.g(aVar);
                    p1.b.d.c.b.b(hVar);
                    p1.b.d.c.b.b(aVar2);
                    p1.b.d.c.b.a(outputStream, true);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
                aVar2 = null;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
            aVar2 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0037  */
    /* JADX WARN: Multi-variable type inference failed */
    private Bitmap j(com.facebook.common.references.a<PooledByteBuffer> aVar, int i, byte[] bArr, BitmapFactory.Options options) throws Throwable {
        MemoryFile memoryFile = 0;
        try {
            try {
                MemoryFile memoryFileI = i(aVar, i, bArr);
                try {
                    FileDescriptor fileDescriptorL = l(memoryFileI);
                    if (this.c == null) {
                        throw new IllegalStateException("WebpBitmapFactory is null");
                    }
                    Bitmap bitmapC = this.c.c(fileDescriptorL, null, options);
                    k.h(bitmapC, "BitmapFactory returned null");
                    Bitmap bitmap = bitmapC;
                    if (memoryFileI != null) {
                        memoryFileI.close();
                    }
                    return bitmap;
                } catch (IOException e2) {
                    e = e2;
                    p.a(e);
                    throw null;
                }
            } catch (Throwable th) {
                th = th;
                memoryFile = aVar;
                if (memoryFile != 0) {
                    memoryFile.close();
                }
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            if (memoryFile != 0) {
                memoryFile.close();
            }
            throw th;
        }
    }

    private synchronized Method k() {
        if (d == null) {
            try {
                d = MemoryFile.class.getDeclaredMethod("getFileDescriptor", new Class[0]);
            } catch (Exception e2) {
                p.a(e2);
                throw null;
            }
        }
        return d;
    }

    private FileDescriptor l(MemoryFile memoryFile) throws Throwable {
        try {
            Object objInvoke = k().invoke(memoryFile, new Object[0]);
            k.g(objInvoke);
            return (FileDescriptor) objInvoke;
        } catch (Exception e2) {
            p.a(e2);
            throw null;
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap d(com.facebook.common.references.a<PooledByteBuffer> aVar, BitmapFactory.Options options) {
        return j(aVar, aVar.l().size(), null, options);
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap e(com.facebook.common.references.a<PooledByteBuffer> aVar, int i, BitmapFactory.Options options) {
        return j(aVar, i, DalvikPurgeableDecoder.f(aVar, i) ? null : DalvikPurgeableDecoder.f2882b, options);
    }
}
