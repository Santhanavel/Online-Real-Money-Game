package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.push.dg;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class bn {
    private static bn a = new bn();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f750a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.ae.b f751a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.bg.a f752a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<a> f753a = new ArrayList();

    public static abstract class a {
        public void a(com.xiaomi.push.bg.a aVar) {
        }

        public void a(com.xiaomi.push.bh.b bVar) {
        }
    }

    private bn() {
    }

    public static bn a() {
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized String m523a() {
        if (f750a == null) {
            SharedPreferences sharedPreferences = com.xiaomi.push.r.m444a().getSharedPreferences("XMPushServiceConfig", 0);
            String string = sharedPreferences.getString("DeviceUUID", null);
            f750a = string;
            if (string == null) {
                String strA = com.xiaomi.push.i.a(com.xiaomi.push.r.m444a());
                f750a = strA;
                if (strA != null) {
                    sharedPreferences.edit().putString("DeviceUUID", f750a).commit();
                }
            }
        }
        return f750a;
    }

    private void b() throws Throwable {
        if (this.f752a == null) {
            d();
        }
    }

    private void c() {
        if (this.f751a != null) {
            return;
        }
        bo boVar = new bo(this);
        this.f751a = boVar;
        dg.a(boVar);
    }

    private void d() throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Exception e2;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(com.xiaomi.push.r.m444a().openFileInput("XMCloudCfg"));
                try {
                    this.f752a = com.xiaomi.push.bg.a.b(com.xiaomi.push.b.a(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Exception e3) {
                    e2 = e3;
                    com.xiaomi.channel.commonutils.logger.b.m28a("load config failure: " + e2.getMessage());
                }
            } catch (Throwable th2) {
                th = th2;
                com.xiaomi.push.u.a(bufferedInputStream);
                throw th;
            }
        } catch (Exception e4) {
            bufferedInputStream = null;
            e2 = e4;
        } catch (Throwable th3) {
            bufferedInputStream = null;
            th = th3;
            com.xiaomi.push.u.a(bufferedInputStream);
            throw th;
        }
        com.xiaomi.push.u.a(bufferedInputStream);
        if (this.f752a == null) {
            this.f752a = new com.xiaomi.push.bg.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            if (this.f752a != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(com.xiaomi.push.r.m444a().openFileOutput("XMCloudCfg", 0));
                com.xiaomi.push.c cVarA = com.xiaomi.push.c.a(bufferedOutputStream);
                this.f752a.a(cVarA);
                cVarA.m229a();
                bufferedOutputStream.close();
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("save config failure: " + e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    int m526a() throws Throwable {
        b();
        com.xiaomi.push.bg.a aVar = this.f752a;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized void m527a() {
        this.f753a.clear();
    }

    void a(com.xiaomi.push.bh.b bVar) {
        a[] aVarArr;
        if (bVar.m157d() && bVar.d() > m526a()) {
            c();
        }
        synchronized (this) {
            aVarArr = (a[]) this.f753a.toArray(new a[this.f753a.size()]);
        }
        for (a aVar : aVarArr) {
            aVar.a(bVar);
        }
    }

    public synchronized void a(a aVar) {
        this.f753a.add(aVar);
    }
}
