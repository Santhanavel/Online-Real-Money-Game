package com.facebook.imagepipeline.decoder;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.image.g;
import com.facebook.imagepipeline.image.h;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: DefaultImageDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {
    private final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f2841b;
    private final com.facebook.imagepipeline.platform.d c;
    private final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<p1.b.h.c, b> f2842e;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.decoder.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultImageDecoder.java */
    class C0174a implements b {
        C0174a() {
        }

        @Override // com.facebook.imagepipeline.decoder.b
        public com.facebook.imagepipeline.image.b a(com.facebook.imagepipeline.image.d dVar, int i, h hVar, com.facebook.imagepipeline.common.b bVar) {
            p1.b.h.c cVarX = dVar.x();
            if (cVarX == p1.b.h.b.a) {
                return a.this.d(dVar, i, hVar, bVar);
            }
            if (cVarX == p1.b.h.b.c) {
                return a.this.c(dVar, i, hVar, bVar);
            }
            if (cVarX == p1.b.h.b.j) {
                return a.this.b(dVar, i, hVar, bVar);
            }
            if (cVarX != p1.b.h.c.f6941b) {
                return a.this.e(dVar, bVar);
            }
            throw new DecodeException("unknown image format", dVar);
        }
    }

    public a(b bVar, b bVar2, com.facebook.imagepipeline.platform.d dVar) {
        this(bVar, bVar2, dVar, null);
    }

    @Override // com.facebook.imagepipeline.decoder.b
    public com.facebook.imagepipeline.image.b a(com.facebook.imagepipeline.image.d dVar, int i, h hVar, com.facebook.imagepipeline.common.b bVar) {
        InputStream inputStreamY;
        b bVar2;
        b bVar3 = bVar.i;
        if (bVar3 != null) {
            return bVar3.a(dVar, i, hVar, bVar);
        }
        p1.b.h.c cVarX = dVar.x();
        if ((cVarX == null || cVarX == p1.b.h.c.f6941b) && (inputStreamY = dVar.y()) != null) {
            cVarX = p1.b.h.d.c(inputStreamY);
            dVar.y0(cVarX);
        }
        Map<p1.b.h.c, b> map = this.f2842e;
        return (map == null || (bVar2 = map.get(cVarX)) == null) ? this.d.a(dVar, i, hVar, bVar) : bVar2.a(dVar, i, hVar, bVar);
    }

    public com.facebook.imagepipeline.image.b b(com.facebook.imagepipeline.image.d dVar, int i, h hVar, com.facebook.imagepipeline.common.b bVar) {
        b bVar2 = this.f2841b;
        if (bVar2 != null) {
            return bVar2.a(dVar, i, hVar, bVar);
        }
        throw new DecodeException("Animated WebP support not set up!", dVar);
    }

    public com.facebook.imagepipeline.image.b c(com.facebook.imagepipeline.image.d dVar, int i, h hVar, com.facebook.imagepipeline.common.b bVar) {
        b bVar2;
        if (dVar.G() == -1 || dVar.w() == -1) {
            throw new DecodeException("image width or height is incorrect", dVar);
        }
        return (bVar.f || (bVar2 = this.a) == null) ? e(dVar, bVar) : bVar2.a(dVar, i, hVar, bVar);
    }

    public com.facebook.imagepipeline.image.c d(com.facebook.imagepipeline.image.d dVar, int i, h hVar, com.facebook.imagepipeline.common.b bVar) {
        com.facebook.common.references.a<Bitmap> aVarC = this.c.c(dVar, bVar.g, null, i, bVar.k);
        try {
            boolean zA = com.facebook.imagepipeline.l.b.a(bVar.j, aVarC);
            com.facebook.imagepipeline.image.c cVar = new com.facebook.imagepipeline.image.c(aVarC, hVar, dVar.D(), dVar.p());
            if (zA) {
                com.facebook.imagepipeline.l.a aVar = bVar.j;
            }
            cVar.l("is_rounded", false);
            return cVar;
        } finally {
            aVarC.close();
        }
    }

    public com.facebook.imagepipeline.image.c e(com.facebook.imagepipeline.image.d dVar, com.facebook.imagepipeline.common.b bVar) {
        com.facebook.common.references.a<Bitmap> aVarA = this.c.a(dVar, bVar.g, null, bVar.k);
        try {
            boolean zA = com.facebook.imagepipeline.l.b.a(bVar.j, aVarA);
            com.facebook.imagepipeline.image.c cVar = new com.facebook.imagepipeline.image.c(aVarA, g.d, dVar.D(), dVar.p());
            if (zA) {
                com.facebook.imagepipeline.l.a aVar = bVar.j;
            }
            cVar.l("is_rounded", false);
            return cVar;
        } finally {
            aVarA.close();
        }
    }

    public a(b bVar, b bVar2, com.facebook.imagepipeline.platform.d dVar, Map<p1.b.h.c, b> map) {
        this.d = new C0174a();
        this.a = bVar;
        this.f2841b = bVar2;
        this.c = dVar;
        this.f2842e = map;
    }
}
