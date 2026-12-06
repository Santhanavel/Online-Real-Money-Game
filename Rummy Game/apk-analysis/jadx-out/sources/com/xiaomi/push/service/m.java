package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.push.eb;
import com.xiaomi.push.eg;
import com.xiaomi.push.ep;
import com.xiaomi.push.eu;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    public static eg a(eb ebVar) {
        byte[] bArrM348a = ebVar.m348a();
        eg egVar = new eg();
        try {
            ep.a(egVar, bArrM348a);
            return egVar;
        } catch (eu unused) {
            return null;
        }
    }

    static void a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("ext_fcm_container_buffer");
        String stringExtra2 = intent.getStringExtra("mipush_app_package");
        if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2)) {
            return;
        }
        try {
            byte[] bArrB = b(Base64.decode(stringExtra, 2), context.getSharedPreferences("mipush_apps_scrt", 0).getString(stringExtra2, null));
            if (bArrB != null) {
                ag.m483a(context, v.a(bArrB), bArrB);
            } else {
                com.xiaomi.channel.commonutils.logger.b.m28a("notify fcm notification error ：dencrypt failed");
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a("notify fcm notification error ", th);
        }
    }

    public static void a(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        context.getSharedPreferences("mipush_apps_scrt", 0).edit().putString(str, str2).apply();
    }

    public static byte[] a(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("secret is empty, return null");
            return null;
        }
        try {
            return com.xiaomi.push.h.b(com.xiaomi.push.an.a(str), bArr);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a("encryption error. ", e2);
            return null;
        }
    }

    public static byte[] b(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("secret is empty, return null");
            return null;
        }
        try {
            return com.xiaomi.push.h.a(com.xiaomi.push.an.a(str), bArr);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a("dencryption error. ", e2);
            return null;
        }
    }
}
