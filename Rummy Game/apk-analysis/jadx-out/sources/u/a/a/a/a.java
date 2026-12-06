package u.a.a.a;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ArchTaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends c {
    private static volatile a c;
    private static final Executor d = new ExecutorC0429a();
    private c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f7006b;

    /* JADX INFO: renamed from: u.a.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArchTaskExecutor.java */
    static class ExecutorC0429a implements Executor {
        ExecutorC0429a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.e().a(runnable);
        }
    }

    private a() {
        b bVar = new b();
        this.f7006b = bVar;
        this.a = bVar;
    }

    public static Executor d() {
        return d;
    }

    public static a e() {
        if (c != null) {
            return c;
        }
        synchronized (a.class) {
            if (c == null) {
                c = new a();
            }
        }
        return c;
    }

    @Override // u.a.a.a.c
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // u.a.a.a.c
    public boolean b() {
        return this.a.b();
    }

    @Override // u.a.a.a.c
    public void c(Runnable runnable) {
        this.a.c(runnable);
    }
}
