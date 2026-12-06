package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.react.bridge.BaseJavaModule;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class bp implements ak {
    private static volatile bp a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f755a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Context f756a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f757a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f759a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, a> f758a = new ConcurrentHashMap<>();

    public static abstract class a implements Runnable {
        long a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f760a;

        a(String str, long j) {
            this.f760a = str;
            this.a = j;
        }

        abstract void a(bp bpVar);

        @Override // java.lang.Runnable
        public void run() {
            if (bp.a != null) {
                Context context = bp.a.f756a;
                if (com.xiaomi.push.al.c(context)) {
                    if (System.currentTimeMillis() - bp.a.f757a.getLong(":ts-" + this.f760a, 0L) > this.a || com.xiaomi.push.z.a(context)) {
                        com.xiaomi.push.p.a(bp.a.f757a.edit().putLong(":ts-" + this.f760a, System.currentTimeMillis()));
                        a(bp.a);
                    }
                }
            }
        }
    }

    private bp(Context context) {
        this.f756a = context.getApplicationContext();
        this.f757a = context.getSharedPreferences(BaseJavaModule.METHOD_TYPE_SYNC, 0);
    }

    public static bp a(Context context) {
        if (a == null) {
            synchronized (bp.class) {
                if (a == null) {
                    a = new bp(context);
                }
            }
        }
        return a;
    }

    public String a(String str, String str2) {
        return this.f757a.getString(str + Constants.COLON_SEPARATOR + str2, "");
    }

    @Override // com.xiaomi.push.service.ak
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo529a() {
        if (this.f759a) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f755a < 3600000) {
            return;
        }
        this.f755a = jCurrentTimeMillis;
        this.f759a = true;
        com.xiaomi.push.ab.a(this.f756a).a(new bq(this), (int) (Math.random() * 10.0d));
    }

    public void a(a aVar) {
        if (this.f758a.putIfAbsent(aVar.f760a, aVar) == null) {
            com.xiaomi.push.ab.a(this.f756a).a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }

    public void a(String str, String str2, String str3) {
        com.xiaomi.push.p.a(a.f757a.edit().putString(str + Constants.COLON_SEPARATOR + str2, str3));
    }
}
