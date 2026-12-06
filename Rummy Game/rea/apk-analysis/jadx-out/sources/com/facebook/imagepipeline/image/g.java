package com.facebook.imagepipeline.image;

/* JADX INFO: compiled from: ImmutableQualityInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements h {
    public static final h d = d(Integer.MAX_VALUE, true, true);
    int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f2850b;
    boolean c;

    private g(int i, boolean z, boolean z2) {
        this.a = i;
        this.f2850b = z;
        this.c = z2;
    }

    public static h d(int i, boolean z, boolean z2) {
        return new g(i, z, z2);
    }

    @Override // com.facebook.imagepipeline.image.h
    public boolean a() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.image.h
    public boolean b() {
        return this.f2850b;
    }

    @Override // com.facebook.imagepipeline.image.h
    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a == gVar.a && this.f2850b == gVar.f2850b && this.c == gVar.c;
    }

    public int hashCode() {
        return (this.a ^ (this.f2850b ? 4194304 : 0)) ^ (this.c ? 8388608 : 0);
    }
}
