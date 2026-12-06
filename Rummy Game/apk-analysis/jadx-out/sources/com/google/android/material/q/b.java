package com.google.android.material.q;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: AdjustedCornerSize.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {
    private final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4208b;

    public b(float f, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).a;
            f += ((b) cVar).f4208b;
        }
        this.a = cVar;
        this.f4208b = f;
    }

    @Override // com.google.android.material.q.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.f4208b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a.equals(bVar.a) && this.f4208b == bVar.f4208b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.f4208b)});
    }
}
