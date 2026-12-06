package com.bumptech.glide.load.engine.y;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: AttributeStrategy.java */
/* JADX INFO: loaded from: classes.dex */
class c implements l {
    private final b a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h<a, Bitmap> f2290b = new h<>();

    /* JADX INFO: compiled from: AttributeStrategy.java */
    static class a implements m {
        private final b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2291b;
        private int c;
        private Bitmap.Config d;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // com.bumptech.glide.load.engine.y.m
        public void a() {
            this.a.c(this);
        }

        public void b(int i, int i2, Bitmap.Config config) {
            this.f2291b = i;
            this.c = i2;
            this.d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2291b == aVar.f2291b && this.c == aVar.c && this.d == aVar.d;
        }

        public int hashCode() {
            int i = ((this.f2291b * 31) + this.c) * 31;
            Bitmap.Config config = this.d;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return c.g(this.f2291b, this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: AttributeStrategy.java */
    static class b extends d<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.y.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i, int i2, Bitmap.Config config) {
            a aVarB = b();
            aVarB.b(i, i2, config);
            return aVarB;
        }
    }

    c() {
    }

    static String g(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    private static String h(Bitmap bitmap) {
        return g(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.y.l
    public Bitmap a() {
        return this.f2290b.f();
    }

    @Override // com.bumptech.glide.load.engine.y.l
    public String b(int i, int i2, Bitmap.Config config) {
        return g(i, i2, config);
    }

    @Override // com.bumptech.glide.load.engine.y.l
    public void c(Bitmap bitmap) {
        this.f2290b.d(this.a.e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.engine.y.l
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return this.f2290b.a(this.a.e(i, i2, config));
    }

    @Override // com.bumptech.glide.load.engine.y.l
    public int e(Bitmap bitmap) {
        return com.bumptech.glide.p.k.h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.y.l
    public String f(Bitmap bitmap) {
        return h(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f2290b;
    }
}
