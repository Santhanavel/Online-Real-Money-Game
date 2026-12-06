package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: AppData.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4515b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4516e;
    public final String f;
    public final com.google.firebase.crashlytics.h.e g;

    public h(String str, String str2, String str3, String str4, String str5, String str6, com.google.firebase.crashlytics.h.e eVar) {
        this.a = str;
        this.f4515b = str2;
        this.c = str3;
        this.d = str4;
        this.f4516e = str5;
        this.f = str6;
        this.g = eVar;
    }

    public static h a(Context context, y yVar, String str, String str2, com.google.firebase.crashlytics.h.e eVar) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strG = yVar.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String string = Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new h(str, str2, strG, packageName, string, str3, eVar);
    }
}
