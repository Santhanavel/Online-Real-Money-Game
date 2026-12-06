package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class e1 {
    private static int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Executor f5602b = Executors.newCachedThreadPool(new a());

    static class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "AmazonAuthorzationLibrary#" + e1.a());
        }
    }

    static /* synthetic */ int a() {
        int i = a + 1;
        a = i;
        return i;
    }

    public static boolean b() {
        return Looper.getMainLooper() != null && Looper.getMainLooper() == Looper.myLooper();
    }
}
