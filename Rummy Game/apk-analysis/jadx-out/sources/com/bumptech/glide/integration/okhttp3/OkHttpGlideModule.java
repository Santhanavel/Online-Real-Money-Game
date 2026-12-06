package com.bumptech.glide.integration.okhttp3;

import android.content.Context;
import com.bumptech.glide.Registry;
import com.bumptech.glide.d;
import com.bumptech.glide.load.j.g;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class OkHttpGlideModule implements com.bumptech.glide.m.b {
    @Override // com.bumptech.glide.m.b
    public void a(Context context, d dVar) {
    }

    @Override // com.bumptech.glide.m.b
    public void b(Context context, com.bumptech.glide.c cVar, Registry registry) {
        registry.r(g.class, InputStream.class, new c.a());
    }
}
