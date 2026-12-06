package com.airbnb.lottie.model;

import com.airbnb.lottie.model.content.j;
import java.util.List;

/* JADX INFO: compiled from: FontCharacter.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private final List<j> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f2036b;
    private final double c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2037e;

    public c(List<j> list, char c, double d, double d3, String str, String str2) {
        this.a = list;
        this.f2036b = c;
        this.c = d3;
        this.d = str;
        this.f2037e = str2;
    }

    public static int c(char c, String str, String str2) {
        return ((((0 + c) * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<j> a() {
        return this.a;
    }

    public double b() {
        return this.c;
    }

    public int hashCode() {
        return c(this.f2036b, this.f2037e, this.d);
    }
}
