package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: QualifiedResourceFetchProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class s0 extends d0 {
    private final ContentResolver c;

    public s0(Executor executor, com.facebook.common.memory.g gVar, ContentResolver contentResolver) {
        super(executor, gVar);
        this.c = contentResolver;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    protected com.facebook.imagepipeline.image.d d(ImageRequest imageRequest) throws IOException {
        InputStream inputStreamOpenInputStream = this.c.openInputStream(imageRequest.r());
        p1.b.d.c.k.h(inputStreamOpenInputStream, "ContentResolver returned null InputStream");
        return e(inputStreamOpenInputStream, -1);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    protected String f() {
        return "QualifiedResourceFetchProducer";
    }
}
