package com.xiaomi.push.service;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class aw {
    private static long a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f720a = "";

    public static String a() {
        if (TextUtils.isEmpty(f720a)) {
            f720a = com.xiaomi.push.aq.a(4);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f720a);
        long j = a;
        a = 1 + j;
        sb.append(j);
        return sb.toString();
    }
}
