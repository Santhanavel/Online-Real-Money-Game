package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.r8;
import com.google.android.gms.internal.measurement.v8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v8<MessageType extends v8<MessageType, BuilderType>, BuilderType extends r8<MessageType, BuilderType>> extends i7<MessageType, BuilderType> {
    private static final Map zza = new ConcurrentHashMap();
    protected ab zzc = ab.c();
    protected int zzd = -1;

    static v8 m(Class cls) {
        v8 v8Var = (v8) zza.get(cls);
        if (v8Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                v8Var = (v8) zza.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (v8Var == null) {
            v8Var = (v8) ((v8) jb.j(cls)).v(6, null, null);
            if (v8Var == null) {
                throw new IllegalStateException();
            }
            zza.put(cls, v8Var);
        }
        return v8Var;
    }

    protected static y8 n() {
        return w8.d();
    }

    protected static z8 o() {
        return l9.b();
    }

    protected static z8 p(z8 z8Var) {
        int size = z8Var.size();
        return z8Var.m(size == 0 ? 10 : size + size);
    }

    protected static a9 q() {
        return ga.b();
    }

    protected static a9 r(a9 a9Var) {
        int size = a9Var.size();
        return a9Var.m(size == 0 ? 10 : size + size);
    }

    static Object s(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object t(x9 x9Var, String str, Object[] objArr) {
        return new ha(x9Var, str, objArr);
    }

    protected static void u(Class cls, v8 v8Var) {
        zza.put(cls, v8Var);
    }

    @Override // com.google.android.gms.internal.measurement.y9
    public final /* synthetic */ x9 a() {
        return (v8) v(6, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.x9
    public final /* synthetic */ w9 b() {
        return (r8) v(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.x9
    public final int c() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int iE = fa.a().b(getClass()).e(this);
        this.zzd = iE;
        return iE;
    }

    @Override // com.google.android.gms.internal.measurement.x9
    public final void d(d8 d8Var) throws IOException {
        fa.a().b(getClass()).h(this, e8.K(d8Var));
    }

    @Override // com.google.android.gms.internal.measurement.x9
    public final /* synthetic */ w9 e() {
        r8 r8Var = (r8) v(5, null, null);
        r8Var.l(this);
        return r8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return fa.a().b(getClass()).i(this, (v8) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.i7
    final int g() {
        return this.zzd;
    }

    public final int hashCode() {
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int iD = fa.a().b(getClass()).d(this);
        this.zzb = iD;
        return iD;
    }

    @Override // com.google.android.gms.internal.measurement.i7
    final void i(int i) {
        this.zzd = i;
    }

    protected final r8 k() {
        return (r8) v(5, null, null);
    }

    public final r8 l() {
        r8 r8Var = (r8) v(5, null, null);
        r8Var.l(this);
        return r8Var;
    }

    public final String toString() {
        return z9.a(this, super.toString());
    }

    protected abstract Object v(int i, Object obj, Object obj2);
}
