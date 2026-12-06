package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.l.l;
import com.bumptech.glide.l.p;
import com.bumptech.glide.l.q;
import com.dylanvann.fastimage.GlideRequests;

/* JADX INFO: compiled from: GeneratedRequestManagerFactory.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements p.b {
    a() {
    }

    @Override // com.bumptech.glide.l.p.b
    public h a(c cVar, l lVar, q qVar, Context context) {
        return new GlideRequests(cVar, lVar, qVar, context);
    }
}
