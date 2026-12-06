package p1.c.a.c.a;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private static c c;
    private final b a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f6945b = new e();

    static {
        c cVar = new c();
        synchronized (c.class) {
            c = cVar;
        }
    }

    private c() {
    }

    public static b a() {
        return b().a;
    }

    private static c b() {
        c cVar;
        synchronized (c.class) {
            cVar = c;
        }
        return cVar;
    }

    public static e c() {
        return b().f6945b;
    }
}
