package com.bumptech.glide.o;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: ApplicationVersionSignature.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final ConcurrentMap<String, com.bumptech.glide.load.c> a = new ConcurrentHashMap();

    private static PackageInfo a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e2);
            return null;
        }
    }

    private static String b(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    public static com.bumptech.glide.load.c c(Context context) {
        String packageName = context.getPackageName();
        com.bumptech.glide.load.c cVar = a.get(packageName);
        if (cVar != null) {
            return cVar;
        }
        com.bumptech.glide.load.c cVarD = d(context);
        com.bumptech.glide.load.c cVarPutIfAbsent = a.putIfAbsent(packageName, cVarD);
        return cVarPutIfAbsent == null ? cVarD : cVarPutIfAbsent;
    }

    private static com.bumptech.glide.load.c d(Context context) {
        return new d(b(a(context)));
    }
}
