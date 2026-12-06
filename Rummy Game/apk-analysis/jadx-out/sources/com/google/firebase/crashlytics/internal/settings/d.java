package com.google.firebase.crashlytics.internal.settings;

/* JADX INFO: compiled from: Settings.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    public final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4649b;
    public final long c;
    public final double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f4650e;
    public final int f;

    /* JADX INFO: compiled from: Settings.java */
    public static class a {
        public final boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4651b;

        public a(boolean z, boolean z2) {
            this.a = z;
            this.f4651b = z2;
        }
    }

    /* JADX INFO: compiled from: Settings.java */
    public static class b {
        public final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4652b;

        public b(int i, int i2) {
            this.a = i;
            this.f4652b = i2;
        }
    }

    public d(long j, b bVar, a aVar, int i, int i2, double d, double d3, int i3) {
        this.c = j;
        this.a = bVar;
        this.f4649b = aVar;
        this.d = d;
        this.f4650e = d3;
        this.f = i3;
    }

    public boolean a(long j) {
        return this.c < j;
    }
}
