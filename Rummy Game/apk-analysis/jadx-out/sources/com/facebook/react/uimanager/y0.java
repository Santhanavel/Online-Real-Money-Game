package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ViewManagersPropertyCache.java */
/* JADX INFO: loaded from: classes2.dex */
class y0 {
    private static final Map<Class, Map<String, m>> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, m> f3204b = new HashMap();

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class b extends m {
        public b(com.facebook.react.uimanager.b1.a aVar, Method method) {
            super(aVar, "Array", method);
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            return (ReadableArray) obj;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class c extends m {
        private final boolean i;

        public c(com.facebook.react.uimanager.b1.a aVar, Method method, boolean z) {
            super(aVar, "boolean", method);
            this.i = z;
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            return obj == null ? this.i : ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class d extends m {
        public d(com.facebook.react.uimanager.b1.a aVar, Method method) {
            super(aVar, "boolean", method);
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            if (obj != null) {
                return ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class e extends m {
        public e(com.facebook.react.uimanager.b1.a aVar, Method method) {
            super(aVar, "mixed", method);
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            if (obj != null) {
                return ColorPropConverter.getColor(obj, context);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class f extends m {
        public f(com.facebook.react.uimanager.b1.a aVar, Method method) {
            super(aVar, "number", method);
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            if (obj != null) {
                return obj instanceof Double ? Integer.valueOf(((Double) obj).intValue()) : (Integer) obj;
            }
            return null;
        }

        public f(com.facebook.react.uimanager.b1.b bVar, Method method, int i) {
            super(bVar, "number", method, i);
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class g extends m {
        private final int i;

        public g(com.facebook.react.uimanager.b1.a aVar, Method method, int i) {
            super(aVar, "mixed", method);
            this.i = i;
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            return obj == null ? Integer.valueOf(this.i) : ColorPropConverter.getColor(obj, context);
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class i extends m {
        public i(com.facebook.react.uimanager.b1.a aVar, Method method) {
            super(aVar, "mixed", method);
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            return obj instanceof Dynamic ? obj : new DynamicFromObject(obj);
        }

        public i(com.facebook.react.uimanager.b1.b bVar, Method method, int i) {
            super(bVar, "mixed", method, i);
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class l extends m {
        public l(com.facebook.react.uimanager.b1.a aVar, Method method) {
            super(aVar, "Map", method);
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            return (ReadableMap) obj;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class n extends m {
        public n(com.facebook.react.uimanager.b1.a aVar, Method method) {
            super(aVar, "String", method);
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            return (String) obj;
        }
    }

    public static void a() {
        a.clear();
        f3204b.clear();
    }

    private static m b(com.facebook.react.uimanager.b1.a aVar, Method method, Class<?> cls) {
        if (cls == Dynamic.class) {
            return new i(aVar, method);
        }
        if (cls == Boolean.TYPE) {
            return new c(aVar, method, aVar.defaultBoolean());
        }
        if (cls == Integer.TYPE) {
            return "Color".equals(aVar.customType()) ? new g(aVar, method, aVar.defaultInt()) : new k(aVar, method, aVar.defaultInt());
        }
        if (cls == Float.TYPE) {
            return new j(aVar, method, aVar.defaultFloat());
        }
        if (cls == Double.TYPE) {
            return new h(aVar, method, aVar.defaultDouble());
        }
        if (cls == String.class) {
            return new n(aVar, method);
        }
        if (cls == Boolean.class) {
            return new d(aVar, method);
        }
        if (cls == Integer.class) {
            return "Color".equals(aVar.customType()) ? new e(aVar, method) : new f(aVar, method);
        }
        if (cls == ReadableArray.class) {
            return new b(aVar, method);
        }
        if (cls == ReadableMap.class) {
            return new l(aVar, method);
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    private static void c(com.facebook.react.uimanager.b1.b bVar, Method method, Class<?> cls, Map<String, m> map) {
        String[] strArrNames = bVar.names();
        int i2 = 0;
        if (cls == Dynamic.class) {
            while (i2 < strArrNames.length) {
                map.put(strArrNames[i2], new i(bVar, method, i2));
                i2++;
            }
            return;
        }
        if (cls == Integer.TYPE) {
            while (i2 < strArrNames.length) {
                map.put(strArrNames[i2], new k(bVar, method, i2, bVar.defaultInt()));
                i2++;
            }
            return;
        }
        if (cls == Float.TYPE) {
            while (i2 < strArrNames.length) {
                map.put(strArrNames[i2], new j(bVar, method, i2, bVar.defaultFloat()));
                i2++;
            }
            return;
        }
        if (cls == Double.TYPE) {
            while (i2 < strArrNames.length) {
                map.put(strArrNames[i2], new h(bVar, method, i2, bVar.defaultDouble()));
                i2++;
            }
            return;
        }
        if (cls == Integer.class) {
            while (i2 < strArrNames.length) {
                map.put(strArrNames[i2], new f(bVar, method, i2));
                i2++;
            }
            return;
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    private static void d(Class<? extends w> cls, Map<String, m> map) {
        for (Method method : cls.getDeclaredMethods()) {
            com.facebook.react.uimanager.b1.a aVar = (com.facebook.react.uimanager.b1.a) method.getAnnotation(com.facebook.react.uimanager.b1.a.class);
            if (aVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 1) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                map.put(aVar.name(), b(aVar, method, parameterTypes[0]));
            }
            com.facebook.react.uimanager.b1.b bVar = (com.facebook.react.uimanager.b1.b) method.getAnnotation(com.facebook.react.uimanager.b1.b.class);
            if (bVar != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 2) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[0] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                c(bVar, method, parameterTypes2[1], map);
            }
        }
    }

    private static void e(Class<? extends ViewManager> cls, Map<String, m> map) {
        for (Method method : cls.getDeclaredMethods()) {
            com.facebook.react.uimanager.b1.a aVar = (com.facebook.react.uimanager.b1.a) method.getAnnotation(com.facebook.react.uimanager.b1.a.class);
            if (aVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 2) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (!View.class.isAssignableFrom(parameterTypes[0])) {
                    throw new RuntimeException("First param should be a view subclass to be updated: " + cls.getName() + "#" + method.getName());
                }
                map.put(aVar.name(), b(aVar, method, parameterTypes[1]));
            }
            com.facebook.react.uimanager.b1.b bVar = (com.facebook.react.uimanager.b1.b) method.getAnnotation(com.facebook.react.uimanager.b1.b.class);
            if (bVar != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 3) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (!View.class.isAssignableFrom(parameterTypes2[0])) {
                    throw new RuntimeException("First param should be a view subclass to be updated: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[1] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                c(bVar, method, parameterTypes2[2], map);
            }
        }
    }

    static Map<String, m> f(Class<? extends w> cls) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (cls2 == w.class) {
                return f3204b;
            }
        }
        Map<String, m> map = a.get(cls);
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap(f(cls.getSuperclass()));
        d(cls, map2);
        a.put(cls, map2);
        return map2;
    }

    static Map<String, m> g(Class<? extends ViewManager> cls) {
        if (cls == ViewManager.class) {
            return f3204b;
        }
        Map<String, m> map = a.get(cls);
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap(g(cls.getSuperclass()));
        e(cls, map2);
        a.put(cls, map2);
        return map2;
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class h extends m {
        private final double i;

        public h(com.facebook.react.uimanager.b1.a aVar, Method method, double d) {
            super(aVar, "number", method);
            this.i = d;
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            return Double.valueOf(obj == null ? this.i : ((Double) obj).doubleValue());
        }

        public h(com.facebook.react.uimanager.b1.b bVar, Method method, int i, double d) {
            super(bVar, "number", method, i);
            this.i = d;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class j extends m {
        private final float i;

        public j(com.facebook.react.uimanager.b1.a aVar, Method method, float f) {
            super(aVar, "number", method);
            this.i = f;
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            return Float.valueOf(obj == null ? this.i : Float.valueOf(((Double) obj).floatValue()).floatValue());
        }

        public j(com.facebook.react.uimanager.b1.b bVar, Method method, int i, float f) {
            super(bVar, "number", method, i);
            this.i = f;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    private static class k extends m {
        private final int i;

        public k(com.facebook.react.uimanager.b1.a aVar, Method method, int i) {
            super(aVar, "number", method);
            this.i = i;
        }

        @Override // com.facebook.react.uimanager.y0.m
        protected Object c(Object obj, Context context) {
            return Integer.valueOf(obj == null ? this.i : Integer.valueOf(((Double) obj).intValue()).intValue());
        }

        public k(com.facebook.react.uimanager.b1.b bVar, Method method, int i, int i2) {
            super(bVar, "number", method, i);
            this.i = i2;
        }
    }

    /* JADX INFO: compiled from: ViewManagersPropertyCache.java */
    static abstract class m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Object[] f3205e = new Object[2];
        private static final Object[] f = new Object[3];
        private static final Object[] g = new Object[1];
        private static final Object[] h = new Object[2];
        protected final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final String f3206b;
        protected final Method c;
        protected final Integer d;

        public String a() {
            return this.a;
        }

        public String b() {
            return this.f3206b;
        }

        protected abstract Object c(Object obj, Context context);

        public void d(w wVar, Object obj) {
            try {
                if (this.d == null) {
                    g[0] = c(obj, wVar.getThemedContext());
                    this.c.invoke(wVar, g);
                    Arrays.fill(g, (Object) null);
                } else {
                    h[0] = this.d;
                    h[1] = c(obj, wVar.getThemedContext());
                    this.c.invoke(wVar, h);
                    Arrays.fill(h, (Object) null);
                }
            } catch (Throwable th) {
                p1.b.d.d.a.f(ViewManager.class, "Error while updating prop " + this.a, th);
                throw new JSApplicationIllegalArgumentException("Error while updating property '" + this.a + "' in shadow node of type: " + wVar.getViewClass(), th);
            }
        }

        public void e(ViewManager viewManager, View view, Object obj) {
            try {
                if (this.d == null) {
                    f3205e[0] = view;
                    f3205e[1] = c(obj, view.getContext());
                    this.c.invoke(viewManager, f3205e);
                    Arrays.fill(f3205e, (Object) null);
                    return;
                }
                f[0] = view;
                f[1] = this.d;
                f[2] = c(obj, view.getContext());
                this.c.invoke(viewManager, f);
                Arrays.fill(f, (Object) null);
            } catch (Throwable th) {
                p1.b.d.d.a.f(ViewManager.class, "Error while updating prop " + this.a, th);
                throw new JSApplicationIllegalArgumentException("Error while updating property '" + this.a + "' of a view managed by: " + viewManager.getName(), th);
            }
        }

        private m(com.facebook.react.uimanager.b1.a aVar, String str, Method method) {
            this.a = aVar.name();
            this.f3206b = "__default_type__".equals(aVar.customType()) ? str : aVar.customType();
            this.c = method;
            this.d = null;
        }

        private m(com.facebook.react.uimanager.b1.b bVar, String str, Method method, int i) {
            this.a = bVar.names()[i];
            this.f3206b = "__default_type__".equals(bVar.customType()) ? str : bVar.customType();
            this.c = method;
            this.d = Integer.valueOf(i);
        }
    }
}
