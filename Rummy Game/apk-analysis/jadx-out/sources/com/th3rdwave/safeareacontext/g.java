package com.th3rdwave.safeareacontext;

import java.util.EnumSet;

/* JADX INFO: compiled from: SafeAreaViewLocalData.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {
    private a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SafeAreaViewMode f5331b;
    private EnumSet<SafeAreaViewEdges> c;

    public g(a aVar, SafeAreaViewMode safeAreaViewMode, EnumSet<SafeAreaViewEdges> enumSet) {
        this.a = aVar;
        this.f5331b = safeAreaViewMode;
        this.c = enumSet;
    }

    public EnumSet<SafeAreaViewEdges> a() {
        return this.c;
    }

    public a b() {
        return this.a;
    }

    public SafeAreaViewMode c() {
        return this.f5331b;
    }
}
