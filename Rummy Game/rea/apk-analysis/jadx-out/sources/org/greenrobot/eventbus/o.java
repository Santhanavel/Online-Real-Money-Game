package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: SubscriberMethodFinder.java */
/* JADX INFO: loaded from: classes4.dex */
class o {
    private static final Map<Class<?>, List<n>> d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a[] f6786e = new a[4];
    private List<org.greenrobot.eventbus.r.b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6787b;
    private final boolean c;

    /* JADX INFO: compiled from: SubscriberMethodFinder.java */
    static class a {
        final List<n> a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<Class, Object> f6788b = new HashMap();
        final Map<String, Class> c = new HashMap();
        final StringBuilder d = new StringBuilder(128);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Class<?> f6789e;
        boolean f;
        org.greenrobot.eventbus.r.a g;

        a() {
        }

        private boolean b(Method method, Class<?> cls) {
            this.d.setLength(0);
            this.d.append(method.getName());
            StringBuilder sb = this.d;
            sb.append('>');
            sb.append(cls.getName());
            String string = this.d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class clsPut = this.c.put(string, declaringClass);
            if (clsPut == null || clsPut.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.c.put(string, clsPut);
            return false;
        }

        boolean a(Method method, Class<?> cls) {
            Object objPut = this.f6788b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f6788b.put(cls, this);
            }
            return b(method, cls);
        }

        void c(Class<?> cls) {
            this.f6789e = cls;
            this.f = false;
            this.g = null;
        }

        void d() {
            if (this.f) {
                this.f6789e = null;
                return;
            }
            Class<? super Object> superclass = this.f6789e.getSuperclass();
            this.f6789e = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f6789e = null;
            }
        }

        void e() {
            this.a.clear();
            this.f6788b.clear();
            this.c.clear();
            this.d.setLength(0);
            this.f6789e = null;
            this.f = false;
            this.g = null;
        }
    }

    o(List<org.greenrobot.eventbus.r.b> list, boolean z, boolean z2) {
        this.a = list;
        this.f6787b = z;
        this.c = z2;
    }

    private List<n> b(Class<?> cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f6789e != null) {
            org.greenrobot.eventbus.r.a aVarF = f(aVarG);
            aVarG.g = aVarF;
            if (aVarF != null) {
                for (n nVar : aVarF.a()) {
                    if (aVarG.a(nVar.a, nVar.c)) {
                        aVarG.a.add(nVar);
                    }
                }
            } else {
                d(aVarG);
            }
            aVarG.d();
        }
        return e(aVarG);
    }

    private List<n> c(Class<?> cls) {
        a aVarG = g();
        aVarG.c(cls);
        while (aVarG.f6789e != null) {
            d(aVarG);
            aVarG.d();
        }
        return e(aVarG);
    }

    private void d(a aVar) {
        Method[] methods;
        try {
            try {
                methods = aVar.f6789e.getDeclaredMethods();
            } catch (LinkageError e2) {
                String str = "Could not inspect methods of " + aVar.f6789e.getName();
                throw new EventBusException(this.c ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e2);
            }
        } catch (Throwable unused) {
            methods = aVar.f6789e.getMethods();
            aVar.f = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    l lVar = (l) method.getAnnotation(l.class);
                    if (lVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.a(method, cls)) {
                            aVar.a.add(new n(method, cls, lVar.threadMode(), lVar.priority(), lVar.sticky()));
                        }
                    }
                } else if (this.f6787b && method.isAnnotationPresent(l.class)) {
                    throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.f6787b && method.isAnnotationPresent(l.class)) {
                throw new EventBusException((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
            }
        }
    }

    private List<n> e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.a);
        aVar.e();
        synchronized (f6786e) {
            for (int i = 0; i < 4; i++) {
                if (f6786e[i] == null) {
                    f6786e[i] = aVar;
                    break;
                }
            }
        }
        return arrayList;
    }

    private org.greenrobot.eventbus.r.a f(a aVar) {
        org.greenrobot.eventbus.r.a aVar2 = aVar.g;
        if (aVar2 != null && aVar2.b() != null) {
            org.greenrobot.eventbus.r.a aVarB = aVar.g.b();
            if (aVar.f6789e == aVarB.c()) {
                return aVarB;
            }
        }
        List<org.greenrobot.eventbus.r.b> list = this.a;
        if (list == null) {
            return null;
        }
        Iterator<org.greenrobot.eventbus.r.b> it = list.iterator();
        while (it.hasNext()) {
            org.greenrobot.eventbus.r.a aVarA = it.next().a(aVar.f6789e);
            if (aVarA != null) {
                return aVarA;
            }
        }
        return null;
    }

    private a g() {
        synchronized (f6786e) {
            for (int i = 0; i < 4; i++) {
                a aVar = f6786e[i];
                if (aVar != null) {
                    f6786e[i] = null;
                    return aVar;
                }
            }
            return new a();
        }
    }

    List<n> a(Class<?> cls) {
        List<n> list = d.get(cls);
        if (list != null) {
            return list;
        }
        List<n> listC = this.c ? c(cls) : b(cls);
        if (!listC.isEmpty()) {
            d.put(cls, listC);
            return listC;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
