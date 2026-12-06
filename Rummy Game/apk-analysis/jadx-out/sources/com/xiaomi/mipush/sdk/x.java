package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class x {
    private static volatile x a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f80a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<r> f81a = new ArrayList();

    private x(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f80a = applicationContext;
        if (applicationContext == null) {
            this.f80a = context;
        }
    }

    public static x a(Context context) {
        if (a == null) {
            synchronized (x.class) {
                if (a == null) {
                    a = new x(context);
                }
            }
        }
        return a;
    }

    public int a(String str) {
        synchronized (this.f81a) {
            r rVar = new r();
            rVar.f78a = str;
            if (this.f81a.contains(rVar)) {
                for (r rVar2 : this.f81a) {
                    if (rVar2.equals(rVar)) {
                        return rVar2.a;
                    }
                }
            }
            return 0;
        }
    }

    public synchronized String a(am amVar) {
        return this.f80a.getSharedPreferences("mipush_extra", 0).getString(amVar.name(), "");
    }

    public synchronized void a(am amVar, String str) {
        SharedPreferences sharedPreferences = this.f80a.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putString(amVar.name(), str).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m82a(String str) {
        synchronized (this.f81a) {
            r rVar = new r();
            rVar.a = 0;
            rVar.f78a = str;
            if (this.f81a.contains(rVar)) {
                this.f81a.remove(rVar);
            }
            this.f81a.add(rVar);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m83a(String str) {
        synchronized (this.f81a) {
            r rVar = new r();
            rVar.f78a = str;
            return this.f81a.contains(rVar);
        }
    }

    public void b(String str) {
        synchronized (this.f81a) {
            r rVar = new r();
            rVar.f78a = str;
            if (this.f81a.contains(rVar)) {
                for (r rVar2 : this.f81a) {
                    if (rVar.equals(rVar2)) {
                        rVar = rVar2;
                        break;
                    }
                }
            }
            rVar.a++;
            this.f81a.remove(rVar);
            this.f81a.add(rVar);
        }
    }

    public void c(String str) {
        synchronized (this.f81a) {
            r rVar = new r();
            rVar.f78a = str;
            if (this.f81a.contains(rVar)) {
                this.f81a.remove(rVar);
            }
        }
    }
}
