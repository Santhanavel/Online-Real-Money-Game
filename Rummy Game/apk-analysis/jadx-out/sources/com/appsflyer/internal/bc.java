package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class bc implements az {
    private ExecutorService AFInAppEventParameterName;
    private z AFKeystoreWrapper;
    private by AFLogger;
    private o AFVersionDeclaration;
    private cm afDebugLog;
    private dg afErrorLog;
    private au afInfoLog;
    private ad afRDLog;
    private cd init;
    private PurchaseHandler valueOf;
    private final int AFInAppEventType = (int) TimeUnit.SECONDS.toMillis(30);
    public final ay values = new ay();

    static class e implements ThreadFactory {
        private static final AtomicInteger values = new AtomicInteger();
        private final AtomicInteger AFKeystoreWrapper = new AtomicInteger();

        public e() {
            values.incrementAndGet();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            int i = values.get();
            int iIncrementAndGet = this.AFKeystoreWrapper.incrementAndGet();
            StringBuilder sb = new StringBuilder("queue-");
            sb.append(i);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(iIncrementAndGet);
            return new Thread(runnable, sb.toString());
        }
    }

    private synchronized z AFLogger$LogLevel() {
        if (this.AFKeystoreWrapper == null) {
            this.AFKeystoreWrapper = new z(new bd(this.AFInAppEventType), AFInAppEventType());
        }
        return this.AFKeystoreWrapper;
    }

    private synchronized ad AFVersionDeclaration() {
        if (this.afRDLog == null) {
            new ThreadPoolExecutor(0, 1, 300L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>() { // from class: com.appsflyer.internal.bc.2
                /* JADX INFO: Access modifiers changed from: private */
                @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
                /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
                public boolean offer(Runnable runnable) {
                    if (isEmpty()) {
                        return super.offer(runnable);
                    }
                    return false;
                }
            }, new e()).setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: com.appsflyer.internal.d
                @Override // java.util.concurrent.RejectedExecutionHandler
                public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                    bc.valueOf(runnable, threadPoolExecutor);
                }
            });
            this.afRDLog = new ad((byte) 0);
        }
        return this.afRDLog;
    }

    private synchronized ay afWarnLog() {
        return this.values;
    }

    @Override // com.appsflyer.internal.az
    public final ba AFInAppEventParameterName() {
        return new ba(AFLogger$LogLevel(), AFKeystoreWrapper(), AppsFlyerProperties.getInstance());
    }

    @Override // com.appsflyer.internal.az
    public final synchronized ExecutorService AFInAppEventType() {
        if (this.AFInAppEventParameterName == null) {
            this.AFInAppEventParameterName = Executors.newCachedThreadPool();
        }
        return this.AFInAppEventParameterName;
    }

    @Override // com.appsflyer.internal.az
    public final synchronized au AFKeystoreWrapper() {
        if (this.afInfoLog == null) {
            ay ayVarAfWarnLog = afWarnLog();
            Context context = this.values.valueOf;
            if (context == null) {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
            this.afInfoLog = new au(ayVarAfWarnLog, new at(ab.values(context)));
        }
        return this.afInfoLog;
    }

    @Override // com.appsflyer.internal.az
    public final synchronized by AFLogger() {
        if (this.AFLogger == null) {
            cb cbVar = new cb(values());
            this.AFLogger = new by(new bx(), AFKeystoreWrapper(), afRDLog(), cbVar, new ba(AFLogger$LogLevel(), AFKeystoreWrapper(), AppsFlyerProperties.getInstance()), new ce(AFKeystoreWrapper(), cbVar), Executors.newSingleThreadExecutor(), AFVersionDeclaration());
        }
        return this.AFLogger;
    }

    @Override // com.appsflyer.internal.az
    public final synchronized dg afDebugLog() {
        if (this.afErrorLog == null) {
            this.afErrorLog = new dg();
        }
        return this.afErrorLog;
    }

    @Override // com.appsflyer.internal.az
    public final synchronized aj afErrorLog() {
        return aj.values();
    }

    @Override // com.appsflyer.internal.az
    public final synchronized cm afInfoLog() {
        if (this.afDebugLog == null) {
            this.afDebugLog = new cm(values());
        }
        return this.afDebugLog;
    }

    @Override // com.appsflyer.internal.az
    public final synchronized cd afRDLog() {
        if (this.init == null) {
            this.init = new cd(afWarnLog());
        }
        return this.init;
    }

    @Override // com.appsflyer.internal.az
    public final synchronized o init() {
        if (this.AFVersionDeclaration == null) {
            this.AFVersionDeclaration = new o(afWarnLog());
        }
        return this.AFVersionDeclaration;
    }

    @Override // com.appsflyer.internal.az
    public final synchronized PurchaseHandler valueOf() {
        if (this.valueOf == null) {
            this.valueOf = new PurchaseHandler(new ba(AFLogger$LogLevel(), AFKeystoreWrapper(), AppsFlyerProperties.getInstance()), AFKeystoreWrapper());
        }
        return this.valueOf;
    }

    @Override // com.appsflyer.internal.az
    public final bz values() {
        Context context = this.values.valueOf;
        if (context != null) {
            return new at(ab.values(context));
        }
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void valueOf(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.getQueue().put(runnable);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
