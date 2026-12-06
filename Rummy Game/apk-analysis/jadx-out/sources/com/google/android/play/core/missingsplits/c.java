package com.google.android.play.core.missingsplits;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.play.core.internal.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class c {
    private static final g c = new g("MissingSplitsAppComponentsHelper");
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PackageManager f4398b;

    c(Context context, PackageManager packageManager) {
        this.a = context;
        this.f4398b = packageManager;
    }

    private final void d(List<ComponentInfo> list, int i) {
        for (ComponentInfo componentInfo : list) {
            this.f4398b.setComponentEnabledSetting(new ComponentName(componentInfo.packageName, componentInfo.name), i, 1);
        }
    }

    private final List<ComponentInfo> e() {
        try {
            ArrayList arrayList = new ArrayList();
            PackageInfo packageInfo = this.f4398b.getPackageInfo(this.a.getPackageName(), 526);
            if (packageInfo.providers != null) {
                Collections.addAll(arrayList, packageInfo.providers);
            }
            if (packageInfo.receivers != null) {
                Collections.addAll(arrayList, packageInfo.receivers);
            }
            if (packageInfo.services != null) {
                Collections.addAll(arrayList, packageInfo.services);
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e2) {
            c.e("Failed to resolve own package : %s", e2);
            return Collections.emptyList();
        }
    }

    final boolean a() {
        for (ComponentInfo componentInfo : e()) {
            if (this.f4398b.getComponentEnabledSetting(new ComponentName(componentInfo.packageName, componentInfo.name)) != 2) {
                c.a("Not all non-activity components are disabled", new Object[0]);
                return false;
            }
        }
        c.a("All non-activity components are disabled", new Object[0]);
        return true;
    }

    final void b() {
        c.d("Disabling all non-activity components", new Object[0]);
        d(e(), 2);
    }

    final void c() {
        c.d("Resetting enabled state of all non-activity components", new Object[0]);
        d(e(), 0);
    }
}
