package com.airbnb.lottie.model;

/* JADX INFO: compiled from: Marker.java */
/* JADX INFO: loaded from: classes.dex */
public class g {
    private static String d = "\r";
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2065b;
    public final float c;

    public g(String str, float f, float f3) {
        this.a = str;
        this.c = f3;
        this.f2065b = f;
    }

    public boolean a(String str) {
        if (this.a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.a.endsWith(d)) {
            String str2 = this.a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
