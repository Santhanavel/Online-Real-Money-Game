package com.facebook.drawee.d;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: compiled from: GenericDraweeView.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends c<com.facebook.drawee.generic.a> {
    public d(Context context, com.facebook.drawee.generic.a aVar) {
        super(context);
        setHierarchy(aVar);
    }

    protected void inflateHierarchy(Context context, AttributeSet attributeSet) throws Throwable {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("GenericDraweeView#inflateHierarchy");
        }
        com.facebook.drawee.generic.b bVarD = com.facebook.drawee.generic.c.d(context, attributeSet);
        setAspectRatio(bVarD.f());
        setHierarchy(bVarD.a());
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    public d(Context context) throws Throwable {
        super(context);
        inflateHierarchy(context, null);
    }

    public d(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        inflateHierarchy(context, attributeSet);
    }

    public d(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        inflateHierarchy(context, attributeSet);
    }

    @TargetApi(21)
    public d(Context context, AttributeSet attributeSet, int i, int i2) throws Throwable {
        super(context, attributeSet, i, i2);
        inflateHierarchy(context, attributeSet);
    }
}
