package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.NetworkInfo;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: NetworkRequestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
class n extends t {
    private final Downloader a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f5210b;

    /* JADX INFO: compiled from: NetworkRequestHandler.java */
    static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    public n(Downloader downloader, v vVar) {
        this.a = downloader;
        this.f5210b = vVar;
    }

    @Override // com.squareup.picasso.t
    public boolean c(r rVar) {
        String scheme = rVar.d.getScheme();
        return "http".equals(scheme) || "https".equals(scheme);
    }

    @Override // com.squareup.picasso.t
    int e() {
        return 2;
    }

    @Override // com.squareup.picasso.t
    public t.a f(r rVar, int i) throws IOException {
        Downloader.a aVarA = this.a.a(rVar.d, rVar.c);
        if (aVarA == null) {
            return null;
        }
        Picasso.LoadedFrom loadedFrom = aVarA.c ? Picasso.LoadedFrom.DISK : Picasso.LoadedFrom.NETWORK;
        Bitmap bitmapA = aVarA.a();
        if (bitmapA != null) {
            return new t.a(bitmapA, loadedFrom);
        }
        InputStream inputStreamC = aVarA.c();
        if (inputStreamC == null) {
            return null;
        }
        if (loadedFrom == Picasso.LoadedFrom.DISK && aVarA.b() == 0) {
            b0.e(inputStreamC);
            throw new a("Received response with 0 content-length header.");
        }
        if (loadedFrom == Picasso.LoadedFrom.NETWORK && aVarA.b() > 0) {
            this.f5210b.f(aVarA.b());
        }
        return new t.a(inputStreamC, loadedFrom);
    }

    @Override // com.squareup.picasso.t
    boolean h(boolean z, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    @Override // com.squareup.picasso.t
    boolean i() {
        return true;
    }
}
