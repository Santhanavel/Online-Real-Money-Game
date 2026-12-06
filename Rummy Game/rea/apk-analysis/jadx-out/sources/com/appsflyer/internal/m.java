package com.appsflyer.internal;

import android.net.TrafficStats;
import com.appsflyer.AFLogger;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static m values;
    ScheduledExecutorService AFInAppEventParameterName;
    ScheduledExecutorService AFInAppEventType;
    final ThreadFactory AFKeystoreWrapper = new ThreadFactory() { // from class: com.appsflyer.internal.m.2
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(final Runnable runnable) {
            return new Thread(new Runnable() { // from class: com.appsflyer.internal.m.2.1
                @Override // java.lang.Runnable
                public final void run() {
                    TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());
                    runnable.run();
                }
            });
        }
    };
    Executor valueOf;

    static void AFInAppEventType(ExecutorService executorService) {
        try {
            AFLogger.afRDLog("shut downing executor ...");
            executorService.shutdown();
            executorService.awaitTermination(10L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            AFLogger.afRDLog("InterruptedException!!!");
        } finally {
            if (!executorService.isTerminated()) {
                AFLogger.afRDLog("killing non-finished tasks");
            }
            executorService.shutdownNow();
        }
    }

    public final ScheduledThreadPoolExecutor valueOf() {
        ScheduledExecutorService scheduledExecutorService = this.AFInAppEventType;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown() || this.AFInAppEventType.isTerminated()) {
            this.AFInAppEventType = Executors.newScheduledThreadPool(2, this.AFKeystoreWrapper);
        }
        return (ScheduledThreadPoolExecutor) this.AFInAppEventType;
    }

    public final Executor values() {
        Executor executor = this.valueOf;
        if (executor == null || ((executor instanceof ThreadPoolExecutor) && (((ThreadPoolExecutor) executor).isShutdown() || ((ThreadPoolExecutor) this.valueOf).isTerminated() || ((ThreadPoolExecutor) this.valueOf).isTerminating()))) {
            this.valueOf = Executors.newFixedThreadPool(2, this.AFKeystoreWrapper);
        }
        return this.valueOf;
    }
}
