package com.facebook.drawee.components;

/* JADX INFO: compiled from: RetryManager.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2724b;
    private int c;

    public c() {
        a();
    }

    public void a() {
        this.a = false;
        this.f2724b = 4;
        c();
    }

    public void b() {
        this.c++;
    }

    public void c() {
        this.c = 0;
    }

    public void d(boolean z) {
        this.a = z;
    }

    public boolean e() {
        return this.a && this.c < this.f2724b;
    }
}
