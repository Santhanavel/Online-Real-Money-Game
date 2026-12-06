package com.facebook.drawee.backends.pipeline.i.j;

import com.facebook.drawee.backends.pipeline.i.g;
import com.facebook.drawee.backends.pipeline.i.i;

/* JADX INFO: compiled from: ImagePerfImageOriginListener.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements com.facebook.drawee.backends.pipeline.i.b {
    private final i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f2719b;

    public b(i iVar, g gVar) {
        this.a = iVar;
        this.f2719b = gVar;
    }

    @Override // com.facebook.drawee.backends.pipeline.i.b
    public void a(String str, int i, boolean z, String str2) {
        this.a.p(i);
        this.a.y(str2);
        this.f2719b.b(this.a, 1);
    }
}
