package com.airbnb.lottie.model;

/* JADX INFO: loaded from: classes.dex */
public class DocumentData {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2032b;
    public final float c;
    public final Justification d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2033e;
    public final float f;
    public final float g;
    public final int h;
    public final int i;
    public final float j;
    public final boolean k;

    public enum Justification {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData(String str, String str2, float f, Justification justification, int i, float f3, float f4, int i2, int i3, float f5, boolean z) {
        this.a = str;
        this.f2032b = str2;
        this.c = f;
        this.d = justification;
        this.f2033e = i;
        this.f = f3;
        this.g = f4;
        this.h = i2;
        this.i = i3;
        this.j = f5;
        this.k = z;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.a.hashCode() * 31) + this.f2032b.hashCode()) * 31) + this.c)) * 31) + this.d.ordinal()) * 31) + this.f2033e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.h;
    }
}
