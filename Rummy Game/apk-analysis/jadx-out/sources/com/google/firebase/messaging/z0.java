package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SharedPreferencesQueue.java */
/* JADX INFO: loaded from: classes2.dex */
final class z0 {
    private final SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4802b;
    private final String c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f4803e;
    final ArrayDeque<String> d = new ArrayDeque<>();
    private boolean f = false;

    private z0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.a = sharedPreferences;
        this.f4802b = str;
        this.c = str2;
        this.f4803e = executor;
    }

    private boolean b(boolean z) {
        if (z && !this.f) {
            j();
        }
        return z;
    }

    static z0 c(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        z0 z0Var = new z0(sharedPreferences, str, str2, executor);
        z0Var.d();
        return z0Var;
    }

    private void d() {
        synchronized (this.d) {
            this.d.clear();
            String string = this.a.getString(this.f4802b, "");
            if (!TextUtils.isEmpty(string) && string.contains(this.c)) {
                String[] strArrSplit = string.split(this.c, -1);
                if (strArrSplit.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str)) {
                        this.d.add(str);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (this.d) {
            this.a.edit().putString(this.f4802b, h()).commit();
        }
    }

    private void j() {
        this.f4803e.execute(new Runnable() { // from class: com.google.firebase.messaging.y
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i();
            }
        });
    }

    public boolean a(String str) {
        boolean zAdd;
        if (TextUtils.isEmpty(str) || str.contains(this.c)) {
            return false;
        }
        synchronized (this.d) {
            zAdd = this.d.add(str);
            b(zAdd);
        }
        return zAdd;
    }

    public String f() {
        String strPeek;
        synchronized (this.d) {
            strPeek = this.d.peek();
        }
        return strPeek;
    }

    public boolean g(Object obj) {
        boolean zRemove;
        synchronized (this.d) {
            zRemove = this.d.remove(obj);
            b(zRemove);
        }
        return zRemove;
    }

    public String h() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.d.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(this.c);
        }
        return sb.toString();
    }
}
