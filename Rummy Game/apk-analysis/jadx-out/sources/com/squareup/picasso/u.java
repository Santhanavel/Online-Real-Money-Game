package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;

/* JADX INFO: compiled from: ResourceRequestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
class u extends t {
    private final Context a;

    u(Context context) {
        this.a = context;
    }

    private static Bitmap j(Resources resources, int i, r rVar) {
        BitmapFactory.Options optionsD = t.d(rVar);
        if (t.g(optionsD)) {
            BitmapFactory.decodeResource(resources, i, optionsD);
            t.b(rVar.h, rVar.i, optionsD, rVar);
        }
        return BitmapFactory.decodeResource(resources, i, optionsD);
    }

    @Override // com.squareup.picasso.t
    public boolean c(r rVar) {
        if (rVar.f5214e != 0) {
            return true;
        }
        return "android.resource".equals(rVar.d.getScheme());
    }

    @Override // com.squareup.picasso.t
    public t.a f(r rVar, int i) throws IOException {
        Resources resourcesO = b0.o(this.a, rVar);
        return new t.a(j(resourcesO, b0.n(resourcesO, rVar), rVar), Picasso.LoadedFrom.DISK);
    }
}
