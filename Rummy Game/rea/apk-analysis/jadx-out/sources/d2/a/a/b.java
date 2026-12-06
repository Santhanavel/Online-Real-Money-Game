package d2.a.a;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: Accessor.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    protected Field a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Method f5582b;
    protected Method c;
    protected int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Class<?> f5583e;
    protected String f;

    public b(Class<?> cls, Field field, j jVar) {
        this.f = field.getName();
        int modifiers = field.getModifiers();
        if ((modifiers & 136) > 0) {
            return;
        }
        if ((modifiers & 1) > 0) {
            this.a = field;
        }
        try {
            this.f5582b = cls.getDeclaredMethod(a.e(field.getName()), field.getType());
        } catch (Exception unused) {
        }
        boolean zEquals = field.getType().equals(Boolean.TYPE);
        try {
            this.c = cls.getDeclaredMethod(zEquals ? a.d(field.getName()) : a.c(field.getName()), new Class[0]);
        } catch (Exception unused2) {
        }
        if (this.c == null && zEquals) {
            try {
                this.c = cls.getDeclaredMethod(a.c(field.getName()), new Class[0]);
            } catch (Exception unused3) {
            }
        }
        if (this.a == null && this.c == null && this.f5582b == null) {
            return;
        }
        Method method = this.c;
        if (method != null && !jVar.a(field, method)) {
            this.c = null;
        }
        Method method2 = this.f5582b;
        if (method2 != null && !jVar.a(field, method2)) {
            this.f5582b = null;
        }
        if (this.c == null && this.f5582b == null && this.a == null) {
            return;
        }
        this.f5583e = field.getType();
        field.getGenericType();
    }

    public int a() {
        return this.d;
    }

    public String b() {
        return this.f;
    }

    public Class<?> c() {
        return this.f5583e;
    }

    public boolean d() {
        return this.f5583e.isEnum();
    }

    public boolean e() {
        return this.f5582b == null;
    }

    public boolean f() {
        return (this.a == null && this.c == null) ? false : true;
    }

    public boolean g() {
        return (this.a == null && this.c == null && this.f5582b == null) ? false : true;
    }

    public boolean h() {
        return (this.a == null && this.c == null) ? false : true;
    }
}
