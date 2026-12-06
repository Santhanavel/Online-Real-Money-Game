package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import com.xiaomi.push.eb;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class al {
    abstract com.xiaomi.push.bj a(Context context, int i, String str, Map<String, String> map);

    abstract void a(eb ebVar, Map<String, String> map, int i, Notification notification);

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    abstract boolean m491a(Context context, int i, String str, Map<String, String> map);

    abstract boolean a(Map<String, String> map, int i, Notification notification);
}
