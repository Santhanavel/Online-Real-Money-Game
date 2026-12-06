package com.google.android.play.core.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class p0<T> {
    private final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Field f4390b;
    private final Class<T> c;

    p0(Object obj, Field field, Class<T> cls) {
        this.a = obj;
        this.f4390b = field;
        this.c = cls;
    }

    p0(Object obj, Field field, Class cls, byte[] bArr) {
        this(obj, field, Array.newInstance((Class<?>) cls, 0).getClass());
    }

    private Class f() {
        return c().getType().getComponentType();
    }

    public final T a() {
        try {
            return this.c.cast(this.f4390b.get(this.a));
        } catch (Exception e2) {
            throw new bs(String.format("Failed to get value of field %s of type %s on object of type %s", this.f4390b.getName(), this.a.getClass().getName(), this.c.getName()), e2);
        }
    }

    public final void b(T t2) {
        try {
            this.f4390b.set(this.a, t2);
        } catch (Exception e2) {
            throw new bs(String.format("Failed to set value of field %s of type %s on object of type %s", this.f4390b.getName(), this.a.getClass().getName(), this.c.getName()), e2);
        }
    }

    protected final Field c() {
        return this.f4390b;
    }

    public void d(Collection collection) {
        Object[] objArr = (Object[]) a();
        int length = objArr == null ? 0 : objArr.length;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) f(), collection.size() + length);
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[length] = it.next();
            length++;
        }
        b(objArr2);
    }

    public void e(Collection collection) {
        Object[] objArr = (Object[]) a();
        int i = 0;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) f(), (objArr == null ? 0 : objArr.length) + collection.size());
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, collection.size(), objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[i] = it.next();
            i++;
        }
        b(objArr2);
    }
}
