package com.facebook.drawee.d;

import android.net.Uri;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import p1.b.d.c.n;

/* JADX INFO: compiled from: SimpleDraweeView.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends d {
    private AbstractDraweeControllerBuilder a;

    public static void a(n<? extends AbstractDraweeControllerBuilder> nVar) {
    }

    public void b(int i, Object obj) {
        c(com.facebook.common.util.d.d(i), obj);
    }

    public void c(Uri uri, Object obj) {
        AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = this.a;
        abstractDraweeControllerBuilder.A(obj);
        com.facebook.drawee.c.d dVarA = abstractDraweeControllerBuilder.a(uri);
        dVarA.b(getController());
        setController(dVarA.F());
    }

    public void d(String str, Object obj) {
        c(str != null ? Uri.parse(str) : null, obj);
    }

    protected AbstractDraweeControllerBuilder getControllerBuilder() {
        return this.a;
    }

    public void setActualImageResource(int i) {
        b(i, null);
    }

    public void setImageRequest(ImageRequest imageRequest) {
        AbstractDraweeControllerBuilder abstractDraweeControllerBuilder = this.a;
        abstractDraweeControllerBuilder.C(imageRequest);
        abstractDraweeControllerBuilder.E(getController());
        setController(abstractDraweeControllerBuilder.F());
    }

    @Override // com.facebook.drawee.d.c, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
    }

    @Override // com.facebook.drawee.d.c, android.widget.ImageView
    public void setImageURI(Uri uri) {
        c(uri, null);
    }

    public void setImageURI(String str) {
        d(str, null);
    }
}
