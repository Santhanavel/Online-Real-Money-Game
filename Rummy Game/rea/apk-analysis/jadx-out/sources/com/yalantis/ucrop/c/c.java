package com.yalantis.ucrop.c;

/* JADX INFO: compiled from: ExifInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5545b;
    private int c;

    public c(int i, int i2, int i3) {
        this.a = i;
        this.f5545b = i2;
        this.c = i3;
    }

    public int a() {
        return this.f5545b;
    }

    public int b() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.f5545b == cVar.f5545b && this.c == cVar.c;
    }

    public int hashCode() {
        return (((this.a * 31) + this.f5545b) * 31) + this.c;
    }
}
