package com.clevertap.android.xps;

import android.content.Context;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* JADX INFO: compiled from: IMiMessageHandler.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {
    boolean a(Context context, MiPushMessage miPushMessage);

    int b(Context context, MiPushCommandMessage miPushCommandMessage);
}
