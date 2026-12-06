package com.squareup.picasso;

import android.content.Context;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ContentStreamRequestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
class g extends t {
    final Context a;

    g(Context context) {
        this.a = context;
    }

    @Override // com.squareup.picasso.t
    public boolean c(r rVar) {
        return "content".equals(rVar.d.getScheme());
    }

    @Override // com.squareup.picasso.t
    public t.a f(r rVar, int i) throws IOException {
        return new t.a(j(rVar), Picasso.LoadedFrom.DISK);
    }

    InputStream j(r rVar) throws FileNotFoundException {
        return this.a.getContentResolver().openInputStream(rVar.d);
    }
}
