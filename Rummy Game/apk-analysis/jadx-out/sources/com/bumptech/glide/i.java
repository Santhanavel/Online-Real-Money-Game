package com.bumptech.glide;

import com.bumptech.glide.i;

/* JADX INFO: compiled from: TransitionOptions.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i<CHILD extends i<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    private com.bumptech.glide.request.k.c<? super TranscodeType> a = com.bumptech.glide.request.k.a.b();

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    final com.bumptech.glide.request.k.c<? super TranscodeType> b() {
        return this.a;
    }
}
