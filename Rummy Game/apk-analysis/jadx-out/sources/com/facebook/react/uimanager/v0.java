package com.facebook.react.uimanager;

import android.view.View;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
/* JADX INFO: loaded from: classes2.dex */
public class v0 {
    private static final Map<Class<?>, f<?, ?>> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Class<?>, e<?>> f3202b = new HashMap();

    /* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
    private static class b<T extends w> implements e<T> {
        private final Map<String, y0.m> a;

        @Override // com.facebook.react.uimanager.v0.d
        public void a(Map<String, String> map) {
            for (y0.m mVar : this.a.values()) {
                map.put(mVar.a(), mVar.b());
            }
        }

        @Override // com.facebook.react.uimanager.v0.e
        public void c(w wVar, String str, Object obj) {
            y0.m mVar = this.a.get(str);
            if (mVar != null) {
                mVar.d(wVar, obj);
            }
        }

        private b(Class<? extends w> cls) {
            this.a = y0.f(cls);
        }
    }

    /* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
    private static class c<T extends ViewManager, V extends View> implements f<T, V> {
        private final Map<String, y0.m> a;

        @Override // com.facebook.react.uimanager.v0.d
        public void a(Map<String, String> map) {
            for (y0.m mVar : this.a.values()) {
                map.put(mVar.a(), mVar.b());
            }
        }

        @Override // com.facebook.react.uimanager.v0.f
        public void b(T t2, V v, String str, Object obj) {
            y0.m mVar = this.a.get(str);
            if (mVar != null) {
                mVar.e(t2, v, obj);
            }
        }

        private c(Class<? extends ViewManager> cls) {
            this.a = y0.g(cls);
        }
    }

    /* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
    public interface d {
        void a(Map<String, String> map);
    }

    /* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
    public interface e<T extends w> extends d {
        void c(T t2, String str, Object obj);
    }

    /* JADX INFO: compiled from: ViewManagerPropertyUpdater.java */
    public interface f<T extends ViewManager, V extends View> extends d {
        void b(T t2, V v, String str, Object obj);
    }

    public static void a() {
        y0.a();
        a.clear();
        f3202b.clear();
    }

    private static <T> T b(Class<?> cls) {
        String name = cls.getName();
        try {
            return (T) Class.forName(name + "$$PropsSetter").newInstance();
        } catch (ClassNotFoundException unused) {
            p1.b.d.d.a.F("ViewManagerPropertyUpdater", "Could not find generated setter for " + cls);
            return null;
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new RuntimeException("Unable to instantiate methods getter for " + name, e);
        } catch (InstantiationException e3) {
            e = e3;
            throw new RuntimeException("Unable to instantiate methods getter for " + name, e);
        }
    }

    private static <T extends ViewManager, V extends View> f<T, V> c(Class<? extends ViewManager> cls) {
        f<T, V> cVar = (f) a.get(cls);
        if (cVar == null) {
            cVar = (f) b(cls);
            if (cVar == null) {
                cVar = new c<>(cls);
            }
            a.put(cls, cVar);
        }
        return cVar;
    }

    private static <T extends w> e<T> d(Class<? extends w> cls) {
        e<T> bVar = (e) f3202b.get(cls);
        if (bVar == null) {
            bVar = (e) b(cls);
            if (bVar == null) {
                bVar = new b<>(cls);
            }
            f3202b.put(cls, bVar);
        }
        return bVar;
    }

    public static Map<String, String> e(Class<? extends ViewManager> cls, Class<? extends w> cls2) {
        HashMap map = new HashMap();
        c(cls).a(map);
        d(cls2).a(map);
        return map;
    }

    public static <T extends w> void f(T t2, y yVar) {
        e eVarD = d(t2.getClass());
        Iterator<Map.Entry<String, Object>> entryIterator = yVar.a.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            eVarD.c(t2, next.getKey(), next.getValue());
        }
    }

    public static <T extends ViewManager, V extends View> void g(T t2, V v, y yVar) {
        f fVarC = c(t2.getClass());
        Iterator<Map.Entry<String, Object>> entryIterator = yVar.a.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            fVarC.b(t2, v, next.getKey(), next.getValue());
        }
    }

    public static <T extends u0<V>, V extends View> void h(T t2, V v, y yVar) {
        Iterator<Map.Entry<String, Object>> entryIterator = yVar.a.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            t2.b(v, next.getKey(), next.getValue());
        }
    }
}
