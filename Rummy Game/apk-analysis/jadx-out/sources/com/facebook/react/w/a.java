package com.facebook.react.w;

import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: HeadlessJsTaskConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WritableMap f3210b;
    private final long c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f3211e;

    public a(String str, WritableMap writableMap, long j, boolean z) {
        this(str, writableMap, j, z, e.a);
    }

    WritableMap a() {
        return this.f3210b;
    }

    d b() {
        return this.f3211e;
    }

    String c() {
        return this.a;
    }

    long d() {
        return this.c;
    }

    boolean e() {
        return this.d;
    }

    public a(String str, WritableMap writableMap, long j, boolean z, d dVar) {
        this.a = str;
        this.f3210b = writableMap;
        this.c = j;
        this.d = z;
        this.f3211e = dVar;
    }

    public a(a aVar) {
        this.a = aVar.a;
        this.f3210b = aVar.f3210b.copy();
        this.c = aVar.c;
        this.d = aVar.d;
        d dVar = aVar.f3211e;
        if (dVar != null) {
            dVar.copy();
            this.f3211e = dVar;
        } else {
            this.f3211e = null;
        }
    }
}
