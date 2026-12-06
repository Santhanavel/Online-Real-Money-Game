package bolts;

import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: BoltsExecutors.java */
/* JADX INFO: loaded from: classes.dex */
final class b {
    private static final b c = new b();
    private final ExecutorService a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f1915b;

    /* JADX INFO: renamed from: bolts.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BoltsExecutors.java */
    private static class ExecutorC0098b implements Executor {
        private ThreadLocal<Integer> a;

        private ExecutorC0098b() {
            this.a = new ThreadLocal<>();
        }

        private int a() {
            Integer num = this.a.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() - 1;
            if (iIntValue == 0) {
                this.a.remove();
            } else {
                this.a.set(Integer.valueOf(iIntValue));
            }
            return iIntValue;
        }

        private int b() {
            Integer num = this.a.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() + 1;
            this.a.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    b.a().execute(runnable);
                }
                a();
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
    }

    private b() {
        this.a = !c() ? Executors.newCachedThreadPool() : bolts.a.b();
        Executors.newSingleThreadScheduledExecutor();
        this.f1915b = new ExecutorC0098b();
    }

    public static ExecutorService a() {
        return c.a;
    }

    static Executor b() {
        return c.f1915b;
    }

    private static boolean c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains(PaymentConstants.SubCategory.LifeCycle.ANDROID);
    }
}
