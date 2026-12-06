package com.facebook.imagepipeline.decoder;

import java.io.IOException;
import java.io.InputStream;
import p1.b.d.c.k;
import p1.b.d.c.p;

/* JADX INFO: compiled from: ProgressiveJpegParser.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2843b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2844e;
    private int f;
    private boolean g;
    private final com.facebook.common.memory.a h;

    public e(com.facebook.common.memory.a aVar) {
        k.g(aVar);
        this.h = aVar;
        this.c = 0;
        this.f2843b = 0;
        this.d = 0;
        this.f = 0;
        this.f2844e = 0;
        this.a = 0;
    }

    private boolean a(InputStream inputStream) throws Throwable {
        int i;
        int i2 = this.f2844e;
        while (this.a != 6 && (i = inputStream.read()) != -1) {
            try {
                int i3 = this.c + 1;
                this.c = i3;
                if (this.g) {
                    this.a = 6;
                    this.g = false;
                    return false;
                }
                int i4 = this.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    this.a = 5;
                                } else if (i4 != 5) {
                                    k.i(false);
                                } else {
                                    int i5 = ((this.f2843b << 8) + i) - 2;
                                    com.facebook.common.util.c.a(inputStream, i5);
                                    this.c += i5;
                                    this.a = 2;
                                }
                            } else if (i == 255) {
                                this.a = 3;
                            } else if (i == 0) {
                                this.a = 2;
                            } else if (i == 217) {
                                this.g = true;
                                f(i3 - 2);
                                this.a = 2;
                            } else {
                                if (i == 218) {
                                    f(i3 - 2);
                                }
                                if (b(i)) {
                                    this.a = 4;
                                } else {
                                    this.a = 2;
                                }
                            }
                        } else if (i == 255) {
                            this.a = 3;
                        }
                    } else if (i == 216) {
                        this.a = 2;
                    } else {
                        this.a = 6;
                    }
                } else if (i == 255) {
                    this.a = 1;
                } else {
                    this.a = 6;
                }
                this.f2843b = i;
            } catch (IOException e2) {
                p.a(e2);
                throw null;
            }
        }
        return (this.a == 6 || this.f2844e == i2) ? false : true;
    }

    private static boolean b(int i) {
        if (i == 1) {
            return false;
        }
        return ((i >= 208 && i <= 215) || i == 217 || i == 216) ? false : true;
    }

    private void f(int i) {
        if (this.d > 0) {
            this.f = i;
        }
        int i2 = this.d;
        this.d = i2 + 1;
        this.f2844e = i2;
    }

    public int c() {
        return this.f;
    }

    public int d() {
        return this.f2844e;
    }

    public boolean e() {
        return this.g;
    }

    public boolean g(com.facebook.imagepipeline.image.d dVar) {
        if (this.a == 6 || dVar.F() <= this.c) {
            return false;
        }
        com.facebook.common.memory.f fVar = new com.facebook.common.memory.f(dVar.z(), this.h.get(16384), this.h);
        try {
            try {
                com.facebook.common.util.c.a(fVar, this.c);
                boolean zA = a(fVar);
                p1.b.d.c.b.b(fVar);
                return zA;
            } catch (IOException e2) {
                p.a(e2);
                throw null;
            }
        } catch (Throwable th) {
            p1.b.d.c.b.b(fVar);
            throw th;
        }
    }
}
