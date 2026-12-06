package com.facebook.react.module.model;

/* JADX INFO: loaded from: classes2.dex */
public class ReactModuleInfo {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3044b;
    private final boolean c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3045e;
    private String f;
    private final boolean g;

    public ReactModuleInfo(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = str;
        this.f = str2;
        this.f3044b = z;
        this.c = z2;
        this.d = z3;
        this.f3045e = z4;
        this.g = z5;
    }

    public boolean a() {
        return this.f3044b;
    }

    public String b() {
        return this.f;
    }

    public boolean c() {
        return this.d;
    }

    public boolean d() {
        return this.f3045e;
    }

    public boolean e() {
        return this.g;
    }

    public String f() {
        return this.a;
    }

    public boolean g() {
        return this.c;
    }
}
