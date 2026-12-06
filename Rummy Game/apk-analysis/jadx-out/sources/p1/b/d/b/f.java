package p1.b.d.b;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: UiThreadImmediateExecutorService.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f f6927b;

    private f() {
        super(new Handler(Looper.getMainLooper()));
    }

    public static f g() {
        if (f6927b == null) {
            f6927b = new f();
        }
        return f6927b;
    }

    @Override // p1.b.d.b.b, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (a()) {
            runnable.run();
        } else {
            super.execute(runnable);
        }
    }
}
