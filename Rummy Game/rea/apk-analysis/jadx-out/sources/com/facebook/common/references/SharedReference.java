package com.facebook.common.references;

import android.graphics.Bitmap;
import java.util.IdentityHashMap;
import java.util.Map;
import p1.b.d.c.k;

/* JADX INFO: loaded from: classes.dex */
public class SharedReference<T> {
    private static final Map<Object, Integer> d = new IdentityHashMap();
    private T a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2682b;
    private final h<T> c;

    public static class NullReferenceException extends RuntimeException {
        public NullReferenceException() {
            super("Null shared reference");
        }
    }

    public SharedReference(T t2, h<T> hVar) {
        k.g(t2);
        this.a = t2;
        k.g(hVar);
        this.c = hVar;
        this.f2682b = 1;
        a(t2);
    }

    private static void a(Object obj) {
        if (a.N() && ((obj instanceof Bitmap) || (obj instanceof d))) {
            return;
        }
        synchronized (d) {
            Integer num = d.get(obj);
            if (num == null) {
                d.put(obj, 1);
            } else {
                d.put(obj, Integer.valueOf(num.intValue() + 1));
            }
        }
    }

    private synchronized int c() {
        int i;
        e();
        k.b(Boolean.valueOf(this.f2682b > 0));
        i = this.f2682b - 1;
        this.f2682b = i;
        return i;
    }

    private void e() {
        if (!h(this)) {
            throw new NullReferenceException();
        }
    }

    public static boolean h(SharedReference<?> sharedReference) {
        return sharedReference != null && sharedReference.g();
    }

    private static void i(Object obj) {
        synchronized (d) {
            Integer num = d.get(obj);
            if (num == null) {
                p1.b.d.d.a.M("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
            } else if (num.intValue() == 1) {
                d.remove(obj);
            } else {
                d.put(obj, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    public synchronized void b() {
        e();
        this.f2682b++;
    }

    public void d() {
        T t2;
        if (c() == 0) {
            synchronized (this) {
                t2 = this.a;
                this.a = null;
            }
            if (t2 != null) {
                this.c.a(t2);
                i(t2);
            }
        }
    }

    public synchronized T f() {
        return this.a;
    }

    public synchronized boolean g() {
        return this.f2682b > 0;
    }
}
