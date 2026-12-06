package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: StreamBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class x implements com.bumptech.glide.load.g<InputStream, Bitmap> {
    private final l a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.y.b f2383b;

    /* JADX INFO: compiled from: StreamBitmapDecoder.java */
    static class a implements l.b {
        private final v a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.p.d f2384b;

        a(v vVar, com.bumptech.glide.p.d dVar) {
            this.a = vVar;
            this.f2384b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l.b
        public void a(com.bumptech.glide.load.engine.y.e eVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f2384b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                eVar.c(bitmap);
                throw iOExceptionA;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.l.b
        public void b() {
            this.a.b();
        }
    }

    public x(l lVar, com.bumptech.glide.load.engine.y.b bVar) {
        this.a = lVar;
        this.f2383b = bVar;
    }

    @Override // com.bumptech.glide.load.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.t<Bitmap> b(InputStream inputStream, int i, int i2, com.bumptech.glide.load.f fVar) throws IOException {
        v vVar;
        boolean z;
        if (inputStream instanceof v) {
            vVar = (v) inputStream;
            z = false;
        } else {
            vVar = new v(inputStream, this.f2383b);
            z = true;
        }
        com.bumptech.glide.p.d dVarB = com.bumptech.glide.p.d.b(vVar);
        try {
            return this.a.g(new com.bumptech.glide.p.h(dVarB), i, i2, fVar, new a(vVar, dVarB));
        } finally {
            dVarB.c();
            if (z) {
                vVar.c();
            }
        }
    }

    @Override // com.bumptech.glide.load.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, com.bumptech.glide.load.f fVar) {
        return this.a.p(inputStream);
    }
}
