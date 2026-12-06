package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;

/* JADX INFO: loaded from: classes3.dex */
public class bf {
    private static bf a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f743a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f744a;

    private bf(Context context) {
        this.f744a = context.getApplicationContext();
    }

    public static bf a(Context context) {
        if (a == null) {
            a = new bf(context);
        }
        return a;
    }

    @SuppressLint({"NewApi"})
    public int a() {
        int i = this.f743a;
        if (i != 0) {
            return i;
        }
        try {
            this.f743a = Settings.Global.getInt(this.f744a.getContentResolver(), "device_provisioned", 0);
        } catch (Exception unused) {
        }
        return this.f743a;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Uri m519a() {
        return Settings.Global.getUriFor("device_provisioned");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m520a() {
        return com.xiaomi.push.w.f810a.contains("xmsf") || com.xiaomi.push.w.f810a.contains("xiaomi") || com.xiaomi.push.w.f810a.contains("miui");
    }
}
