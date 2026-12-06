package com.facebook.drawee.controller;

import android.graphics.drawable.Animatable;

/* JADX INFO: compiled from: BaseControllerListener.java */
/* JADX INFO: loaded from: classes.dex */
public class b<INFO> implements c<INFO> {
    private static final c<Object> a = new b();

    public static <INFO> c<INFO> a() {
        return (c<INFO>) a;
    }

    @Override // com.facebook.drawee.controller.c
    public void onFailure(String str, Throwable th) {
    }

    @Override // com.facebook.drawee.controller.c
    public void onFinalImageSet(String str, INFO info, Animatable animatable) {
    }

    @Override // com.facebook.drawee.controller.c
    public void onIntermediateImageFailed(String str, Throwable th) {
    }

    @Override // com.facebook.drawee.controller.c
    public void onIntermediateImageSet(String str, INFO info) {
    }

    @Override // com.facebook.drawee.controller.c
    public void onRelease(String str) {
    }

    @Override // com.facebook.drawee.controller.c
    public void onSubmit(String str, Object obj) {
    }
}
