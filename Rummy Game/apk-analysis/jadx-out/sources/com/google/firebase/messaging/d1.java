package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TopicsStore.java */
/* JADX INFO: loaded from: classes2.dex */
final class d1 {
    private static WeakReference<d1> d;
    private final SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private z0 f4755b;
    private final Executor c;

    private d1(SharedPreferences sharedPreferences, Executor executor) {
        this.c = executor;
        this.a = sharedPreferences;
    }

    public static synchronized d1 b(Context context, Executor executor) {
        d1 d1Var;
        d1Var = d != null ? d.get() : null;
        if (d1Var == null) {
            d1Var = new d1(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
            d1Var.d();
            d = new WeakReference<>(d1Var);
        }
        return d1Var;
    }

    private synchronized void d() {
        this.f4755b = z0.c(this.a, "topic_operation_queue", Constants.ACCEPT_TIME_SEPARATOR_SP, this.c);
    }

    synchronized boolean a(c1 c1Var) {
        return this.f4755b.a(c1Var.e());
    }

    synchronized c1 c() {
        return c1.a(this.f4755b.f());
    }

    synchronized boolean e(c1 c1Var) {
        return this.f4755b.g(c1Var.e());
    }
}
