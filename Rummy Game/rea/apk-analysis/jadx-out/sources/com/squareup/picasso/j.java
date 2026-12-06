package com.squareup.picasso;

import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: FileRequestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
class j extends g {
    j(Context context) {
        super(context);
    }

    static int k(Uri uri) throws IOException {
        int attributeInt = new ExifInterface(uri.getPath()).getAttributeInt("Orientation", 1);
        if (attributeInt == 3) {
            return 180;
        }
        if (attributeInt != 6) {
            return attributeInt != 8 ? 0 : 270;
        }
        return 90;
    }

    @Override // com.squareup.picasso.g, com.squareup.picasso.t
    public boolean c(r rVar) {
        return "file".equals(rVar.d.getScheme());
    }

    @Override // com.squareup.picasso.g, com.squareup.picasso.t
    public t.a f(r rVar, int i) throws IOException {
        return new t.a(null, j(rVar), Picasso.LoadedFrom.DISK, k(rVar.d));
    }
}
