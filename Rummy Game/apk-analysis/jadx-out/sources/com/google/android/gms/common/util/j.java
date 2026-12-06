package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private static Boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f3616b;
    private static Boolean c;
    private static Boolean d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (d == null) {
            boolean z = false;
            if (m.h() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z = true;
            }
            d = Boolean.valueOf(z);
        }
        return d.booleanValue();
    }

    @TargetApi(21)
    public static boolean b(Context context) {
        return f(context);
    }

    public static boolean c() {
        int i = com.google.android.gms.common.g.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        return PaymentConstants.SubCategory.Action.USER.equals(Build.TYPE);
    }

    @TargetApi(20)
    public static boolean d(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (a == null) {
            boolean z = false;
            if (m.e() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z = true;
            }
            a = Boolean.valueOf(z);
        }
        return a.booleanValue();
    }

    @TargetApi(26)
    public static boolean e(Context context) {
        if (d(context)) {
            if (!m.g()) {
                return true;
            }
            if (f(context) && !m.h()) {
                return true;
            }
        }
        return false;
    }

    @TargetApi(21)
    public static boolean f(Context context) {
        if (f3616b == null) {
            boolean z = false;
            if (m.f() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z = true;
            }
            f3616b = Boolean.valueOf(z);
        }
        return f3616b.booleanValue();
    }

    public static boolean g(Context context) {
        if (c == null) {
            boolean z = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z = false;
            }
            c = Boolean.valueOf(z);
        }
        return c.booleanValue();
    }
}
