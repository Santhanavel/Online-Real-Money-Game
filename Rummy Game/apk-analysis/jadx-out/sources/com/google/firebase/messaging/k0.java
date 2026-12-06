package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: FcmBroadcastProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public class k0 {
    private static final Object c = new Object();
    private static i1 d;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f4776b = d0.a;

    public k0(Context context) {
        this.a = context;
    }

    private static Task<Integer> a(Context context, Intent intent) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        return b(context, "com.google.firebase.MESSAGING_EVENT").c(intent).k(d0.a, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.messaging.e
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return k0.c(task);
            }
        });
    }

    private static i1 b(Context context, String str) {
        i1 i1Var;
        synchronized (c) {
            if (d == null) {
                d = new i1(context, str);
            }
            i1Var = d;
        }
        return i1Var;
    }

    static /* synthetic */ Integer c(Task task) throws Exception {
        return -1;
    }

    static /* synthetic */ Integer e(Task task) throws Exception {
        return 403;
    }

    static /* synthetic */ Task f(Context context, Intent intent, Task task) throws Exception {
        return (com.google.android.gms.common.util.m.h() && ((Integer) task.n()).intValue() == 402) ? a(context, intent).k(d0.a, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.messaging.c
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task2) {
                return k0.e(task2);
            }
        }) : task;
    }

    public Task<Integer> g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.a, intent);
    }

    @SuppressLint({"InlinedApi"})
    public Task<Integer> h(final Context context, final Intent intent) {
        return (!(com.google.android.gms.common.util.m.h() && context.getApplicationInfo().targetSdkVersion >= 26) || ((intent.getFlags() & 268435456) != 0)) ? com.google.android.gms.tasks.h.d(this.f4776b, new Callable() { // from class: com.google.firebase.messaging.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(y0.b().g(context, intent));
            }
        }).l(this.f4776b, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.messaging.d
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return k0.f(context, intent, task);
            }
        }) : a(context, intent);
    }
}
