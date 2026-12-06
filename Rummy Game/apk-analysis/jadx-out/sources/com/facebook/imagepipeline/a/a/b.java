package com.facebook.imagepipeline.a.a;

import com.facebook.imagepipeline.b.f;
import com.facebook.imagepipeline.cache.i;
import java.util.concurrent.ExecutorService;
import p1.b.d.b.d;

/* JADX INFO: compiled from: AnimatedFactoryProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f2769b;

    public static a a(f fVar, com.facebook.imagepipeline.c.f fVar2, i<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> iVar, boolean z, ExecutorService executorService) {
        if (!a) {
            try {
                f2769b = (a) Class.forName("com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl").getConstructor(f.class, com.facebook.imagepipeline.c.f.class, i.class, Boolean.TYPE, d.class).newInstance(fVar, fVar2, iVar, Boolean.valueOf(z), executorService);
            } catch (Throwable unused) {
            }
            if (f2769b != null) {
                a = true;
            }
        }
        return f2769b;
    }
}
