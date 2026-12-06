package com.facebook.react.modules.network;

import android.content.Context;
import java.io.File;
import java.util.concurrent.TimeUnit;
import okhttp3.c0;

/* JADX INFO: compiled from: OkHttpClientProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static c0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f f3085b;

    public static c0 a() {
        f fVar = f3085b;
        return fVar != null ? fVar.a() : c().c();
    }

    public static c0 b(Context context) {
        f fVar = f3085b;
        return fVar != null ? fVar.a() : d(context).c();
    }

    public static c0.a c() {
        c0.a aVar = new c0.a();
        aVar.e(0L, TimeUnit.MILLISECONDS);
        aVar.T(0L, TimeUnit.MILLISECONDS);
        aVar.X(0L, TimeUnit.MILLISECONDS);
        aVar.h(new l());
        return aVar;
    }

    public static c0.a d(Context context) {
        return e(context, 10485760);
    }

    public static c0.a e(Context context, int i) {
        c0.a aVarC = c();
        if (i == 0) {
            return aVarC;
        }
        aVarC.d(new okhttp3.d(new File(context.getCacheDir(), "http-cache"), i));
        return aVarC;
    }

    public static c0 f() {
        if (a == null) {
            a = a();
        }
        return a;
    }
}
