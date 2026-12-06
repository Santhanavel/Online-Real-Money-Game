package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.google.firebase.components.n;
import com.google.firebase.components.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseCommonRegistrar implements r {
    static /* synthetic */ String a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    static /* synthetic */ String b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return (applicationInfo == null || Build.VERSION.SDK_INT < 24) ? "" : String.valueOf(applicationInfo.minSdkVersion);
    }

    static /* synthetic */ String c(Context context) {
        if (Build.VERSION.SDK_INT >= 16 && context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (Build.VERSION.SDK_INT >= 20 && context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (Build.VERSION.SDK_INT < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return (Build.VERSION.SDK_INT < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
        }
        return ReactScrollViewHelper.AUTO;
    }

    static /* synthetic */ String d(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? e(installerPackageName) : "";
    }

    private static String e(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.r
    public List<n<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.firebase.o.d.b());
        arrayList.add(com.google.firebase.heartbeatinfo.g.c());
        arrayList.add(com.google.firebase.o.h.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(com.google.firebase.o.h.a("fire-core", BuildConfig.VERSION_NAME));
        arrayList.add(com.google.firebase.o.h.a("device-name", e(Build.PRODUCT)));
        arrayList.add(com.google.firebase.o.h.a("device-model", e(Build.DEVICE)));
        arrayList.add(com.google.firebase.o.h.a("device-brand", e(Build.BRAND)));
        arrayList.add(com.google.firebase.o.h.b("android-target-sdk", new com.google.firebase.o.h.a() { // from class: com.google.firebase.d
            @Override // com.google.firebase.o.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.a((Context) obj);
            }
        }));
        arrayList.add(com.google.firebase.o.h.b("android-min-sdk", new com.google.firebase.o.h.a() { // from class: com.google.firebase.f
            @Override // com.google.firebase.o.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.b((Context) obj);
            }
        }));
        arrayList.add(com.google.firebase.o.h.b("android-platform", new com.google.firebase.o.h.a() { // from class: com.google.firebase.e
            @Override // com.google.firebase.o.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.c((Context) obj);
            }
        }));
        arrayList.add(com.google.firebase.o.h.b("android-installer", new com.google.firebase.o.h.a() { // from class: com.google.firebase.c
            @Override // com.google.firebase.o.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.d((Context) obj);
            }
        }));
        String strA = com.google.firebase.o.f.a();
        if (strA != null) {
            arrayList.add(com.google.firebase.o.h.a("kotlin", strA));
        }
        return arrayList;
    }
}
