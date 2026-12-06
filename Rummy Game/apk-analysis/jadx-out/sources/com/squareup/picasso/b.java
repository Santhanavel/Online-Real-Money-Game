package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: AssetRequestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
class b extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f5196b = 22;
    private final AssetManager a;

    public b(Context context) {
        this.a = context.getAssets();
    }

    static String j(r rVar) {
        return rVar.d.toString().substring(f5196b);
    }

    @Override // com.squareup.picasso.t
    public boolean c(r rVar) {
        Uri uri = rVar.d;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // com.squareup.picasso.t
    public t.a f(r rVar, int i) throws IOException {
        return new t.a(this.a.open(j(rVar)), Picasso.LoadedFrom.DISK);
    }
}
