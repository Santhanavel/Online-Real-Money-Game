package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import com.appsflyer.AFLogger;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class as<T> {
    public final FutureTask<T> AFInAppEventParameterName = new FutureTask<>(new Callable<T>() { // from class: com.appsflyer.internal.as.1
        @Override // java.util.concurrent.Callable
        public final T call() {
            if (as.this.AFInAppEventParameterName()) {
                return (T) as.this.valueOf();
            }
            return null;
        }
    });
    public final Context AFInAppEventType;
    private final String[] AFKeystoreWrapper;
    public final az valueOf;
    public final String values;

    public as(Context context, az azVar, String str, String... strArr) {
        this.AFInAppEventType = context;
        this.values = str;
        this.AFKeystoreWrapper = strArr;
        this.valueOf = azVar;
    }

    public final boolean AFInAppEventParameterName() {
        try {
            ProviderInfo providerInfoResolveContentProvider = this.AFInAppEventType.getPackageManager().resolveContentProvider(this.values, 128);
            return providerInfoResolveContentProvider != null && Arrays.asList(this.AFKeystoreWrapper).contains(ad.AFInAppEventType(this.AFInAppEventType.getPackageManager(), ((PackageItemInfo) providerInfoResolveContentProvider).packageName));
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException | CertificateException e2) {
            AFLogger.afErrorLog(e2.getMessage(), e2);
            return false;
        }
    }

    public T AFKeystoreWrapper() {
        try {
            return this.AFInAppEventParameterName.get(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            AFLogger.afErrorLog(e2.getMessage(), e2);
            return null;
        }
    }

    protected abstract T valueOf();
}
