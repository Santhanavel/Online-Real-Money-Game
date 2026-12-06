package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
class MediaStoreRequestHandler extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f5187b = {"orientation"};

    enum PicassoKind {
        MICRO(3, 96, 96),
        MINI(1, 512, 384),
        FULL(2, -1, -1);

        final int androidKind;
        final int height;
        final int width;

        PicassoKind(int i, int i2, int i3) {
            this.androidKind = i;
            this.width = i2;
            this.height = i3;
        }
    }

    MediaStoreRequestHandler(Context context) {
        super(context);
    }

    static int k(ContentResolver contentResolver, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, f5187b, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                return cursorQuery.getInt(0);
            }
            return 0;
        } catch (RuntimeException unused) {
            return 0;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    static PicassoKind l(int i, int i2) {
        PicassoKind picassoKind = PicassoKind.MICRO;
        if (i <= picassoKind.width && i2 <= picassoKind.height) {
            return picassoKind;
        }
        PicassoKind picassoKind2 = PicassoKind.MINI;
        return (i > picassoKind2.width || i2 > picassoKind2.height) ? PicassoKind.FULL : picassoKind2;
    }

    @Override // com.squareup.picasso.g, com.squareup.picasso.t
    public boolean c(r rVar) {
        Uri uri = rVar.d;
        return "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    @Override // com.squareup.picasso.g, com.squareup.picasso.t
    public t.a f(r rVar, int i) throws IOException {
        Bitmap thumbnail;
        ContentResolver contentResolver = this.a.getContentResolver();
        int iK = k(contentResolver, rVar.d);
        String type = contentResolver.getType(rVar.d);
        boolean z = type != null && type.startsWith("video/");
        if (rVar.c()) {
            PicassoKind picassoKindL = l(rVar.h, rVar.i);
            if (!z && picassoKindL == PicassoKind.FULL) {
                return new t.a(null, j(rVar), Picasso.LoadedFrom.DISK, iK);
            }
            long id = ContentUris.parseId(rVar.d);
            BitmapFactory.Options optionsD = t.d(rVar);
            optionsD.inJustDecodeBounds = true;
            t.a(rVar.h, rVar.i, picassoKindL.width, picassoKindL.height, optionsD, rVar);
            if (z) {
                thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, picassoKindL == PicassoKind.FULL ? 1 : picassoKindL.androidKind, optionsD);
            } else {
                thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, picassoKindL.androidKind, optionsD);
            }
            if (thumbnail != null) {
                return new t.a(thumbnail, null, Picasso.LoadedFrom.DISK, iK);
            }
        }
        return new t.a(null, j(rVar), Picasso.LoadedFrom.DISK, iK);
    }
}
