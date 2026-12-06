package com.amazon.apay.hardened.worker;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import c1.b;

/* JADX INFO: loaded from: classes.dex */
public class StorePackageVersionWorker extends Worker {
    public static String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static PackageManager f2151b;

    public StorePackageVersionWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        a = context.getPackageName();
        f2151b = context.getPackageManager();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        String str;
        b.b("appId", a);
        try {
            str = f2151b.getPackageInfo("in.amazon.mShop.android.shopping", 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = null;
        }
        b.b("amazonShoppingIndiaAppVersion", str);
        return ListenableWorker.a.c();
    }
}
