package com.facebook.imagepipeline.memory;

import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: PoolFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class c0 {
    private final b0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f2867b;
    private d c;
    private u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p f2868e;
    private u f;
    private com.facebook.common.memory.g g;
    private com.facebook.common.memory.j h;
    private com.facebook.common.memory.a i;

    public c0(b0 b0Var) {
        p1.b.d.c.k.g(b0Var);
        this.a = b0Var;
    }

    private u a() {
        if (this.f2867b == null) {
            try {
                this.f2867b = (u) Class.forName("com.facebook.imagepipeline.memory.AshmemMemoryChunkPool").getConstructor(com.facebook.common.memory.c.class, d0.class, e0.class).newInstance(this.a.i(), this.a.g(), this.a.h());
            } catch (ClassNotFoundException unused) {
                this.f2867b = null;
            } catch (IllegalAccessException unused2) {
                this.f2867b = null;
            } catch (InstantiationException unused3) {
                this.f2867b = null;
            } catch (NoSuchMethodException unused4) {
                this.f2867b = null;
            } catch (InvocationTargetException unused5) {
                this.f2867b = null;
            }
        }
        return this.f2867b;
    }

    private u f(int i) {
        if (i == 0) {
            return g();
        }
        if (i == 1) {
            return c();
        }
        if (i == 2) {
            return a();
        }
        throw new IllegalArgumentException("Invalid MemoryChunkType");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public d b() {
        if (this.c == null) {
            String strE = this.a.e();
            byte b2 = -1;
            switch (strE.hashCode()) {
                case -1868884870:
                    if (strE.equals("legacy_default_params")) {
                        b2 = 3;
                    }
                    break;
                case -1106578487:
                    if (strE.equals("legacy")) {
                        b2 = 4;
                    }
                    break;
                case -404562712:
                    if (strE.equals("experimental")) {
                        b2 = 2;
                    }
                    break;
                case -402149703:
                    if (strE.equals("dummy_with_tracking")) {
                        b2 = 1;
                    }
                    break;
                case 95945896:
                    if (strE.equals("dummy")) {
                        b2 = 0;
                    }
                    break;
            }
            if (b2 == 0) {
                this.c = new n();
            } else if (b2 == 1) {
                this.c = new o();
            } else if (b2 == 2) {
                this.c = new r(this.a.b(), this.a.a(), y.h(), this.a.m() ? this.a.i() : null);
            } else if (b2 == 3) {
                this.c = new h(this.a.i(), j.a(), this.a.d(), this.a.l());
            } else if (Build.VERSION.SDK_INT >= 21) {
                this.c = new h(this.a.i(), this.a.c(), this.a.d(), this.a.l());
            } else {
                this.c = new n();
            }
        }
        return this.c;
    }

    public u c() {
        if (this.d == null) {
            try {
                this.d = (u) Class.forName("com.facebook.imagepipeline.memory.BufferMemoryChunkPool").getConstructor(com.facebook.common.memory.c.class, d0.class, e0.class).newInstance(this.a.i(), this.a.g(), this.a.h());
            } catch (ClassNotFoundException unused) {
                this.d = null;
            } catch (IllegalAccessException unused2) {
                this.d = null;
            } catch (InstantiationException unused3) {
                this.d = null;
            } catch (NoSuchMethodException unused4) {
                this.d = null;
            } catch (InvocationTargetException unused5) {
                this.d = null;
            }
        }
        return this.d;
    }

    public p d() {
        if (this.f2868e == null) {
            this.f2868e = new p(this.a.i(), this.a.f());
        }
        return this.f2868e;
    }

    public int e() {
        return this.a.f().f2870e;
    }

    public u g() {
        if (this.f == null) {
            try {
                this.f = (u) Class.forName("com.facebook.imagepipeline.memory.NativeMemoryChunkPool").getConstructor(com.facebook.common.memory.c.class, d0.class, e0.class).newInstance(this.a.i(), this.a.g(), this.a.h());
            } catch (ClassNotFoundException e2) {
                p1.b.d.d.a.j("PoolFactory", "", e2);
                this.f = null;
            } catch (IllegalAccessException e3) {
                p1.b.d.d.a.j("PoolFactory", "", e3);
                this.f = null;
            } catch (InstantiationException e4) {
                p1.b.d.d.a.j("PoolFactory", "", e4);
                this.f = null;
            } catch (NoSuchMethodException e5) {
                p1.b.d.d.a.j("PoolFactory", "", e5);
                this.f = null;
            } catch (InvocationTargetException e6) {
                p1.b.d.d.a.j("PoolFactory", "", e6);
                this.f = null;
            }
        }
        return this.f;
    }

    public com.facebook.common.memory.g h() {
        return i(!com.facebook.imagepipeline.c.m.a() ? 1 : 0);
    }

    public com.facebook.common.memory.g i(int i) {
        if (this.g == null) {
            u uVarF = f(i);
            p1.b.d.c.k.h(uVarF, "failed to get pool for chunk type: " + i);
            this.g = new x(uVarF, j());
        }
        return this.g;
    }

    public com.facebook.common.memory.j j() {
        if (this.h == null) {
            this.h = new com.facebook.common.memory.j(k());
        }
        return this.h;
    }

    public com.facebook.common.memory.a k() {
        if (this.i == null) {
            this.i = new q(this.a.i(), this.a.j(), this.a.k());
        }
        return this.i;
    }
}
