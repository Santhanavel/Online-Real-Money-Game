package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: classes2.dex */
class q0 {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4783b;
    private String c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4784e = 0;

    q0(Context context) {
        this.a = context;
    }

    static String c(com.google.firebase.h hVar) {
        String strF = hVar.o().f();
        if (strF != null) {
            return strF;
        }
        String strC = hVar.o().c();
        if (!strC.startsWith("1:")) {
            return strC;
        }
        String[] strArrSplit = strC.split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo f(String str) {
        try {
            return this.a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.w("FirebaseMessaging", "Failed to find package " + e2);
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo packageInfoF = f(this.a.getPackageName());
        if (packageInfoF != null) {
            this.f4783b = Integer.toString(packageInfoF.versionCode);
            this.c = packageInfoF.versionName;
        }
    }

    synchronized String a() {
        if (this.f4783b == null) {
            h();
        }
        return this.f4783b;
    }

    synchronized String b() {
        if (this.c == null) {
            h();
        }
        return this.c;
    }

    synchronized int d() {
        PackageInfo packageInfoF;
        if (this.d == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
            this.d = packageInfoF.versionCode;
        }
        return this.d;
    }

    synchronized int e() {
        if (this.f4784e != 0) {
            return this.f4784e;
        }
        PackageManager packageManager = this.a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!com.google.android.gms.common.util.m.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f4784e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f4784e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (com.google.android.gms.common.util.m.h()) {
            this.f4784e = 2;
        } else {
            this.f4784e = 1;
        }
        return this.f4784e;
    }

    boolean g() {
        return e() != 0;
    }
}
