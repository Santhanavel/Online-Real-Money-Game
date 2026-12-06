package com.facebook.drawee.backends.pipeline.i;

/* JADX INFO: compiled from: ImageOriginRequestListener.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends com.facebook.imagepipeline.h.a {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f2709b;

    public c(String str, b bVar) {
        this.f2709b = bVar;
        l(str);
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.producers.r0
    public void e(String str, String str2, boolean z) {
        b bVar = this.f2709b;
        if (bVar != null) {
            bVar.a(this.a, d.a(str2), z, str2);
        }
    }

    public void l(String str) {
        this.a = str;
    }
}
