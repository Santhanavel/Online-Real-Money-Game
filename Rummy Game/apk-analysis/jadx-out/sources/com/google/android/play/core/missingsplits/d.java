package com.google.android.play.core.missingsplits;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.play.core.internal.g;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class d implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final g f4399e = new g("MissingSplitsManagerImpl");
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runtime f4400b;
    private final c c;
    private final AtomicReference<Boolean> d;

    d(Context context, Runtime runtime, c cVar, AtomicReference<Boolean> atomicReference) {
        this.a = context;
        this.f4400b = runtime;
        this.c = cVar;
        this.d = atomicReference;
    }

    @TargetApi(21)
    private final List<ActivityManager.AppTask> b() {
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) this.a.getSystemService("activity")).getAppTasks();
        return appTasks != null ? appTasks : Collections.emptyList();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    @Override // com.google.android.play.core.missingsplits.a
    public final boolean a() {
        boolean zBooleanValue;
        boolean z;
        Intent intent;
        Set setEmptySet;
        boolean z2;
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        synchronized (this.d) {
            if (this.d.get() == null) {
                AtomicReference<Boolean> atomicReference = this.d;
                if (Build.VERSION.SDK_INT < 21) {
                    z2 = false;
                    atomicReference.set(Boolean.valueOf(z2));
                    zBooleanValue = this.d.get().booleanValue();
                } else {
                    try {
                        ApplicationInfo applicationInfo = this.a.getPackageManager().getApplicationInfo(this.a.getPackageName(), 128);
                        if (applicationInfo == null || applicationInfo.metaData == null || !Boolean.TRUE.equals(applicationInfo.metaData.get("com.android.vending.splits.required"))) {
                            z2 = false;
                            atomicReference.set(Boolean.valueOf(z2));
                            zBooleanValue = this.d.get().booleanValue();
                        } else if (Build.VERSION.SDK_INT < 21) {
                            setEmptySet = Collections.emptySet();
                            if (!setEmptySet.isEmpty() || (setEmptySet.size() == 1 && setEmptySet.contains(""))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            atomicReference.set(Boolean.valueOf(z2));
                            zBooleanValue = this.d.get().booleanValue();
                        } else {
                            try {
                                PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0);
                                HashSet hashSet = new HashSet();
                                if (packageInfo != null && packageInfo.splitNames != null) {
                                    Collections.addAll(hashSet, packageInfo.splitNames);
                                }
                                setEmptySet = hashSet;
                            } catch (PackageManager.NameNotFoundException unused) {
                                f4399e.e("App '%s' is not found in PackageManager", this.a.getPackageName());
                                setEmptySet = Collections.emptySet();
                            }
                            if (setEmptySet.isEmpty()) {
                            }
                            z2 = true;
                            atomicReference.set(Boolean.valueOf(z2));
                            zBooleanValue = this.d.get().booleanValue();
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        f4399e.e("App '%s' is not found in the PackageManager", this.a.getPackageName());
                    }
                }
            } else {
                zBooleanValue = this.d.get().booleanValue();
            }
            throw th;
        }
        if (!zBooleanValue) {
            if (this.c.a()) {
                this.c.c();
                this.f4400b.exit(0);
            }
            return false;
        }
        for (ActivityManager.AppTask appTask : b()) {
            if (appTask.getTaskInfo() != null && appTask.getTaskInfo().baseIntent != null && appTask.getTaskInfo().baseIntent.getComponent() != null && PlayCoreMissingSplitsActivity.class.getName().equals(appTask.getTaskInfo().baseIntent.getComponent().getClassName())) {
                return true;
            }
        }
        Iterator<ActivityManager.AppTask> it = b().iterator();
        loop1: while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
            if (taskInfo != null && (intent = taskInfo.baseIntent) != null && intent.getComponent() != null) {
                ComponentName component = taskInfo.baseIntent.getComponent();
                String className = component.getClassName();
                try {
                    Class<?> cls = Class.forName(className);
                    while (true) {
                        if (cls == null) {
                            continue;
                        } else {
                            if (cls.equals(Activity.class)) {
                                z = true;
                                break loop1;
                            }
                            Class<? super Object> superclass = cls.getSuperclass();
                            cls = superclass != cls ? superclass : null;
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                    f4399e.e("ClassNotFoundException when scanning class hierarchy of '%s'", className);
                    try {
                        if (this.a.getPackageManager().getActivityInfo(component, 0) != null) {
                        }
                    } catch (PackageManager.NameNotFoundException unused4) {
                    }
                }
            }
        }
        this.c.b();
        Iterator<ActivityManager.AppTask> it2 = b().iterator();
        while (it2.hasNext()) {
            it2.next().finishAndRemoveTask();
        }
        if (z) {
            this.a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.a, (Class<?>) PlayCoreMissingSplitsActivity.class), 1, 1);
            this.a.startActivity(new Intent(this.a, (Class<?>) PlayCoreMissingSplitsActivity.class).addFlags(884998144));
        }
        this.f4400b.exit(0);
        return true;
    }
}
