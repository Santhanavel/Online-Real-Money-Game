package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: ExceptionsConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    private static final int a = f(Throwable.class, -1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f6011b;

    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t2, T t3) {
            return kotlin.s.b.a(Integer.valueOf(((Constructor) t3).getParameterTypes().length), Integer.valueOf(((Constructor) t2).getParameterTypes().length));
        }
    }

    /* JADX INFO: compiled from: ExceptionsConstructor.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.l {
        public static final b a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Throwable th) {
            return null;
        }
    }

    /* JADX INFO: compiled from: ExceptionsConstructor.kt */
    public static final class c extends kotlin.u.d.m implements kotlin.u.c.l<Throwable, Throwable> {
        final /* synthetic */ Constructor a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Constructor constructor) {
            super(1);
            this.a = constructor;
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Throwable invoke(Throwable th) {
            Object objA;
            try {
                kotlin.l.a aVar = kotlin.l.a;
                Object objNewInstance = this.a.newInstance(th.getMessage(), th);
                if (objNewInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                objA = (Throwable) objNewInstance;
                kotlin.l.a(objA);
                if (kotlin.l.c(objA)) {
                    objA = null;
                }
                return (Throwable) objA;
            } catch (Throwable th2) {
                kotlin.l.a aVar2 = kotlin.l.a;
                objA = kotlin.m.a(th2);
                kotlin.l.a(objA);
            }
        }
    }

    /* JADX INFO: compiled from: ExceptionsConstructor.kt */
    public static final class d extends kotlin.u.d.m implements kotlin.u.c.l<Throwable, Throwable> {
        final /* synthetic */ Constructor a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Constructor constructor) {
            super(1);
            this.a = constructor;
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Throwable invoke(Throwable th) {
            Object objA;
            try {
                kotlin.l.a aVar = kotlin.l.a;
                Object objNewInstance = this.a.newInstance(th);
                if (objNewInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                objA = (Throwable) objNewInstance;
                kotlin.l.a(objA);
                if (kotlin.l.c(objA)) {
                    objA = null;
                }
                return (Throwable) objA;
            } catch (Throwable th2) {
                kotlin.l.a aVar2 = kotlin.l.a;
                objA = kotlin.m.a(th2);
                kotlin.l.a(objA);
            }
        }
    }

    /* JADX INFO: compiled from: ExceptionsConstructor.kt */
    public static final class e extends kotlin.u.d.m implements kotlin.u.c.l<Throwable, Throwable> {
        final /* synthetic */ Constructor a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Constructor constructor) {
            super(1);
            this.a = constructor;
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Throwable invoke(Throwable th) {
            Object obj;
            try {
                kotlin.l.a aVar = kotlin.l.a;
                Object objNewInstance = this.a.newInstance(th.getMessage());
                if (objNewInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                Throwable th2 = (Throwable) objNewInstance;
                th2.initCause(th);
                kotlin.l.a(th2);
                obj = th2;
                boolean zC = kotlin.l.c(obj);
                Object obj2 = obj;
                if (zC) {
                    obj2 = null;
                }
                return (Throwable) obj2;
            } catch (Throwable th3) {
                kotlin.l.a aVar2 = kotlin.l.a;
                Object objA = kotlin.m.a(th3);
                kotlin.l.a(objA);
                obj = objA;
            }
        }
    }

    /* JADX INFO: compiled from: ExceptionsConstructor.kt */
    public static final class f extends kotlin.u.d.m implements kotlin.u.c.l<Throwable, Throwable> {
        final /* synthetic */ Constructor a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Constructor constructor) {
            super(1);
            this.a = constructor;
        }

        @Override // kotlin.u.c.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Throwable invoke(Throwable th) {
            Object obj;
            try {
                kotlin.l.a aVar = kotlin.l.a;
                Object objNewInstance = this.a.newInstance(new Object[0]);
                if (objNewInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                Throwable th2 = (Throwable) objNewInstance;
                th2.initCause(th);
                kotlin.l.a(th2);
                obj = th2;
                boolean zC = kotlin.l.c(obj);
                Object obj2 = obj;
                if (zC) {
                    obj2 = null;
                }
                return (Throwable) obj2;
            } catch (Throwable th3) {
                kotlin.l.a aVar2 = kotlin.l.a;
                Object objA = kotlin.m.a(th3);
                kotlin.l.a(objA);
                obj = objA;
            }
        }
    }

    static {
        h hVar;
        try {
            hVar = m.a() ? m0.a : kotlinx.coroutines.internal.e.a;
        } catch (Throwable unused) {
            hVar = m0.a;
        }
        f6011b = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E extends Throwable> kotlin.u.c.l<Throwable, Throwable> b(Class<E> cls) {
        b bVar = b.a;
        if (a != f(cls, 0)) {
            return bVar;
        }
        Iterator it = kotlin.collections.j.F(cls.getConstructors(), new a()).iterator();
        while (it.hasNext()) {
            kotlin.u.c.l<Throwable, Throwable> lVarC = c((Constructor) it.next());
            if (lVarC != null) {
                return lVarC;
            }
        }
        return bVar;
    }

    private static final kotlin.u.c.l<Throwable, Throwable> c(Constructor<?> constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        int length = parameterTypes.length;
        if (length == 0) {
            return new f(constructor);
        }
        if (length != 1) {
            if (length == 2 && kotlin.u.d.l.a(parameterTypes[0], String.class) && kotlin.u.d.l.a(parameterTypes[1], Throwable.class)) {
                return new c(constructor);
            }
            return null;
        }
        Class<?> cls = parameterTypes[0];
        if (kotlin.u.d.l.a(cls, Throwable.class)) {
            return new d(constructor);
        }
        if (kotlin.u.d.l.a(cls, String.class)) {
            return new e(constructor);
        }
        return null;
    }

    private static final int d(Class<?> cls, int i) {
        do {
            Field[] declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                Field field = declaredFields[i2];
                i2++;
                if (!Modifier.isStatic(field.getModifiers())) {
                    i3++;
                }
            }
            i += i3;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i;
    }

    static /* synthetic */ int e(Class cls, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return d(cls, i);
    }

    private static final int f(Class<?> cls, int i) {
        Object objA;
        kotlin.u.a.b(cls);
        try {
            kotlin.l.a aVar = kotlin.l.a;
            objA = Integer.valueOf(e(cls, 0, 1, null));
            kotlin.l.a(objA);
        } catch (Throwable th) {
            kotlin.l.a aVar2 = kotlin.l.a;
            objA = kotlin.m.a(th);
            kotlin.l.a(objA);
        }
        Integer numValueOf = Integer.valueOf(i);
        if (kotlin.l.c(objA)) {
            objA = numValueOf;
        }
        return ((Number) objA).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <E extends Throwable> E g(E e2) {
        Object objA;
        if (!(e2 instanceof kotlinx.coroutines.g0)) {
            return (E) f6011b.a(e2.getClass()).invoke(e2);
        }
        try {
            kotlin.l.a aVar = kotlin.l.a;
            objA = ((kotlinx.coroutines.g0) e2).a();
            kotlin.l.a(objA);
        } catch (Throwable th) {
            kotlin.l.a aVar2 = kotlin.l.a;
            objA = kotlin.m.a(th);
            kotlin.l.a(objA);
        }
        if (kotlin.l.c(objA)) {
            objA = null;
        }
        return (E) objA;
    }
}
