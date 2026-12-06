package com.facebook.drawee.backends.pipeline.h;

/* JADX INFO: compiled from: DebugOverlayImageOriginListener.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements com.facebook.drawee.backends.pipeline.i.b {
    private int a = 1;

    @Override // com.facebook.drawee.backends.pipeline.i.b
    public void a(String str, int i, boolean z, String str2) {
        this.a = i;
    }

    public int b() {
        return this.a;
    }
}
