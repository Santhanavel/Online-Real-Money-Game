package com.facebook.imagepipeline.b;

import android.os.Build;
import com.facebook.imagepipeline.memory.c0;

/* JADX INFO: compiled from: PlatformBitmapFactoryProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class g {
    public static f a(c0 c0Var, com.facebook.imagepipeline.platform.d dVar, com.facebook.imagepipeline.c.a aVar) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            return new a(c0Var.b(), aVar);
        }
        return i >= 11 ? new e(new b(c0Var.h()), dVar, aVar) : new c();
    }
}
