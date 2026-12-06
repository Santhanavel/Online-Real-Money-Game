package com.bumptech.glide.integration.okhttp3;

import android.content.Context;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.j.g;
import java.io.InputStream;

/* JADX INFO: compiled from: OkHttpLibraryGlideModule.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends com.bumptech.glide.m.c {
    @Override // com.bumptech.glide.m.c
    public void registerComponents(Context context, com.bumptech.glide.c cVar, Registry registry) {
        registry.r(g.class, InputStream.class, new c.a());
    }
}
