package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class LocalExifThumbnailProducer implements c1<com.facebook.imagepipeline.image.d> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.common.memory.g f2889b;
    private final ContentResolver c;

    @com.facebook.soloader.d
    private class Api24Utils {
        private Api24Utils(LocalExifThumbnailProducer localExifThumbnailProducer) {
        }

        ExifInterface a(FileDescriptor fileDescriptor) throws IOException {
            if (Build.VERSION.SDK_INT >= 24) {
                return new ExifInterface(fileDescriptor);
            }
            return null;
        }

        /* synthetic */ Api24Utils(LocalExifThumbnailProducer localExifThumbnailProducer, a aVar) {
            this(localExifThumbnailProducer);
        }
    }

    class a extends v0<com.facebook.imagepipeline.image.d> {
        final /* synthetic */ ImageRequest f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar, q0 q0Var, o0 o0Var, String str, ImageRequest imageRequest) {
            super(lVar, q0Var, o0Var, str);
            this.f = imageRequest;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p1.b.d.b.e
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(com.facebook.imagepipeline.image.d dVar) {
            com.facebook.imagepipeline.image.d.c(dVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.v0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map<String, String> i(com.facebook.imagepipeline.image.d dVar) {
            return p1.b.d.c.g.of("createdThumbnail", Boolean.toString(dVar != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p1.b.d.b.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public com.facebook.imagepipeline.image.d c() throws Exception {
            ExifInterface exifInterfaceG = LocalExifThumbnailProducer.this.g(this.f.r());
            if (exifInterfaceG == null || !exifInterfaceG.hasThumbnail()) {
                return null;
            }
            byte[] thumbnail = exifInterfaceG.getThumbnail();
            p1.b.d.c.k.g(thumbnail);
            return LocalExifThumbnailProducer.this.e(LocalExifThumbnailProducer.this.f2889b.b(thumbnail), exifInterfaceG);
        }
    }

    class b extends e {
        final /* synthetic */ v0 a;

        b(LocalExifThumbnailProducer localExifThumbnailProducer, v0 v0Var) {
            this.a = v0Var;
        }

        @Override // com.facebook.imagepipeline.producers.p0
        public void a() {
            this.a.a();
        }
    }

    public LocalExifThumbnailProducer(Executor executor, com.facebook.common.memory.g gVar, ContentResolver contentResolver) {
        this.a = executor;
        this.f2889b = gVar;
        this.c = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.facebook.imagepipeline.image.d e(PooledByteBuffer pooledByteBuffer, ExifInterface exifInterface) {
        Pair<Integer, Integer> pairA = com.facebook.imageutils.a.a(new com.facebook.common.memory.h(pooledByteBuffer));
        int iH = h(exifInterface);
        int iIntValue = pairA != null ? ((Integer) pairA.first).intValue() : -1;
        int iIntValue2 = pairA != null ? ((Integer) pairA.second).intValue() : -1;
        com.facebook.common.references.a aVarX = com.facebook.common.references.a.x(pooledByteBuffer);
        try {
            com.facebook.imagepipeline.image.d dVar = new com.facebook.imagepipeline.image.d((com.facebook.common.references.a<PooledByteBuffer>) aVarX);
            com.facebook.common.references.a.g(aVarX);
            dVar.y0(p1.b.h.b.a);
            dVar.z0(iH);
            dVar.F0(iIntValue);
            dVar.x0(iIntValue2);
            return dVar;
        } catch (Throwable th) {
            com.facebook.common.references.a.g(aVarX);
            throw th;
        }
    }

    private int h(ExifInterface exifInterface) {
        String attribute = exifInterface.getAttribute("Orientation");
        p1.b.d.c.k.g(attribute);
        return com.facebook.imageutils.c.a(Integer.parseInt(attribute));
    }

    @Override // com.facebook.imagepipeline.producers.c1
    public boolean a(com.facebook.imagepipeline.common.d dVar) {
        return d1.b(512, 512, dVar);
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        q0 q0VarO = o0Var.o();
        ImageRequest imageRequestE = o0Var.e();
        o0Var.i("local", "exif");
        a aVar = new a(lVar, q0VarO, o0Var, "LocalExifThumbnailProducer", imageRequestE);
        o0Var.f(new b(this, aVar));
        this.a.execute(aVar);
    }

    boolean f(String str) throws IOException {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.canRead();
    }

    ExifInterface g(Uri uri) throws Throwable {
        String strB = com.facebook.common.util.d.b(this.c, uri);
        a aVar = null;
        if (strB == null) {
            return null;
        }
        try {
            if (f(strB)) {
                return new ExifInterface(strB);
            }
            AssetFileDescriptor assetFileDescriptorA = com.facebook.common.util.d.a(this.c, uri);
            if (assetFileDescriptorA != null && Build.VERSION.SDK_INT >= 24) {
                ExifInterface exifInterfaceA = new Api24Utils(this, aVar).a(assetFileDescriptorA.getFileDescriptor());
                assetFileDescriptorA.close();
                return exifInterfaceA;
            }
            return null;
        } catch (IOException unused) {
        } catch (StackOverflowError unused2) {
            p1.b.d.d.a.e(LocalExifThumbnailProducer.class, "StackOverflowError in ExifInterface constructor");
        }
    }
}
