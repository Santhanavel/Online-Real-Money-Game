package com.yalantis.ucrop.c;

import android.graphics.RectF;

/* JADX INFO: compiled from: ImageState.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    private RectF a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RectF f5546b;
    private float c;
    private float d;

    public d(RectF rectF, RectF rectF2, float f, float f3) {
        this.a = rectF;
        this.f5546b = rectF2;
        this.c = f;
        this.d = f3;
    }

    public RectF a() {
        return this.a;
    }

    public float b() {
        return this.d;
    }

    public RectF c() {
        return this.f5546b;
    }

    public float d() {
        return this.c;
    }
}
