package com.google.firebase.perf.g;

import java.util.Locale;

/* JADX INFO: compiled from: AndroidLogger.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static volatile a c;
    private final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4827b;

    public a(c cVar) {
        this.f4827b = false;
        this.a = cVar == null ? c.c() : cVar;
    }

    public static a e() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    public void a(String str) {
        if (this.f4827b) {
            this.a.a(str);
        }
    }

    public void b(String str, Object... objArr) {
        if (this.f4827b) {
            this.a.a(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void c(String str) {
        if (this.f4827b) {
            this.a.b(str);
        }
    }

    public void d(String str, Object... objArr) {
        if (this.f4827b) {
            this.a.b(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void f(String str) {
        if (this.f4827b) {
            this.a.d(str);
        }
    }

    public void g(String str, Object... objArr) {
        if (this.f4827b) {
            this.a.d(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public boolean h() {
        return this.f4827b;
    }

    public void i(boolean z) {
        this.f4827b = z;
    }

    public void j(String str) {
        if (this.f4827b) {
            this.a.e(str);
        }
    }

    public void k(String str, Object... objArr) {
        if (this.f4827b) {
            this.a.e(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    private a() {
        this(null);
    }
}
