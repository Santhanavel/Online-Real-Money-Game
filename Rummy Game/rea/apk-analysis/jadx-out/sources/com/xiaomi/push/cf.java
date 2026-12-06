package com.xiaomi.push;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class cf implements Cloneable {
    public static final String a = y.a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f5393b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f263a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ch f264a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f265a = ce.f248a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f266b = true;
    private String c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f5394e;

    public cf(Map<String, Integer> map, int i, String str, ch chVar) {
        a(map, i, str, chVar);
    }

    public static final String a() {
        String str = f5393b;
        if (str != null) {
            return str;
        }
        if (w.m563a()) {
            return "";
        }
        return w.b() ? a : "app.chat.global.xiaomi.net";
    }

    public static final void a(String str) {
        if (l.m439a(r.m444a()) && w.b()) {
            return;
        }
        f5393b = str;
    }

    private void a(Map<String, Integer> map, int i, String str, ch chVar) {
        this.f263a = i;
        this.c = str;
        this.f264a = chVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int m261a() {
        return this.f263a;
    }

    public void a(boolean z) {
        this.f265a = z;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m262a() {
        return this.f265a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo263a() {
        return null;
    }

    public String b() {
        return this.f5394e;
    }

    public void b(String str) {
        this.f5394e = str;
    }

    public String c() {
        if (this.d == null) {
            this.d = a();
        }
        return this.d;
    }

    public void c(String str) {
        this.d = str;
    }
}
