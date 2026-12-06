package com.dylanvann.fastimage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.c;
import com.bumptech.glide.h;
import com.bumptech.glide.l.l;
import com.bumptech.glide.l.q;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.g;
import java.io.File;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class GlideRequests extends h {
    public GlideRequests(c cVar, l lVar, q qVar, Context context) {
        super(cVar, lVar, qVar, context);
    }

    @Override // com.bumptech.glide.h
    public /* bridge */ /* synthetic */ h addDefaultRequestListener(f fVar) {
        return addDefaultRequestListener((f<Object>) fVar);
    }

    @Override // com.bumptech.glide.h
    protected void setRequestOptions(g gVar) {
        if (gVar instanceof GlideOptions) {
            super.setRequestOptions(gVar);
        } else {
            super.setRequestOptions(new GlideOptions().apply((com.bumptech.glide.request.a<?>) gVar));
        }
    }

    @Override // com.bumptech.glide.h
    public GlideRequests addDefaultRequestListener(f<Object> fVar) {
        return (GlideRequests) super.addDefaultRequestListener(fVar);
    }

    @Override // com.bumptech.glide.h
    public synchronized GlideRequests applyDefaultRequestOptions(g gVar) {
        return (GlideRequests) super.applyDefaultRequestOptions(gVar);
    }

    @Override // com.bumptech.glide.h
    public <ResourceType> GlideRequest<ResourceType> as(Class<ResourceType> cls) {
        return new GlideRequest<>(this.glide, this, cls, this.context);
    }

    @Override // com.bumptech.glide.h
    public GlideRequest<Bitmap> asBitmap() {
        return (GlideRequest) super.asBitmap();
    }

    @Override // com.bumptech.glide.h
    public GlideRequest<Drawable> asDrawable() {
        return (GlideRequest) super.asDrawable();
    }

    @Override // com.bumptech.glide.h
    public GlideRequest<File> asFile() {
        return (GlideRequest) super.asFile();
    }

    @Override // com.bumptech.glide.h
    public GlideRequest<com.bumptech.glide.load.k.g.c> asGif() {
        return (GlideRequest) super.asGif();
    }

    @Override // com.bumptech.glide.h
    public GlideRequest<File> download(Object obj) {
        return (GlideRequest) super.download(obj);
    }

    @Override // com.bumptech.glide.h
    public GlideRequest<File> downloadOnly() {
        return (GlideRequest) super.downloadOnly();
    }

    @Override // com.bumptech.glide.h
    public synchronized GlideRequests setDefaultRequestOptions(g gVar) {
        return (GlideRequests) super.setDefaultRequestOptions(gVar);
    }

    @Override // com.bumptech.glide.h
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo10load(Bitmap bitmap) {
        return (GlideRequest) super.mo10load(bitmap);
    }

    @Override // com.bumptech.glide.h
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo11load(Drawable drawable) {
        return (GlideRequest) super.mo11load(drawable);
    }

    @Override // com.bumptech.glide.h
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo16load(String str) {
        return (GlideRequest) super.mo16load(str);
    }

    @Override // com.bumptech.glide.h
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo12load(Uri uri) {
        return (GlideRequest) super.mo12load(uri);
    }

    @Override // com.bumptech.glide.h
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo13load(File file) {
        return (GlideRequest) super.mo13load(file);
    }

    @Override // com.bumptech.glide.h
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo14load(Integer num) {
        return (GlideRequest) super.mo14load(num);
    }

    @Override // com.bumptech.glide.h
    @Deprecated
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo17load(URL url) {
        return (GlideRequest) super.mo17load(url);
    }

    @Override // com.bumptech.glide.h
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo18load(byte[] bArr) {
        return (GlideRequest) super.mo18load(bArr);
    }

    @Override // com.bumptech.glide.h
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo15load(Object obj) {
        return (GlideRequest) super.mo15load(obj);
    }
}
