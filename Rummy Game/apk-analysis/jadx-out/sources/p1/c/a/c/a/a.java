package p1.c.a.c.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class a<T> {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6944b;
    private final T c;

    /* JADX INFO: renamed from: p1.c.a.c.a.a$a, reason: collision with other inner class name */
    @Deprecated
    public static class C0421a extends a<Boolean> {
        public C0421a(int i, String str, Boolean bool) {
            super(i, str, bool);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // p1.c.a.c.a.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Boolean h(f fVar) {
            try {
                return Boolean.valueOf(fVar.getBooleanFlagValue(f(), i().booleanValue(), g()));
            } catch (RemoteException unused) {
                return i();
            }
        }
    }

    @Deprecated
    public static class b extends a<Integer> {
        public b(int i, String str, Integer num) {
            super(i, str, num);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // p1.c.a.c.a.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Integer h(f fVar) {
            try {
                return Integer.valueOf(fVar.getIntFlagValue(f(), i().intValue(), g()));
            } catch (RemoteException unused) {
                return i();
            }
        }
    }

    @Deprecated
    public static class c extends a<Long> {
        public c(int i, String str, Long l) {
            super(i, str, l);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // p1.c.a.c.a.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Long h(f fVar) {
            try {
                return Long.valueOf(fVar.getLongFlagValue(f(), i().longValue(), g()));
            } catch (RemoteException unused) {
                return i();
            }
        }
    }

    @Deprecated
    public static class d extends a<String> {
        public d(int i, String str, String str2) {
            super(i, str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // p1.c.a.c.a.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final String h(f fVar) {
            try {
                return fVar.getStringFlagValue(f(), i(), g());
            } catch (RemoteException unused) {
                return i();
            }
        }
    }

    private a(int i, String str, T t2) {
        this.a = i;
        this.f6944b = str;
        this.c = t2;
        p1.c.a.c.a.c.a().b(this);
    }

    @Deprecated
    public static C0421a a(int i, String str, Boolean bool) {
        return new C0421a(i, str, bool);
    }

    @Deprecated
    public static b b(int i, String str, int i2) {
        return new b(i, str, Integer.valueOf(i2));
    }

    @Deprecated
    public static c c(int i, String str, long j) {
        return new c(i, str, Long.valueOf(j));
    }

    @Deprecated
    public static d d(int i, String str, String str2) {
        return new d(i, str, str2);
    }

    public T e() {
        return (T) p1.c.a.c.a.c.c().b(this);
    }

    public final String f() {
        return this.f6944b;
    }

    @Deprecated
    public final int g() {
        return this.a;
    }

    protected abstract T h(f fVar);

    public final T i() {
        return this.c;
    }
}
