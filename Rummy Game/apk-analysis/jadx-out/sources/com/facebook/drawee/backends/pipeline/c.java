package com.facebook.drawee.backends.pipeline;

import android.content.Context;
import com.facebook.imagepipeline.c.h;
import com.facebook.imagepipeline.c.i;
import com.facebook.imagepipeline.c.l;
import com.facebook.imagepipeline.c.m;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: Fresco.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final Class<?> a = c.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f f2702b = null;
    private static volatile boolean c = false;

    private c() {
    }

    public static h a() {
        return b().j();
    }

    public static l b() {
        return l.l();
    }

    public static boolean c() {
        return c;
    }

    public static void d(Context context) {
        f(context, null, null);
    }

    public static void e(Context context, i iVar) {
        f(context, iVar, null);
    }

    public static void f(Context context, i iVar, b bVar) {
        g(context, iVar, bVar, true);
    }

    public static void g(Context context, i iVar, b bVar, boolean z) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("Fresco#initialize");
        }
        if (c) {
            p1.b.d.d.a.B(a, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
        } else {
            c = true;
        }
        m.b(z);
        if (!com.facebook.soloader.n.a.c()) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("Fresco.initialize->SoLoader.init");
            }
            try {
                Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, context);
            } catch (IllegalAccessException unused) {
                com.facebook.soloader.n.a.b(new com.facebook.soloader.n.c());
            } catch (InvocationTargetException unused2) {
                com.facebook.soloader.n.a.b(new com.facebook.soloader.n.c());
            } catch (ClassNotFoundException unused3) {
                com.facebook.soloader.n.a.b(new com.facebook.soloader.n.c());
            } catch (NoSuchMethodException unused4) {
                com.facebook.soloader.n.a.b(new com.facebook.soloader.n.c());
            } finally {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
            }
        }
        Context applicationContext = context.getApplicationContext();
        if (iVar == null) {
            l.u(applicationContext);
        } else {
            l.v(iVar);
        }
        h(applicationContext, bVar);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    private static void h(Context context, b bVar) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("Fresco.initializeDrawee");
        }
        f fVar = new f(context, bVar);
        f2702b = fVar;
        com.facebook.drawee.d.e.a(fVar);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    public static e i() {
        return f2702b.get();
    }
}
