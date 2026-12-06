package com.bumptech.glide.load.j;

import android.net.Uri;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: GlideUrl.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements com.bumptech.glide.load.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f2318b;
    private final URL c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2319e;
    private URL f;
    private volatile byte[] g;
    private int h;

    public g(URL url) {
        this(url, h.a);
    }

    private byte[] d() {
        if (this.g == null) {
            this.g = c().getBytes(com.bumptech.glide.load.c.a);
        }
        return this.g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f2319e)) {
            String string = this.d;
            if (TextUtils.isEmpty(string)) {
                URL url = this.c;
                com.bumptech.glide.p.j.d(url);
                string = url.toString();
            }
            this.f2319e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f2319e;
    }

    private URL g() throws MalformedURLException {
        if (this.f == null) {
            this.f = new URL(f());
        }
        return this.f;
    }

    @Override // com.bumptech.glide.load.c
    public void a(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        URL url = this.c;
        com.bumptech.glide.p.j.d(url);
        return url.toString();
    }

    public Map<String, String> e() {
        return this.f2318b.a();
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return c().equals(gVar.c()) && this.f2318b.equals(gVar.f2318b);
    }

    public String h() {
        return f();
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = (iHashCode * 31) + this.f2318b.hashCode();
        }
        return this.h;
    }

    public URL i() throws MalformedURLException {
        return g();
    }

    public String toString() {
        return c();
    }

    public g(String str) {
        this(str, h.a);
    }

    public g(URL url, h hVar) {
        com.bumptech.glide.p.j.d(url);
        this.c = url;
        this.d = null;
        com.bumptech.glide.p.j.d(hVar);
        this.f2318b = hVar;
    }

    public g(String str, h hVar) {
        this.c = null;
        com.bumptech.glide.p.j.b(str);
        this.d = str;
        com.bumptech.glide.p.j.d(hVar);
        this.f2318b = hVar;
    }
}
