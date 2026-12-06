package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.facebook.imagepipeline.request.ImageRequest;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LocalVideoThumbnailProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class g0 implements n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f2900b;

    /* JADX INFO: compiled from: LocalVideoThumbnailProducer.java */
    class a extends v0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
        final /* synthetic */ q0 f;
        final /* synthetic */ o0 g;
        final /* synthetic */ ImageRequest h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar, q0 q0Var, o0 o0Var, String str, q0 q0Var2, o0 o0Var2, ImageRequest imageRequest) {
            super(lVar, q0Var, o0Var, str);
            this.f = q0Var2;
            this.g = o0Var2;
            this.h = imageRequest;
        }

        @Override // com.facebook.imagepipeline.producers.v0, p1.b.d.b.e
        protected void e(Exception exc) {
            super.e(exc);
            this.f.c(this.g, "VideoThumbnailProducer", false);
            this.g.n("local");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p1.b.d.b.e
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar) {
            com.facebook.common.references.a.g(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.v0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map<String, String> i(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar) {
            return p1.b.d.c.g.of("createdThumbnail", String.valueOf(aVar != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p1.b.d.b.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public com.facebook.common.references.a<com.facebook.imagepipeline.image.b> c() throws Exception {
            String strI;
            try {
                strI = g0.this.i(this.h);
            } catch (IllegalArgumentException unused) {
                strI = null;
            }
            Bitmap bitmapCreateVideoThumbnail = strI != null ? ThumbnailUtils.createVideoThumbnail(strI, g0.g(this.h)) : g0.h(g0.this.f2900b, this.h.r());
            if (bitmapCreateVideoThumbnail == null) {
                return null;
            }
            com.facebook.imagepipeline.image.c cVar = new com.facebook.imagepipeline.image.c(bitmapCreateVideoThumbnail, com.facebook.imagepipeline.b.h.b(), com.facebook.imagepipeline.image.g.d, 0);
            this.g.d("image_format", "thumbnail");
            cVar.m(this.g.getExtras());
            return com.facebook.common.references.a.x(cVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.v0, p1.b.d.b.e
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void f(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar) {
            super.f(aVar);
            this.f.c(this.g, "VideoThumbnailProducer", aVar != null);
            this.g.n("local");
        }
    }

    /* JADX INFO: compiled from: LocalVideoThumbnailProducer.java */
    class b extends e {
        final /* synthetic */ v0 a;

        b(g0 g0Var, v0 v0Var) {
            this.a = v0Var;
        }

        @Override // com.facebook.imagepipeline.producers.p0
        public void a() {
            this.a.a();
        }
    }

    public g0(Executor executor, ContentResolver contentResolver) {
        this.a = executor;
        this.f2900b = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(ImageRequest imageRequest) {
        return (imageRequest.j() > 96 || imageRequest.i() > 96) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap h(ContentResolver contentResolver, Uri uri) {
        if (Build.VERSION.SDK_INT >= 10) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                return mediaMetadataRetriever.getFrameAtTime(-1L);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String i(ImageRequest imageRequest) {
        Uri uri;
        String str;
        String[] strArr;
        Uri uriR = imageRequest.r();
        if (com.facebook.common.util.d.j(uriR)) {
            return imageRequest.q().getPath();
        }
        if (com.facebook.common.util.d.i(uriR)) {
            if (Build.VERSION.SDK_INT < 19 || !"com.android.providers.media.documents".equals(uriR.getAuthority())) {
                uri = uriR;
                str = null;
                strArr = null;
            } else {
                String documentId = DocumentsContract.getDocumentId(uriR);
                str = "_id=?";
                uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                strArr = new String[]{documentId.split(Constants.COLON_SEPARATOR)[1]};
            }
            Cursor cursorQuery = this.f2900b.query(uri, new String[]{"_data"}, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        return cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            }
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var) {
        q0 q0VarO = o0Var.o();
        ImageRequest imageRequestE = o0Var.e();
        o0Var.i("local", "video");
        a aVar = new a(lVar, q0VarO, o0Var, "VideoThumbnailProducer", q0VarO, o0Var, imageRequestE);
        o0Var.f(new b(this, aVar));
        this.a.execute(aVar);
    }
}
