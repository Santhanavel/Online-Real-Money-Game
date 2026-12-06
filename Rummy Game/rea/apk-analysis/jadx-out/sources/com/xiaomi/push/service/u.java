package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.util.Pair;
import com.xiaomi.push.co;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Map<String, byte[]> f804a = new HashMap();
    private static ArrayList<Pair<String, byte[]>> a = new ArrayList<>();

    public static void a(Context context, int i, String str) {
        synchronized (f804a) {
            for (String str2 : f804a.keySet()) {
                com.xiaomi.channel.commonutils.logger.b.m28a("notify registration error. " + str2);
                a(context, str2, f804a.get(str2), i, str);
            }
            f804a.clear();
        }
    }

    public static void a(Context context, String str, byte[] bArr, int i, String str2) {
        Intent intent = new Intent("com.xiaomi.mipush.ERROR");
        intent.setPackage(str);
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mipush_error_code", i);
        intent.putExtra("mipush_error_msg", str2);
        context.sendBroadcast(intent, ad.a(str));
    }

    public static void a(XMPushService xMPushService) {
        try {
            synchronized (f804a) {
                try {
                    for (String str : f804a.keySet()) {
                        com.xiaomi.channel.commonutils.logger.b.m28a("processing pending registration request. " + str);
                        ad.a(xMPushService, str, f804a.get(str));
                    }
                    f804a.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.d("fail to deal with pending register request. " + e2);
            xMPushService.a(10, e2);
        }
    }

    public static void a(String str, byte[] bArr) {
        synchronized (f804a) {
            com.xiaomi.channel.commonutils.logger.b.m28a("pending registration request. " + str);
            f804a.put(str, bArr);
        }
    }

    public static void b(XMPushService xMPushService) {
        ArrayList<Pair<String, byte[]>> arrayList;
        try {
            synchronized (a) {
                arrayList = a;
                a = new ArrayList<>();
            }
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            for (Pair<String, byte[]> pair : arrayList) {
                ad.a(xMPushService, (String) pair.first, (byte[]) pair.second);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.d("meet error when process pending message. " + e2);
            xMPushService.a(10, e2);
        }
    }

    public static void b(String str, byte[] bArr) {
        synchronized (a) {
            a.add(new Pair<>(str, bArr));
            if (a.size() > 50) {
                a.remove(0);
            }
        }
    }
}
