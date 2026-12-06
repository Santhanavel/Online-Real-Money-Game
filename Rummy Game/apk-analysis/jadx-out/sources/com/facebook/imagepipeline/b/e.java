package com.facebook.imagepipeline.b;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import com.facebook.common.memory.PooledByteBuffer;

/* JADX INFO: compiled from: HoneycombBitmapFactory.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(11)
public class e extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2772e = "e";
    private final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.platform.d f2773b;
    private final com.facebook.imagepipeline.c.a c;
    private boolean d;

    public e(b bVar, com.facebook.imagepipeline.platform.d dVar, com.facebook.imagepipeline.c.a aVar) {
        this.a = bVar;
        this.f2773b = dVar;
        this.c = aVar;
    }

    private com.facebook.common.references.a<Bitmap> e(int i, int i2, Bitmap.Config config) {
        return this.c.c(Bitmap.createBitmap(i, i2, config), h.b());
    }

    @Override // com.facebook.imagepipeline.b.f
    @TargetApi(12)
    public com.facebook.common.references.a<Bitmap> d(int i, int i2, Bitmap.Config config) throws Throwable {
        if (this.d) {
            return e(i, i2, config);
        }
        com.facebook.common.references.a<PooledByteBuffer> aVarA = this.a.a((short) i, (short) i2);
        try {
            com.facebook.imagepipeline.image.d dVar = new com.facebook.imagepipeline.image.d(aVarA);
            dVar.y0(p1.b.h.b.a);
            try {
                com.facebook.common.references.a<Bitmap> aVarB = this.f2773b.b(dVar, config, null, aVarA.l().size());
                if (aVarB.l().isMutable()) {
                    aVarB.l().setHasAlpha(true);
                    aVarB.l().eraseColor(0);
                    com.facebook.imagepipeline.image.d.c(dVar);
                    aVarA.close();
                    return aVarB;
                }
                com.facebook.common.references.a.g(aVarB);
                this.d = true;
                p1.b.d.d.a.K(f2772e, "Immutable bitmap returned by decoder");
                com.facebook.common.references.a<Bitmap> aVarE = e(i, i2, config);
                com.facebook.imagepipeline.image.d.c(dVar);
                aVarA.close();
                return aVarE;
            } catch (Throwable th) {
                com.facebook.imagepipeline.image.d.c(dVar);
                throw th;
            }
        } catch (Throwable th2) {
            aVarA.close();
            throw th2;
        }
    }
}
