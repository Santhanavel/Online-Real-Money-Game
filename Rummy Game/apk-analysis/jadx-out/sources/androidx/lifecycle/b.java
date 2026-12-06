package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ClassesInfoCache.java */
/* JADX INFO: loaded from: classes.dex */
final class b {
    static b c = new b();
    private final Map<Class<?>, a> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Boolean> f1414b = new HashMap();

    /* JADX INFO: compiled from: ClassesInfoCache.java */
    static class a {
        final Map<Lifecycle.Event, List<C0060b>> a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<C0060b, Lifecycle.Event> f1415b;

        a(Map<C0060b, Lifecycle.Event> map) {
            this.f1415b = map;
            for (Map.Entry<C0060b, Lifecycle.Event> entry : map.entrySet()) {
                Lifecycle.Event value = entry.getValue();
                List<C0060b> arrayList = this.a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        private static void b(List<C0060b> list, l lVar, Lifecycle.Event event, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(lVar, event, obj);
                }
            }
        }

        void a(l lVar, Lifecycle.Event event, Object obj) {
            b(this.a.get(event), lVar, event, obj);
            b(this.a.get(Lifecycle.Event.ON_ANY), lVar, event, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClassesInfoCache.java */
    static final class C0060b {
        final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f1416b;

        C0060b(int i, Method method) {
            this.a = i;
            this.f1416b = method;
            method.setAccessible(true);
        }

        void a(l lVar, Lifecycle.Event event, Object obj) {
            try {
                int i = this.a;
                if (i == 0) {
                    this.f1416b.invoke(obj, new Object[0]);
                } else if (i == 1) {
                    this.f1416b.invoke(obj, lVar);
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.f1416b.invoke(obj, lVar, event);
                }
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to call observer method", e3.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0060b)) {
                return false;
            }
            C0060b c0060b = (C0060b) obj;
            return this.a == c0060b.a && this.f1416b.getName().equals(c0060b.f1416b.getName());
        }

        public int hashCode() {
            return (this.a * 31) + this.f1416b.getName().hashCode();
        }
    }

    b() {
    }

    private a a(Class<?> cls, Method[] methodArr) {
        int i;
        a aVarC;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f1415b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0060b, Lifecycle.Event> entry : c(cls2).f1415b.entrySet()) {
                e(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            s sVar = (s) method.getAnnotation(s.class);
            if (sVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(l.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                Lifecycle.Event eventValue = sVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(Lifecycle.Event.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (eventValue != Lifecycle.Event.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new C0060b(i, method), eventValue, cls);
                z = true;
            }
        }
        a aVar = new a(map);
        this.a.put(cls, aVar);
        this.f1414b.put(cls, Boolean.valueOf(z));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e2) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
        }
    }

    private void e(Map<C0060b, Lifecycle.Event> map, C0060b c0060b, Lifecycle.Event event, Class<?> cls) {
        Lifecycle.Event event2 = map.get(c0060b);
        if (event2 == null || event == event2) {
            if (event2 == null) {
                map.put(c0060b, event);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0060b.f1416b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
    }

    a c(Class<?> cls) {
        a aVar = this.a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class<?> cls) {
        Boolean bool = this.f1414b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((s) method.getAnnotation(s.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f1414b.put(cls, Boolean.FALSE);
        return false;
    }
}
