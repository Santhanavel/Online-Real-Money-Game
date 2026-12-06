package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LocalContentUriThumbnailFetchProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class c0 extends d0 implements c1<com.facebook.imagepipeline.image.d> {
    private static final Class<?> d = c0.class;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f2894e = {"_id", "_data"};
    private static final String[] f = {"_data"};
    private static final Rect g = new Rect(0, 0, 512, 384);
    private static final Rect h = new Rect(0, 0, 96, 96);
    private final ContentResolver c;

    public c0(Executor executor, com.facebook.common.memory.g gVar, ContentResolver contentResolver) {
        super(executor, gVar);
        this.c = contentResolver;
    }

    private com.facebook.imagepipeline.image.d g(Uri uri, com.facebook.imagepipeline.common.d dVar) throws IOException {
        Cursor cursorQuery;
        com.facebook.imagepipeline.image.d dVarJ;
        if (dVar == null || (cursorQuery = this.c.query(uri, f2894e, null, null, null)) == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst() || (dVarJ = j(dVar, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")))) == null) {
                return null;
            }
            dVarJ.z0(i(cursorQuery.getString(cursorQuery.getColumnIndex("_data"))));
            return dVarJ;
        } finally {
            cursorQuery.close();
        }
    }

    private static int h(String str) {
        if (str == null) {
            return -1;
        }
        return (int) new File(str).length();
    }

    private static int i(String str) {
        if (str != null) {
            try {
                return com.facebook.imageutils.c.a(new ExifInterface(str).getAttributeInt("Orientation", 1));
            } catch (IOException e2) {
                p1.b.d.d.a.h(d, e2, "Unable to retrieve thumbnail rotation for %s", str);
            }
        }
        return 0;
    }

    private com.facebook.imagepipeline.image.d j(com.facebook.imagepipeline.common.d dVar, long j) throws IOException {
        Cursor cursorQueryMiniThumbnail;
        int iK = k(dVar);
        if (iK == 0 || (cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.c, j, iK, f)) == null) {
            return null;
        }
        try {
            if (cursorQueryMiniThumbnail.moveToFirst()) {
                String string = cursorQueryMiniThumbnail.getString(cursorQueryMiniThumbnail.getColumnIndex("_data"));
                p1.b.d.c.k.g(string);
                String str = string;
                if (new File(str).exists()) {
                    return e(new FileInputStream(str), h(str));
                }
            }
            return null;
        } finally {
            cursorQueryMiniThumbnail.close();
        }
    }

    private static int k(com.facebook.imagepipeline.common.d dVar) {
        if (d1.b(h.width(), h.height(), dVar)) {
            return 3;
        }
        return d1.b(g.width(), g.height(), dVar) ? 1 : 0;
    }

    @Override // com.facebook.imagepipeline.producers.c1
    public boolean a(com.facebook.imagepipeline.common.d dVar) {
        return d1.b(g.width(), g.height(), dVar);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    protected com.facebook.imagepipeline.image.d d(ImageRequest imageRequest) throws IOException {
        Uri uriR = imageRequest.r();
        if (com.facebook.common.util.d.g(uriR)) {
            return g(uriR, imageRequest.n());
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    protected String f() {
        return "LocalContentUriThumbnailFetchProducer";
    }
}
