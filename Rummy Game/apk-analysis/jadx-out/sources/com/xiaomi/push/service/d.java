package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static List<a> a = new CopyOnWriteArrayList();

    private static class a {
        public final int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final long f772a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final String f773a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final Notification.Action[] f774a;

        a(String str, long j, int i, Notification.Action[] actionArr) {
            this.f773a = str;
            this.f772a = j;
            this.a = i;
            this.f774a = actionArr;
        }
    }

    private static void a() {
        for (int size = a.size() - 1; size >= 0; size--) {
            a aVar = a.get(size);
            if (SystemClock.elapsedRealtime() - aVar.f772a > 5000) {
                a.remove(aVar);
            }
        }
        if (a.size() > 10) {
            a.remove(0);
        }
    }

    protected static void a(Context context, StatusBarNotification statusBarNotification, int i) {
        if (!com.xiaomi.push.l.m439a(context) || i <= 0 || statusBarNotification == null || Build.VERSION.SDK_INT < 20) {
            return;
        }
        a(new a(statusBarNotification.getKey(), SystemClock.elapsedRealtime(), i, ar.m509a(statusBarNotification.getNotification())));
    }

    private static void a(a aVar) {
        a.add(aVar);
        a();
    }
}
