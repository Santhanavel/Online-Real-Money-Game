package kotlin.u.d;

import java.io.Serializable;

/* JADX INFO: compiled from: CallableReference.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements kotlin.reflect.a, Serializable {
    public static final Object g = a.a;
    private transient kotlin.reflect.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Object f5852b;
    private final Class c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5853e;
    private final boolean f;

    /* JADX INFO: compiled from: CallableReference.java */
    private static class a implements Serializable {
        private static final a a = new a();

        private a() {
        }
    }

    public c() {
        this(g);
    }

    @Override // kotlin.reflect.a
    public Object a(Object... objArr) {
        return i().a(objArr);
    }

    public kotlin.reflect.a b() {
        kotlin.reflect.a aVar = this.a;
        if (aVar != null) {
            return aVar;
        }
        kotlin.reflect.a aVarD = d();
        this.a = aVarD;
        return aVarD;
    }

    protected abstract kotlin.reflect.a d();

    public Object g() {
        return this.f5852b;
    }

    @Override // kotlin.reflect.a
    public String getName() {
        return this.d;
    }

    public kotlin.reflect.c h() {
        Class cls = this.c;
        if (cls == null) {
            return null;
        }
        return this.f ? y.c(cls) : y.b(cls);
    }

    protected kotlin.reflect.a i() {
        kotlin.reflect.a aVarB = b();
        if (aVarB != this) {
            return aVarB;
        }
        throw new kotlin.u.b();
    }

    public String j() {
        return this.f5853e;
    }

    protected c(Object obj) {
        this(obj, null, null, null, false);
    }

    protected c(Object obj, Class cls, String str, String str2, boolean z) {
        this.f5852b = obj;
        this.c = cls;
        this.d = str;
        this.f5853e = str2;
        this.f = z;
    }
}
