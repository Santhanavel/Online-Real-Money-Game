package kotlin.u.d;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.f0;
import kotlin.collections.g0;

/* JADX INFO: compiled from: ClassReference.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements kotlin.reflect.b<Object>, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5854b = new a(null);
    private static final Map<Class<? extends kotlin.c<?>>, Integer> c;
    private static final HashMap<String, String> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap<String, String> f5855e;
    private static final HashMap<String, String> f;
    private static final Map<String, String> g;
    private final Class<?> a;

    /* JADX INFO: compiled from: ClassReference.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final String a(Class<?> cls) {
            String str;
            l.e(cls, "jClass");
            String strL = null;
            if (!cls.isAnonymousClass()) {
                if (cls.isLocalClass()) {
                    String simpleName = cls.getSimpleName();
                    Method enclosingMethod = cls.getEnclosingMethod();
                    if (enclosingMethod != null) {
                        l.d(simpleName, "name");
                        return kotlin.text.q.x0(simpleName, l.l(enclosingMethod.getName(), "$"), null, 2, null);
                    }
                    Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
                    if (enclosingConstructor == null) {
                        l.d(simpleName, "name");
                        return kotlin.text.q.w0(simpleName, '$', null, 2, null);
                    }
                    l.d(simpleName, "name");
                    return kotlin.text.q.x0(simpleName, l.l(enclosingConstructor.getName(), "$"), null, 2, null);
                }
                if (!cls.isArray()) {
                    String str2 = (String) e.g.get(cls.getName());
                    return str2 == null ? cls.getSimpleName() : str2;
                }
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) e.g.get(componentType.getName())) != null) {
                    strL = l.l(str, "Array");
                }
                if (strL == null) {
                    return "Array";
                }
            }
            return strL;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 0;
        List listK = kotlin.collections.o.k(kotlin.u.c.a.class, kotlin.u.c.l.class, kotlin.u.c.p.class, kotlin.u.c.q.class, kotlin.u.c.r.class, kotlin.u.c.s.class, kotlin.u.c.t.class, kotlin.u.c.u.class, kotlin.u.c.v.class, kotlin.u.c.w.class, kotlin.u.c.b.class, kotlin.u.c.c.class, kotlin.u.c.d.class, kotlin.u.c.e.class, kotlin.u.c.f.class, kotlin.u.c.g.class, kotlin.u.c.h.class, kotlin.u.c.i.class, kotlin.u.c.j.class, kotlin.u.c.k.class, kotlin.u.c.m.class, kotlin.u.c.n.class, kotlin.u.c.o.class);
        ArrayList arrayList = new ArrayList(kotlin.collections.p.r(listK, 10));
        for (Object obj : listK) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.m.q();
                throw null;
            }
            arrayList.add(kotlin.o.a((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        c = g0.k(arrayList);
        HashMap<String, String> map = new HashMap<>();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        d = map;
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f5855e = map2;
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(d);
        map3.putAll(f5855e);
        Collection<String> collectionValues = d.values();
        l.d(collectionValues, "primitiveFqNames.values");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            l.d(str, "kotlinName");
            sb.append(kotlin.text.q.z0(str, '.', null, 2, null));
            sb.append("CompanionObject");
            kotlin.k kVarA = kotlin.o.a(sb.toString(), l.l(str, ".Companion"));
            map3.put(kVarA.c(), kVarA.d());
        }
        for (Map.Entry<Class<? extends kotlin.c<?>>, Integer> entry : c.entrySet()) {
            map3.put(entry.getKey().getName(), l.l("kotlin.Function", Integer.valueOf(entry.getValue().intValue())));
        }
        f = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(f0.a(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), kotlin.text.q.z0((String) entry2.getValue(), '.', null, 2, null));
        }
        g = linkedHashMap;
    }

    public e(Class<?> cls) {
        l.e(cls, "jClass");
        this.a = cls;
    }

    @Override // kotlin.reflect.b
    public String a() {
        return f5854b.a(b());
    }

    @Override // kotlin.u.d.d
    public Class<?> b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && l.a(kotlin.u.a.a(this), kotlin.u.a.a((kotlin.reflect.b) obj));
    }

    public int hashCode() {
        return kotlin.u.a.a(this).hashCode();
    }

    public String toString() {
        return l.l(b().toString(), " (Kotlin reflection is not available)");
    }
}
