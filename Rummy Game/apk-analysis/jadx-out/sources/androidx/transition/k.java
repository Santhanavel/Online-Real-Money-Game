package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: GhostViewPlatform.java */
/* JADX INFO: loaded from: classes.dex */
class k implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class<?> f1670b;
    private static boolean c;
    private static Method d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f1671e;
    private static Method f;
    private static boolean g;
    private final View a;

    private k(View view) {
        this.a = view;
    }

    static i b(View view, ViewGroup viewGroup, Matrix matrix) {
        c();
        Method method = d;
        if (method != null) {
            try {
                return new k((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2.getCause());
            }
        }
        return null;
    }

    private static void c() {
        if (f1671e) {
            return;
        }
        try {
            d();
            Method declaredMethod = f1670b.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
            d = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e2) {
            Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e2);
        }
        f1671e = true;
    }

    private static void d() {
        if (c) {
            return;
        }
        try {
            f1670b = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException e2) {
            Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e2);
        }
        c = true;
    }

    private static void e() {
        if (g) {
            return;
        }
        try {
            d();
            Method declaredMethod = f1670b.getDeclaredMethod("removeGhost", View.class);
            f = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e2) {
            Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e2);
        }
        g = true;
    }

    static void f(View view) {
        e();
        Method method = f;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2.getCause());
            }
        }
    }

    @Override // androidx.transition.i
    public void a(ViewGroup viewGroup, View view) {
    }

    @Override // androidx.transition.i
    public void setVisibility(int i) {
        this.a.setVisibility(i);
    }
}
