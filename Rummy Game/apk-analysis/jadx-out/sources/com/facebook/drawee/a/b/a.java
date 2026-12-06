package com.facebook.drawee.a.b;

import android.graphics.drawable.Animatable;

/* JADX INFO: compiled from: ImageLoadingTimeControllerListener.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends com.facebook.drawee.controller.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2698b = -1;
    private long c = -1;
    private b d;

    public a(b bVar) {
        this.d = bVar;
    }

    @Override // com.facebook.drawee.controller.b, com.facebook.drawee.controller.c
    public void onFinalImageSet(String str, Object obj, Animatable animatable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.c = jCurrentTimeMillis;
        b bVar = this.d;
        if (bVar != null) {
            bVar.a(jCurrentTimeMillis - this.f2698b);
        }
    }

    @Override // com.facebook.drawee.controller.b, com.facebook.drawee.controller.c
    public void onSubmit(String str, Object obj) {
        this.f2698b = System.currentTimeMillis();
    }
}
