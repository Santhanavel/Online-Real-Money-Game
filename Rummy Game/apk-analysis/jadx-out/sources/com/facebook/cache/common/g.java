package com.facebook.cache.common;

import android.net.Uri;
import p1.b.d.c.k;

/* JADX INFO: compiled from: SimpleCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements b {
    final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f2677b;

    public g(String str) {
        this(str, false);
    }

    @Override // com.facebook.cache.common.b
    public boolean a(Uri uri) {
        return this.a.contains(uri.toString());
    }

    @Override // com.facebook.cache.common.b
    public boolean b() {
        return this.f2677b;
    }

    @Override // com.facebook.cache.common.b
    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            return this.a.equals(((g) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }

    public g(String str, boolean z) {
        k.g(str);
        this.a = str;
        this.f2677b = z;
    }
}
