package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class ac {
    public static AbstractPushManager a(Context context, c cVar) {
        return b(context, cVar);
    }

    private static AbstractPushManager b(Context context, c cVar) {
        j.a aVarM79a = j.m79a(cVar);
        if (aVarM79a == null || TextUtils.isEmpty(aVarM79a.a) || TextUtils.isEmpty(aVarM79a.f5348b)) {
            return null;
        }
        return (AbstractPushManager) com.xiaomi.push.am.a(aVarM79a.a, aVarM79a.f5348b, context);
    }
}
